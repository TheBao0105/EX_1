package strategy;

public class NoDiscountStrategy implements DiscountStrategy {
	@Override
	public double calculateDiscount(double orderTotal) {
		return 0;
	}

	@Override
	public String getStrategyName() {
		return "Không áp dụng giảm giá";
	}

}
