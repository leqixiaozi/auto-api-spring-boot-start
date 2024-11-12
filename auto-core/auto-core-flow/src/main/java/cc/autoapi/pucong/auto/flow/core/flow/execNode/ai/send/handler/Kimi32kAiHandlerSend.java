package cc.autoapi.pucong.auto.flow.core.flow.execNode.ai.send.handler;


import cc.autoapi.pucong.auto.flow.core.flow.execNode.ai.send.AbstractAiSendSendTool;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.exception.AutoDesignException;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.utils.FlowThreadPoolUtils;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.streamBus.IStreamSubscriber;
import cc.autoapi.pucong.auto.flow.core.flow.execNode.streamBus.StreamPublisher;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * @description:
 * @author: cong.pu
 * @create: 2024-10-14 09:01
 **/
@Slf4j
public class Kimi32kAiHandlerSend extends AbstractAiSendSendTool {

    private String appKey;

    public Kimi32kAiHandlerSend(String appKey) {
        this.appKey = appKey;
    }


    @Override
    public void initToken() {

    }

    @Override
    public String sendToAi(String question) {
        String url = "https://api.moonshot.cn/v1/chat/completions";

        Map<String, Object> queryMap = new HashMap<>(16);
        Map<String, String> headerMap = new HashMap<>(16);
        headerMap.put("Content-Type", "application/json");
        headerMap.put("Authorization", "Bearer " + appKey);

        Map<String, Object> bodyMap = new HashMap<>(16);
        JSONArray messages = new JSONArray();
        if (StringUtils.isNotBlank(getSystem())) {
            JSONObject systemMsg = new JSONObject();
            systemMsg.put("role", "system");
            systemMsg.put("content", getSystem());
            messages.add(systemMsg);
        }
        JSONObject userMsg = new JSONObject();
        userMsg.put("role", "user");
        userMsg.put("content", question);
        messages.add(userMsg);
        bodyMap.put("messages", messages);
        bodyMap.put("temperature", 0.2);
        bodyMap.put("model", "moonshot-v1-32k");


        String urlWithParam = url;
        Set<Map.Entry<String, Object>> entries = queryMap.entrySet();
        if (entries.size() > 0) {
            urlWithParam = url + "?";
            for (Map.Entry<String, Object> entry : entries) {
                urlWithParam += entry.getKey() + "=" + entry.getValue() + "&";
            }
            if (!queryMap.isEmpty()) {
                urlWithParam = urlWithParam.substring(0, urlWithParam.length() - 1);
            }
        }
        String bodyParams = JSONObject.toJSONString(bodyMap);
        HttpResponse response = HttpRequest.post(urlWithParam)
                .addHeaders(headerMap)
                .body(bodyParams)
                .contentType("application/json;charset=utf-8")
                .execute();
        int status = response.getStatus();
        String res = response.body();
        if (status == 200) {
            JSONObject jsonObject = JSONObject.parseObject(res);
            String msg = jsonObject.getJSONArray("choices").getJSONObject(0).getJSONObject("message").getString("content");
            return msg;
        }
        throw new AutoDesignException(res);
    }

