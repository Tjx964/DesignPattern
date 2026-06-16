package Responsibility;


public class BigFruitSorting extends AbstractFruitSort {
    public BigFruitSorting(int weight) {
        super(weight);
    }

    @Override
    public String getSortName() {
        return "大水果";
    }
}


