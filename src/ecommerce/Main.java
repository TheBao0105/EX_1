package ecommerce;

import composite.CartItem;
import composite.ProductCombo;
import composite.SingleProduct;
import decorator.BaseOrder;
import decorator.ExpressDeliveryDecorator;
import decorator.GiftWrapDecorator;
import decorator.Order;
import iterator.CartIterator;
import iterator.ShoppingCart;
import strategy.CheckoutContext;
import strategy.FixedAmountDiscountStrategy;
import strategy.PercentageDiscountStrategy;
import util.CurrencyFormatter;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Bước 1: Tạo 2 sản phẩm đơn lẻ (Composite - Leaf)
		CartItem book = new SingleProduct("Sách Design Patterns", 300_000);
		CartItem pen = new SingleProduct("Bút ký", 50_000);

		// Bước 2: Tạo 1 gói Combo Sinh Viên (Composite - Composite)
		ProductCombo studentCombo = new ProductCombo("Combo Sinh Viên");
		studentCombo.addItem(new SingleProduct("Tai nghe", 400_000));
		studentCombo.addItem(new SingleProduct("Chuột", 200_000));

		// Bước 3: Thêm vào giỏ hàng và duyệt bằng Iterator
		ShoppingCart cart = new ShoppingCart();
		cart.addItem(book);
		cart.addItem(pen);
		cart.addItem(studentCombo);

		System.out.println("========== CHI TIẾT GIỎ HÀNG ==========");
		double rawTotal = 0;
		CartIterator iterator = cart.createIterator();
		while (iterator.hasNext()) {
			CartItem item = iterator.next();
			item.display("");
			rawTotal += item.getPrice();
		}
		System.out.println("---------------------------------------");
		System.out.println("Tổng tiền gốc: " + CurrencyFormatter.format(rawTotal));

		// Bước 4: Dùng Decorator bọc dịch vụ Gói quà (+20.000đ) và Giao hỏa tốc
		// (+30.000đ)
		Order order = new BaseOrder(cart);
		order = new GiftWrapDecorator(order);
		order = new ExpressDeliveryDecorator(order);

		System.out.println("\n========== DỊCH VỤ BỔ SUNG ============");
		System.out.println("Mô tả đơn hàng: " + order.getDescription());
		System.out.println("Tổng tiền sau dịch vụ: " + CurrencyFormatter.format(order.getTotalCost()));

		// Bước 5: Dùng Strategy áp dụng giảm giá 10%, sau đó hoán đổi sang giảm trực
		// tiếp 150.000đ
		System.out.println("\n====== THANH TOÁN - CHIẾN LƯỢC 1 ======");
		CheckoutContext checkout = new CheckoutContext(new PercentageDiscountStrategy(10));
		checkout.printCheckoutSummary(order);

		System.out.println("\n====== THANH TOÁN - CHIẾN LƯỢC 2 ======");
		checkout.setDiscountStrategy(new FixedAmountDiscountStrategy(150_000, 500_000));
		checkout.printCheckoutSummary(order);
	}

}