    @Override
    public IStreamSubscriber sendToAiStream(String question) {
        String urlPath = "https://gptgateway.transsion.com/api/azure/openai/chatCompletion";

        Map<String, Object> queryMap = new HashMap<>(16);
        Map<String, String> headerMap = new HashMap<>(16);
        headerMap.put("Authorization", "Bearer " + appKey);

        Map<String, Object> bodyMap = new HashMap<>(16);
        JSONArray messages = new JSONArray();
        if (StringUtils.isNotBlank(getSystem())) {
            JSONObject systemMsg = new JSONObject();
            systemMsg.put("role", "system");
            systemMsg.put("content", getSystem());
            messages.add(systemMsg);
        }
        JSONObject userMsg = new JSONObject();
        userMsg.put("role", "user");
        userMsg.put("content", question);
        messages.add(userMsg);
        bodyMap.put("messages", messages);
        bodyMap.put("temperature", 0.2);
        bodyMap.put("model", "moonshot-v1-32k");

        String urlWithParam = urlPath;
        Set<Map.Entry<String, Object>> entries = queryMap.entrySet();
        if (entries.size() > 0) {
            urlWithParam = urlPath + "?";
            for (Map.Entry<String, Object> entry : entries) {
                urlWithParam += entry.getKey() + "=" + entry.getValue() + "&";
            }
            if (!queryMap.isEmpty()) {
                urlWithParam = urlWithParam.substring(0, urlWithParam.length() - 1);
            }
        }
        String bodyParams = JSONObject.toJSONString(bodyMap);

        StreamPublisher publisher = new StreamPublisher();
        String finalUrlWithParam = urlWithParam;
        FlowThreadPoolUtils.executor(() -> {
            PrintWriter out = null;
            BufferedReader in = null;
            try {
                URL url = new URL(finalUrlWithParam);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                //需要用到输出流
                conn.setDoOutput(true);
                //需要用到输入流
                conn.setDoInput(true);
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Accept", "*/*");
                conn.setRequestProperty("Connection", "keep-alive");
                conn.setRequestProperty("content-type", "application/json");
                // 使用输出流添加数据至请求体
                if (StringUtils.isNotBlank(bodyParams)) {
                    // 获取URLConnection对象对应的输出流
                    out = new PrintWriter(conn.getOutputStream());
                    // 发送请求参数
                    out.print(bodyParams);
                    // flush输出流的缓冲
                    out.flush();
                }
                conn.connect();
                // 定义BufferedReader输入流来读取URL的响应
                in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String line = null;
                StringBuilder sbf = new StringBuilder();
                while ((line = in.readLine()) != null) {
                    line = line.replaceAll("data:", "").trim();
                    if (StringUtils.isBlank(line) && sbf.length() > 0) {
                        String string = sbf.toString();
                        publisher.send(string);
                        sbf = new StringBuilder();
                    }
                    sbf.append(line);
                }
                if (sbf.length() > 0) {
                    publisher.send(sbf.toString());
                }
            } catch (Exception e) {
                log.error("发送流式请求出现异常！", e);
            } finally {
                try {
                    if (out != null) {
                        out.close();
                    }
                    if (in != null) {
                        in.close();
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
                publisher.complete();
            }
        });
        return publisher.getSubscriber();
    }

    @Override
    public JSONObject sendToolsToAi(JSONArray msgArrays) {
        String url = "https://api.moonshot.cn/v1/chat/completions";

        Map<String, Object> queryMap = new HashMap<>(16);
        Map<String, String> headerMap = new HashMap<>(16);
        headerMap.put("Content-Type", "application/json");
        headerMap.put("Authorization", "Bearer " + appKey);

        Map<String, Object> bodyMap = new HashMap<>(16);
        bodyMap.put("messages", msgArrays);
        bodyMap.put("temperature", 0.2);
        bodyMap.put("model", "moonshot-v1-32k");
        if (getTools() != null) {
            bodyMap.put("tool_choice", "auto");
            bodyMap.put("tools", getTools());
        }
        String urlWithParam = url;
        Set<Map.Entry<String, Object>> entries = queryMap.entrySet();
        if (entries.size() > 0) {
            urlWithParam = url + "?";
            for (Map.Entry<String, Object> entry : entries) {
                urlWithParam += entry.getKey() + "=" + entry.getValue() + "&";
            }
            if (!queryMap.isEmpty()) {
                urlWithParam = urlWithParam.substring(0, urlWithParam.length() - 1);
            }
        }
        String bodyParams = JSONObject.toJSONString(bodyMap);
        HttpResponse response = HttpRequest.post(urlWithParam)
                .addHeaders(headerMap)
                .body(bodyParams)
                .contentType("application/json;charset=utf-8")
                .execute();
        int status = response.getStatus();
        String res = response.body();
        if (status == 200) {
            JSONObject jsonObject = JSONObject.parseObject(res);
            JSONObject choices = jsonObject.getJSONArray("choices").getJSONObject(0);
            String finish_reason = choices.getString("finish_reason");
            if ("tool_calls".equals(finish_reason)) {
                JSONObject message = choices.getJSONObject("message");
                return message;
            } else {
                return null;
            }
        }
        throw new AutoDesignException(res);
    }
}
