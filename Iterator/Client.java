package Iterator;

public class Client {
    public static void main(String[] args) {

        BookAggregate bookstore = new BookAggregate();
        bookstore.addBook("《Java编程思想》");
        bookstore.addBook("《设计模式》");
        bookstore.addBook("《算法导论》");

        Iterator iterator = bookstore.createIterator();


        System.out.println("收银员张三正在遍历所有图书：");
        while (iterator.hasNext()) {
            String book = (String) iterator.next();
            System.out.println("收银员张三直接计算" + book + "的价格。");
        }
    }
}
