package Visitor;

public class Client {
    public static void main(String[] args) {

        ObjectStructure structure = new ObjectStructure();
        structure.addElement(new ConcreteElementA());
        structure.addElement(new ConcreteElementB());


        System.out.println("=== 访问者A 开始访问 ===");
        Visitor visitorA = new ConcreteVisitorA();
        structure.accept(visitorA);

        System.out.println("\n=== 访问者B 开始访问 ===");
        Visitor visitorB = new ConcreteVisitorB();
        structure.accept(visitorB);
    }
}
