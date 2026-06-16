package Strategy;

public class HoriBlade implements ICutFruit {
    @Override
    public void CutStrategy(String fruitname) {
        System.out.println("用横向刀切 " + fruitname + "：横向对半切开");
    }
}