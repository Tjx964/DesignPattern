package Template;

/**
 * 具体模板：计算 ∫x²dx
 */
public class DefIntegralXXX extends ADefiniteIntegral {
    @Override
    protected double function(double x) {
        // x² 的函数实现
        return x * x;
    }

    @Override
    protected double handleResult(double result) {

        return Math.round(result * 100) / 100.0;
    }
}
