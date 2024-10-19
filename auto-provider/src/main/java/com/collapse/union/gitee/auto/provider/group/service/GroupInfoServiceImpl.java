package com.collapse.union.gitee.auto.provider.group.service;


import com.collapse.union.gitee.auto.core.root.utils.UUID;
import com.collapse.union.gitee.auto.core.root.utils.UserRequest;
import com.collapse.union.gitee.auto.persistence.po.sys.GroupInfoPo;
import com.collapse.union.gitee.auto.persistence.repository.node.NodeInfoService;
import com.collapse.union.gitee.auto.provider.group.convert.GroupInfoBeanConvert;
import com.collapse.union.gitee.auto.provider.group.entity.GroupInfoInsertDto;
import com.collapse.union.gitee.auto.provider.group.entity.GroupInfoSelectDto;
import com.collapse.union.gitee.auto.provider.group.entity.GroupInfoUpdateDto;
import com.collapse.union.gitee.auto.provider.group.entity.GroupInfoVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;


/**
 * 组信息 service实现类
 *
 * @author pucong
 * @url https://gitee.com/pucong
 * @create 2023-05-31
 */
@Service
@Slf4j
public class GroupInfoServiceImpl implements GroupInfoService {

    @Resource
    private NodeInfoService nodeInfoService;

    @Autowired
    private GroupInfoBeanConvert groupInfoBeanConvert;

    @Override
    public List<GroupInfoVo> getGroupInfoList(GroupInfoSelectDto dto) {
        List<GroupInfoPo> groupInfos = this.list(dto.getName(), dto.getGroupType());
        List<GroupInfoVo> groupInfoVos = groupInfoBeanConvert.do2vos(groupInfos);
        return groupInfoVos;
    }


    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int insertGroupInfo(GroupInfoInsertDto dto) {
        GroupInfoPo groupInfo = groupInfoBeanConvert.dto2do(dto);
        String uuid = UUID.uuid();
        groupInfo.setUuid(uuid);
        groupInfo.setCreateBy(UserRequest.getLoginUser().getUuid());
        groupInfo.setCreateTime(new Date());
        int i = save(groupInfo);
        return i;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public int updateGroupInfoById(String id, GroupInfoUpdateDto dto) {
        GroupInfoPo groupInfoUpdate = groupInfoBeanConvert.dto2do(dto);
        groupInfoUpdate.setUuid(id);
        int i = updateById(groupInfoUpdate);
        return i;
    }

    @Override
    public int batchDeleteGroupInfoByIds(List<String> ids) {
        deleteByIds(ids);
        // 删除分组下的节点
        nodeInfoService.deleteByGroupIds(ids);
        return 0;
    }

    private int deleteByIds(List<String> ids) {
        return 0;
    }

    @Override
    public Long getGroupCount(GroupInfoSelectDto dto) {
        Long count = this.selectCount(dto.getName(), dto.getGroupType());
        return count;
    }

    @Override
    public List<GroupInfoPo> list(List<String> groupIds) {
        return null;
    }

    @Override
    public GroupInfoPo getById(String uuid) {
        return null;
    }

    @Override
    public int save(GroupInfoPo groupInfo3) {

        return 1;
    }

    @Override
    public int updateById(GroupInfoPo groupInfo3) {

        return 1;
    }

    @Override
    public List<GroupInfoPo> listByIds(List<String> groupIds) {
        return null;
    }

    @Override
    public List<GroupInfoPo> list(String name, Integer groupType) {
        return null;
    }

    @Override
    public Long selectCount(String name, Integer groupType) {
        return null;
    }

    @Override
    public List<GroupInfoPo> getByIds(List<String> groupIds) {
        return null;
    }
}
