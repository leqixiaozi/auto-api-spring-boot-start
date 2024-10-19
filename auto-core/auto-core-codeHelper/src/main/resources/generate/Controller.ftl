package ${businessPackagePath}.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.collapse.union.gitee.auto.core.root.entity.BatchDeleteIdDto;
import com.collapse.union.gitee.auto.core.root.utils.Res;
import ${businessPackagePath}.manager.${changeTableName}Manager;
import ${entityPackagePath}.vo.${changeTableName}Vo;
import ${entityPackagePath}.dto.${changeTableName}UpdateDto;
import ${entityPackagePath}.qo.${changeTableName}Qo;
import ${entityPackagePath}.dto.${changeTableName}AddDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ${author}
 * @description ${tableAnnotation} controller
 * @create ${date}
 */
@RestController
@Validated
@RequestMapping("/${entityPathPoint}/${changeTableName?uncap_first}")
@Tag(name = "${tableAnnotation}-API ")
public class ${changeTableName}Controller {

    @Resource
    private ${changeTableName}Manager ${changeTableName?uncap_first}Manager;

    @GetMapping("/queryByPage/{pageNum}/{pageSize}")
    @Operation(summary = "分页条件查询")
    public Res<IPage<${changeTableName}Vo>> queryByPage(@Parameter(name = "页数", example = "1") @PathVariable("pageNum") int pageNum,
                                              @Parameter(name = "一页大小", example = "10") @PathVariable("pageSize") int pageSize,
                                              ${changeTableName}Qo qo){
        IPage<${changeTableName}Vo> ${changeTableName?uncap_first}PageList = ${changeTableName?uncap_first}Manager.queryByPage(pageNum, pageSize, qo);
        return Res.ok(${changeTableName?uncap_first}PageList);
    }

    @GetMapping("/getList")
    @Operation(summary = "不分页条件查询")
    public Res<List<${changeTableName}Vo>> getList(${changeTableName}Qo dto){
        List<${changeTableName}Vo> ${changeTableName?uncap_first}List = ${changeTableName?uncap_first}Manager.getList(dto);
        return Res.ok(${changeTableName?uncap_first}List);
    }

    @GetMapping("/getDetailById/{id}")
    @Operation(summary = "根据主键查询详情")
    public Res<${changeTableName}Vo> getDetailById(@Parameter(name = "主键")@PathVariable("id") String id){
        ${changeTableName}Vo ${changeTableName?uncap_first}Dto = ${changeTableName?uncap_first}Manager.getDetailById(id);
        return Res.ok(${changeTableName?uncap_first}Dto);
    }

    @PostMapping("/add")
    @Operation(summary = "新增")
    public Res<String> add(@RequestBody ${changeTableName}AddDto dto){
        String id = ${changeTableName?uncap_first}Manager.add(dto);
        return Res.ok(id);
    }

    @PostMapping("/updateById/{id}")
    @Operation(summary = "根据主键更新数据")
    public Res<Boolean> updateById(@Parameter(name = "主键")@PathVariable("id") String id,
                                                                      @RequestBody ${changeTableName}UpdateDto dto){
        Boolean i = ${changeTableName?uncap_first}Manager.updateById(id,dto);
        return Res.ok(i);
    }

    @DeleteMapping("/deleteById/{id}")
    @Operation(summary = "根据主键删除数据")
    public Res<Boolean> deleteById(@Parameter(name = "主键")@PathVariable("id") String id){
        Boolean i = ${changeTableName?uncap_first}Manager.deleteById(id);
        return Res.ok(i);
    }

    @DeleteMapping("/batchDeleteByIds")
    @Operation(summary = "批量删除数据")
    public Res<Boolean> batchDeleteByIds(BatchDeleteIdDto dto){
        Boolean i = ${changeTableName?uncap_first}Manager.batchDeleteByIds(dto.getIdList());
        return Res.ok(i);
    }
}
