package Visitor;

public class ConcreteVisitorA implements Visitor {
    @Override
    public void visitConcreteElementA(ConcreteElementA elementA) {
        System.out.println("访问者A 访问了 ConcreteElementA，执行操作A");
        elementA.operationA();
    }

    @Override
    public void visitConcreteElementB(ConcreteElementB elementB) {
        System.out.println("访问者A 访问了 ConcreteElementB，执行操作B");
        elementB.operationB();
    }
}
