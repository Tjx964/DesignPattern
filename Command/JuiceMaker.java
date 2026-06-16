package Command;

public class JuiceMaker {
    public void makeJuice(String customerNo, String juiceName, String recipe) {
        System.out.println(customerNo + "号顾客的成品");
        System.out.println(juiceName + "：" + recipe);
    }
}
