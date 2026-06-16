package Strategy;

public class FruitKnife implements ICutFruit {
    @Override
    public void CutStrategy(String fruitname) {
        System.out.println("用普通水果刀切 " + fruitname + "：切成小块");
    }
}
