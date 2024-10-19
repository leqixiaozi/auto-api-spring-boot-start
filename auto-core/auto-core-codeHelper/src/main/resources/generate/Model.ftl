package ${entityPackagePath};

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
${entityOtherImport}
/**
 * @author ${author}
 * @description ${tableAnnotation} po
 * @create ${date}
 */
@Data
@TableName("${tableName}")
public class ${changeTableName}Po implements Serializable {

    private static final long serialVersionUID = 1L;

<#if modelColumn?exists>
    <#list modelColumn as model>
    /**
    * ${model.columnComment}
    */
        <#if model.isId >
    @TableId(value = "${model.columnName}",type = IdType.AUTO)
        <#else>
    @TableField("${model.columnName}")
        </#if>
        <#if model.columnType = 'enum'>
    private ${model.changeEnumCode} ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'clob' || model.columnType = 'varchar' || model.columnType = 'longtext' || model.columnType = 'text' || model.columnType = 'char' || model.columnType = 'bpchar'>
    private String ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'timestamp' >
    private Date ${model.changeColumnName?uncap_first};
        <#elseif (model.columnType = 'integer' || model.columnType = 'bit' || model.columnType = 'int'  || model.columnType = 'smallint' || model.columnType = 'int2' || model.columnType = 'int4')>
    private Integer ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'int8' || model.columnType = 'bigint' >
    private Long ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'float4' >
    private Float ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'float8' >
    private Double ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'numeric' >
    private BigDecimal ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'bool' >
    private Boolean ${model.changeColumnName?uncap_first};
        <#elseif model.columnType = 'date' >
    private Date ${model.changeColumnName?uncap_first};
        </#if>

    </#list>
</#if>
}
