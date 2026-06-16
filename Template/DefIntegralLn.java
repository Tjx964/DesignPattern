package Template;

/**
 * 具体模板：计算 ∫ln(x)dx
 */
public class DefIntegralLn extends ADefiniteIntegral {
    @Override
    protected double function(double x) {
        // ln(x) 的函数实现
        return Math.log(x);
    }

    @Override
    protected void init() {
        System.out.println("开始计算 ln(x) 的定积分...");
    }
}
