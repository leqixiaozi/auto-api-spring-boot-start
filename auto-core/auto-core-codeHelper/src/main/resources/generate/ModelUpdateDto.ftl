package ${entityPackagePath};

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperty;
import lombok.Data;

import java.io.Serializable;
${entityOtherImport}
/**
 * @author ${author}
 * @description ${tableAnnotation} updateDto
 * @create ${date}
 */
@Data
@Schema(name = "${tableAnnotation} 修改 Dto")
public class ${changeTableName}UpdateDto implements Serializable {

    private static final long serialVersionUID = 1L;

<#if modelColumn?exists>
    <#list modelColumn as model>
        <#if (model.columnType = 'int2' || model.columnType = 'int4' || model.columnType = 'int8' || model.columnType = 'float4' || model.columnType = 'float8' || model.columnType = 'numeric')>
    @SchemaProperty(name = "${model.columnComment}")
        <#else>
    @SchemaProperty(name = "${model.columnComment}")
    </#if>
    <#if model.columnType = 'enum'>
    private ${model.changeEnumCode} ${model.changeColumnName?uncap_first};
    <#elseif model.columnType = 'clob' || model.columnType = 'varchar' || model.columnType = 'text' || model.columnType = 'longtext' || model.columnType = 'char' || model.columnType = 'bpchar'>
    private String ${model.changeColumnName?uncap_first};
    <#elseif model.columnType = 'timestamp' >
    private Date ${model.changeColumnName?uncap_first};
    <#elseif (model.columnType = 'integer' || model.columnType = 'int' || model.columnType = 'bit' ||  model.columnType = 'smallint' || model.columnType = 'int2' || model.columnType = 'int4')>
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
