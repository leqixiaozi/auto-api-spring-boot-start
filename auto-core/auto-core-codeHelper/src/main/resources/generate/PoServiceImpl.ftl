package ${servicePackagePath};


import ${servicePackagePath}.${changeTableName}Service;
import ${mapperPackagePath}.${changeTableName}Mapper;
import ${entityPackagePath}.${changeTableName}Po;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @author ${author}
 * @description ${tableAnnotation} service 实现类
 * @create ${date}
 */
@Service
public class ${changeTableName}ServiceImpl extends ServiceImpl<${changeTableName}Mapper,${changeTableName}Po> implements ${changeTableName}Service {

}
