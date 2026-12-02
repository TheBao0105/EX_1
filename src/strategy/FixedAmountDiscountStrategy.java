package strategy;

import util.CurrencyFormatter;

public class FixedAmountDiscountStrategy implements DiscountStrategy {
	private final double discountAmount;
	private final double minOrderAmount;

	public FixedAmountDiscountStrategy(double discountAmount) {
		this(discountAmount, 0);
	}

	public FixedAmountDiscountStrategy(double discountAmount, double minOrderAmount) {
		if (discountAmount < 0 || minOrderAmount < 0) {
			throw new IllegalArgumentException("Số tiền giảm và ngưỡng đơn hàng không được âm.");
		}
		this.discountAmount = discountAmount;
		this.minOrderAmount = minOrderAmount;
	}

	@Override
	public double calculateDiscount(double orderTotal) {
		if (orderTotal >= minOrderAmount) {
			return Math.min(discountAmount, orderTotal);
		}
		return 0;
	}

	@Override
	public String getStrategyName() {
		if (minOrderAmount > 0) {
			return "Giảm trực tiếp " + CurrencyFormatter.format(discountAmount) + " (đơn từ "
					+ CurrencyFormatter.format(minOrderAmount) + ")";
		}
		return "Giảm trực tiếp " + CurrencyFormatter.format(discountAmount);
	}

}
