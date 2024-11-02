package cc.autoapi.pucong.auto.flow.core.qlexpress.test;

import cc.autoapi.pucong.auto.flow.core.qlexpress.entity.EntityQlepressObj;
import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import com.ql.util.express.Operator;

import java.util.ArrayList;
import java.util.List;

public class TestRunTask {

    public static EntityQlepressObj runTask(String id) {
        EntityQlepressObj entityQlepressObj = new EntityQlepressObj();
        entityQlepressObj.setUuid(id);
        return entityQlepressObj;
    }

    /**
     * 定义一个继承自com.ql.util.express.Operator的操作符
     */
    public static class ThenOperator extends Operator {
        public Object executeInner(Object[] list) throws Exception {
            Object opdata1 = list[0];
            Object opdata2 = list[1];
            if (opdata1 instanceof List) {
                ((List) opdata1).add(opdata2);
                return opdata1;
            } else {
                List result = new ArrayList();
                for (Object opdata : list) {
                    result.add(opdata);
                }
                return result;
            }
        }
    }

    public static void main(String[] args) throws Exception {
        addFunction();
    }

    private static void addFunction() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        DefaultContext<String, Object> context = new DefaultContext<String, Object>();
        runner.addFunction("then", new ThenOperator());
        runner.addFunctionOfClassMethod("node", TestRunTask.class.getName(), "runTask", new String[]{"String"}, null);
//        Object r = runner.execute("then(node(\"a\"), node(\"b\"), node(\"c\"))", context, null, false, false);
        Object r = runner.execute("node(\"a\")", context, null, false, false);
        System.out.println(r);
    }
}
