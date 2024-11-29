package cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf;

public enum NodeTypeEnum {
    变量("value", "选择的变量"),
    比较符("operation", "比较符号"),
    动作("doSome", "动作"),

    ;

    private String code;
    private String desc;

    private NodeTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static NodeTypeEnum getEnumByCode(String code) {
        for (NodeTypeEnum e : NodeTypeEnum.values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }

    public String getCode() {
        return code;
    }
}
