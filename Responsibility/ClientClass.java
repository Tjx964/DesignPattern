package Responsibility;



public class ClientClass {
    public static void main(String[] args) {

        AbstractFruitSort Bfs, Mfs, Sfs;
        Bfs = new BigFruitSorting(9);
        Mfs = new MidFruitSorting(5);
        Sfs = new SmallFruitSorting(2);


        Bfs.setNextSort(Mfs);
        Mfs.setNextSort(Sfs);


        MyFruit apple = new MyFruit("苹果", 10);
        MyFruit pear = new MyFruit("梨子", 7);
        MyFruit orange = new MyFruit("橙子", 3);
        MyFruit cherry = new MyFruit("樱桃", 1);

        System.out.println("=== 开始分拣水果 ===");
        Bfs.sortFruit(apple);
        Bfs.sortFruit(pear);
        Bfs.sortFruit(orange);
        Bfs.sortFruit(cherry);
    }
}
