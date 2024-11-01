package cc.autoapi.pucong.auto.flow.core.flow.execNode.selfenum;

public enum AiTypeEnum {
    生成js脚本(0),
    生成java脚本(1),
    生成python脚本(2),
    flow全部自动设计(3),
    flow局部自动设计(4),
    生成text内容(5),
    ;

    private Integer value;

    AiTypeEnum(Integer value) {
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }
}
