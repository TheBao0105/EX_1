package strategy;

public class PercentageDiscountStrategy implements DiscountStrategy {
	private final double percentage;

	public PercentageDiscountStrategy(double percentage) {
		if (percentage < 0 || percentage > 100) {
			throw new IllegalArgumentException("Phần trăm giảm giá phải nằm trong khoảng 0 - 100.");
		}
		this.percentage = percentage;
	}

	@Override
	public double calculateDiscount(double orderTotal) {
		return orderTotal * (percentage / 100.0);
	}

	@Override
	public String getStrategyName() {
		return "Giảm giá " + (int) percentage + "%";
	}

}
