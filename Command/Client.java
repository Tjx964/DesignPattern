package Command;

public class Client {
    public static void main(String[] args) {

        JuiceMaker maker = new JuiceMaker();

        WaiterInvoker waiter = new WaiterInvoker();

        OrderCommand order1 = new JuiceOrderCommand(maker, "1", "黑暗混合汁", "苹果3梨子1橙子2");
        OrderCommand order2 = new JuiceOrderCommand(maker, "2", "清爽橙子汁", "橙子5");

        waiter.addOrder(order1);
        waiter.addOrder(order2);

        waiter.executeOrders();
    }
}
