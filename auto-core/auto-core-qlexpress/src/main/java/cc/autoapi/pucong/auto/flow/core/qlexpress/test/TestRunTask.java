package cc.autoapi.pucong.auto.flow.core.qlexpress.test;

import cc.autoapi.pucong.auto.flow.core.qlexpress.entity.EntityQlepressNode;
import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;

public class TestRunTask {

    public EntityQlepressNode runNode(String id) {
        EntityQlepressNode entityQlepressNode = new EntityQlepressNode("1");
        entityQlepressNode.setUuid(id);
        return entityQlepressNode;
    }

    public static void main(String[] args) throws Exception {
        addFunction();
    }

    private static void addFunction() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        // 创建DefaultContext并设置参数
        DefaultContext<String, Object> context = new DefaultContext<String, Object>();
        context.put("a", new EntityQlepressNode("a"));
        context.put("b", new EntityQlepressNode("b"));
        context.put("c", new EntityQlepressNode("c"));
//        runner.addFunction("then", new ThenOperator());
//        runner.addFunctionOfServiceMethod("node", new TestRunTask(), "runNode", new String[]{"String"}, null);
//        Object r = runner.execute("then(node(\"a\"), node(\"b\"), node(\"c\"))", context, null, false, false);
//        Object r = runner.execute("then(node(\"a\"))", context, null, false, false);
        Object r = runner.execute("then(a);", context, null, false, false);
//        Object r = runner.execute("node(\"a\")", context, null, false, false);
        System.out.println(r);
    }
}
