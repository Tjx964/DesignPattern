package Responsibility;



/**
 * 抽象处理者：水果分拣器
 */
public abstract class AbstractFruitSort {

    protected AbstractFruitSort nextFruitSort;

    protected int weight;

    public AbstractFruitSort(int weight) {
        this.weight = weight;
    }

    public void setNextSort(AbstractFruitSort nextFruitSort) {
        this.nextFruitSort = nextFruitSort;
    }

    public void sortFruit(MyFruit fruit) {
        if (fruit.getWeight() >= weight) {
            System.out.println(fruit.getName() + " 被分到了 " + getSortName() + " 区");
        } else if (nextFruitSort != null) {

            nextFruitSort.sortFruit(fruit);
        } else {
            System.out.println(fruit.getName() + " 没有被任何分拣器处理");
        }
    }


    public abstract String getSortName();
}
