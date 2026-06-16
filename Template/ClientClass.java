package Template;

public class ClientClass {
    public static void main(String[] args) {

        ADefiniteIntegral integralLn = new DefIntegralLn();
        double resultLn = integralLn.calculate(1, 2, 10000);
        System.out.println("ln(x) 在 [1,2] 上的定积分结果：" + resultLn);

        System.out.println("\n---\n");

        ADefiniteIntegral integralXxx = new DefIntegralXXX();
        double resultXxx = integralXxx.calculate(0, 3, 10000);
        System.out.println("x² 在 [0,3] 上的定积分结果：" + resultXxx);
    }
}
