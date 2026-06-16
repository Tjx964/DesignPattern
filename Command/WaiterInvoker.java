package Command;

import java.util.ArrayList;
import java.util.List;


public class WaiterInvoker {
    private List<OrderCommand> orders = new ArrayList<>();


    public void addOrder(OrderCommand command) {
        orders.add(command);
    }


    public void executeOrders() {
        System.out.println("新的订单来了！");
        for (OrderCommand order : orders) {
            order.execute();
        }
    }
}
