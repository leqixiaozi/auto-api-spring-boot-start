package ${businessPackagePath}.manager;


import ${repositoryPoPackagePath}.${changeTableName}Service;
import ${entityPackagePath}.${changeTableName}Convert;
import ${entityPoPackagePath}.${changeTableName}Po;
import ${entityPackagePath}.vo.${changeTableName}Vo;
import ${entityPackagePath}.dto.${changeTableName}UpdateDto;
import ${entityPackagePath}.qo.${changeTableName}Qo;
import ${entityPackagePath}.dto.${changeTableName}AddDto;
import com.collapse.union.gitee.auto.core.root.utils.UUID;

import org.apache.commons.lang3.StringUtils;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import com.collapse.union.gitee.auto.core.root.condition.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

/**
 * @author ${author}
 * @description ${tableAnnotation} managerService 实现类
 * @create ${date}
 */
@Service
@Slf4j
public class ${changeTableName}Manager {

    @Resource
    private ${changeTableName}Service ${changeTableName?uncap_first}Service;

    public IPage<${changeTableName}Vo> queryByPage(int pageNum, int pageSize, ${changeTableName}Qo qo){
        Page<${changeTableName}Po> page = new Page<>(pageNum, pageSize);
        // 构造分页查询
        LambdaQueryWrapper<${changeTableName}Po> params = new LambdaQueryWrapper<>();
<#if modelColumn?exists>
    <#list modelColumn as model>
        <#if model.columnType = 'varchar' || model.columnType = 'text' || model.columnType = 'longtext' || model.columnType = 'char' || model.columnType = 'bpchar'>
            <#if model_index = 0>
                // ${model.columnComment}
                params.eq(StringUtils.isNotBlank(qo.get${model.changeColumnName}()),${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            <#else>
                    //${model.columnComment}
                    .eq(StringUtils.isNotBlank(qo.get${model.changeColumnName}()),${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            </#if>
        <#else>
            <#if model_index = 0>
                // ${model.columnComment}
                params.eq(qo.get${model.changeColumnName}() != null,${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            <#else>
                    //${model.columnComment}
                    .eq(qo.get${model.changeColumnName}() != null,${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            </#if>
        </#if>
    </#list>
</#if>

        params.orderByAsc(${changeTableName}Po::get${tableIdUpper});
        IPage<${changeTableName}Po> ${changeTableName?uncap_first}IPage = ${changeTableName?uncap_first}Service.page(page, params);
        return ${changeTableName?uncap_first}IPage.convert(po -> ${changeTableName}Convert.INSTANCE.po2vo(po));
    }

    public List<${changeTableName}Vo> getList(${changeTableName}Qo qo){
        LambdaQueryWrapper<${changeTableName}Po> params = new LambdaQueryWrapper<>();
<#if modelColumn?exists>
    <#list modelColumn as model>
        <#if model.columnType = 'varchar' || model.columnType = 'text' || model.columnType = 'char' || model.columnType = 'bpchar'>
            <#if model_index = 0>
                // ${model.columnComment}
                params.eq(StringUtils.isNotBlank(qo.get${model.changeColumnName}()),${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            <#else>
                //${model.columnComment}
                .eq(StringUtils.isNotBlank(qo.get${model.changeColumnName}()),${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            </#if>
        <#else>
            <#if model_index = 0>
                // ${model.columnComment}
                params.eq(qo.get${model.changeColumnName}() != null,${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            <#else>
                //${model.columnComment}
                .eq(qo.get${model.changeColumnName}() != null,${changeTableName}Po::get${model.changeColumnName},qo.get${model.changeColumnName}())<#if !model_has_next>;</#if>
            </#if>
        </#if>
    </#list>
</#if>

        params.orderByAsc(${changeTableName}Po::get${tableIdUpper});
        List<${changeTableName}Po> ${changeTableName?uncap_first}s = ${changeTableName?uncap_first}Service.list(params);
        List<${changeTableName}Vo> ${changeTableName?uncap_first}Vos = ${changeTableName}Convert.INSTANCE.po2vos(${changeTableName?uncap_first}s);
        return ${changeTableName?uncap_first}Vos;
    }

    public ${changeTableName}Vo getDetailById(String id){
        ${changeTableName}Po ${changeTableName?uncap_first} = ${changeTableName?uncap_first}Service.getById(id);
        ${changeTableName}Vo ${changeTableName?uncap_first}Vo = ${changeTableName}Convert.INSTANCE.po2vo(${changeTableName?uncap_first});
        return ${changeTableName?uncap_first}Vo;
    }

    @Transactional(propagation = Propagation.REQUIRED,rollbackFor = Exception.class)
    public String add(${changeTableName}AddDto dto){
        ${changeTableName}Po ${changeTableName?uncap_first} = ${changeTableName}Convert.INSTANCE.dto2po(dto);
        String id = UUID.uuid();
        ${changeTableName?uncap_first}.setUuid(id);
        //todo
        Boolean i = ${changeTableName?uncap_first}Service.save(${changeTableName?uncap_first});
        return id;
    }

    @Transactional(propagation = Propagation.REQUIRED,rollbackFor = Exception.class)
    public Boolean updateById(String id, ${changeTableName}UpdateDto dto){
        ${changeTableName}Po ${changeTableName?uncap_first}Update = ${changeTableName}Convert.INSTANCE.dto2po(dto);
        ${changeTableName?uncap_first}Update.set${tableIdUpper}(id);
        //todo
        Boolean i = ${changeTableName?uncap_first}Service.updateById(${changeTableName?uncap_first}Update);
        return i;
    }

    @Transactional(propagation = Propagation.REQUIRED,rollbackFor = Exception.class)
    public Boolean deleteById(String id){
        Boolean i = ${changeTableName?uncap_first}Service.removeById(id);
        return i;
    }

    @Transactional(propagation = Propagation.REQUIRED,rollbackFor = Exception.class)
    public Boolean batchDeleteByIds(List<String> ids){
        Boolean i = ${changeTableName?uncap_first}Service.removeBatchByIds(ids);
        return i;
    }
}
