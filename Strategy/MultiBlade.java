package Strategy;

public class MultiBlade implements ICutFruit {
    @Override
    public void CutStrategy(String fruitname) {
        System.out.println("用多刃刀切 " + fruitname + "：直接切成薄片");
    }
}
