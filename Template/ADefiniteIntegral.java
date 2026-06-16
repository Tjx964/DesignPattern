package Template;

/**
 * 抽象模板：定积分计算
 */
public abstract class ADefiniteIntegral {

    public final double calculate(double a, double b, int n) {

        init();

        double h = (b - a) / n;

        double sum = 0;
        for (int i = 0; i < n; i++) {
            double x = a + i * h;
            sum += h * function(x);
        }

        return handleResult(sum);
    }


    protected void init() {
        System.out.println("开始计算定积分...");
    }


    protected abstract double function(double x);

    protected double handleResult(double result) {
        return result;
    }
}
