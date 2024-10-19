package ${businessPackagePath};

import ${entityPoPackagePath}.${changeTableName}Po;
import ${entityPackagePath}.vo.${changeTableName}Vo;
import ${entityPackagePath}.dto.${changeTableName}UpdateDto;
import ${entityPackagePath}.qo.${changeTableName}Qo;
import ${entityPackagePath}.dto.${changeTableName}AddDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author ${author}
 * @description ${tableAnnotation} cover
 * @create ${date}
 */
@Mapper(componentModel = "spring")
public interface ${changeTableName}Convert {

    ${changeTableName}Convert INSTANCE = Mappers.getMapper(${changeTableName}Convert.class);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ${changeTableName}Po dto2po(${changeTableName}UpdateDto dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ${changeTableName}Po dto2po(${changeTableName}Qo dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    ${changeTableName}Po dto2po(${changeTableName}AddDto dto);


    /**
     * do转dto
     * @param ${changeTableName?uncap_first}
     * @return
     */
    ${changeTableName}Vo po2vo(${changeTableName}Po ${changeTableName?uncap_first});


    /**
     * list<po>转list<vo>
     * @param ${changeTableName?uncap_first}s
     * @return
     */
    List<${changeTableName}Vo> po2vos(List<${changeTableName}Po> ${changeTableName?uncap_first}s);
}
