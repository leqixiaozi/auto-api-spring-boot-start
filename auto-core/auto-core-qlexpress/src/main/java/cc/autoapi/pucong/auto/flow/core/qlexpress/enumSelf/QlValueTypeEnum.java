package cc.autoapi.pucong.auto.flow.core.qlexpress.enumSelf;

public enum QlValueTypeEnum {
    输入值(0, "输入值"),
    选择输出参数(1, "选择输出参数"),
    选择常量(2, "选择常量"),
    选择输入参数(3, "选择输入参数"),

    ;

    private Integer value;
    private String desc;

    private QlValueTypeEnum(Integer value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    public static QlValueTypeEnum getEnumByCode(Integer value) {
        for (QlValueTypeEnum e : QlValueTypeEnum.values()) {
            if (e.getValue().equals(value)) {
                return e;
            }
        }
        return null;
    }

    public Integer getValue() {
        return value;
    }
}
