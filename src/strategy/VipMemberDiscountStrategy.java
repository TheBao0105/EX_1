package strategy;

public class VipMemberDiscountStrategy implements DiscountStrategy {
	private final String tier;
	private final double discountRate;

	public VipMemberDiscountStrategy(String tier, double discountRate) {
		this.tier = tier;
		this.discountRate = discountRate;
	}

	@Override
	public double calculateDiscount(double orderTotal) {
		return orderTotal * discountRate;
	}

	@Override
	public String getStrategyName() {
		return "Giảm giá thành viên VIP (" + tier + " - " + (int) (discountRate * 100) + "%)";
	}

}
