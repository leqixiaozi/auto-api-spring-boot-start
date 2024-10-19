package com.collapse.union.gitee.auto.provider.node.entity;

import com.collapse.union.gitee.auto.persistence.po.node.NodeParamsPo;
import com.collapse.union.gitee.auto.provider.node.entity.vo.NodeParamsVo;
import com.collapse.union.gitee.auto.provider.node.entity.dto.NodeParamsUpdateDto;
import com.collapse.union.gitee.auto.provider.node.entity.qo.NodeParamsQo;
import com.collapse.union.gitee.auto.provider.node.entity.dto.NodeParamsAddDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author pucong
 * @description 节点参数信息 cover
 * @create 2024-09-23
 */
@Mapper(componentModel = "spring")
public interface NodeParamsConvert {

    NodeParamsConvert INSTANCE = Mappers.getMapper(NodeParamsConvert.class);

    /**
     * dto转po
     * @param dto
     * @return
     */
    NodeParamsPo dto2po(NodeParamsUpdateDto dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    NodeParamsPo dto2po(NodeParamsQo dto);

    /**
     * dto转po
     * @param dto
     * @return
     */
    NodeParamsPo dto2po(NodeParamsAddDto dto);


    /**
     * do转dto
     * @param nodeParams
     * @return
     */
    NodeParamsVo po2vo(NodeParamsPo nodeParams);


    /**
     * list<po>转list<vo>
     * @param nodeParamss
     * @return
     */
    List<NodeParamsVo> po2vos(List<NodeParamsPo> nodeParamss);
}
