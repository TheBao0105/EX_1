package strategy;

import decorator.Order;
import util.CurrencyFormatter;

public class CheckoutContext {
	private DiscountStrategy discountStrategy;

	public CheckoutContext(DiscountStrategy discountStrategy) {
		this.discountStrategy = discountStrategy;
	}

	public void setDiscountStrategy(DiscountStrategy discountStrategy) {
		if (discountStrategy == null) {
			throw new IllegalArgumentException("Chiến lược giảm giá không được null.");
		}
		this.discountStrategy = discountStrategy;
	}

	public double calculateFinalPrice(Order order) {
		double orderTotal = order.getTotalCost();
		double discount = discountStrategy.calculateDiscount(orderTotal);
		return Math.max(0, orderTotal - discount);
	}

	public void printCheckoutSummary(Order order) {
		double orderTotal = order.getTotalCost();
		double discount = discountStrategy.calculateDiscount(orderTotal);
		double finalPrice = Math.max(0, orderTotal - discount);

		System.out.println("Chi tiết đơn hàng : " + order.getDescription());
		System.out.println("Tổng trước giảm   : " + CurrencyFormatter.format(orderTotal));
		System.out.println("Chính sách áp dụng: " + discountStrategy.getStrategyName());
		System.out.println("Số tiền được giảm : -" + CurrencyFormatter.format(discount));
		System.out.println("THANH TOÁN CUỐI   : " + CurrencyFormatter.format(finalPrice));
	}

}
