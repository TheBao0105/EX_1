package decorator;

import composite.CartItem;
import iterator.CartIterator;
import iterator.ShoppingCart;

public class BaseOrder implements Order {
	private final ShoppingCart cart;

	public BaseOrder(ShoppingCart cart) {
		this.cart = cart;
	}

	@Override
	public String getDescription() {
		return "Đơn hàng gốc";
	}

	@Override
	public double getTotalCost() {
		double total = 0;
		CartIterator iterator = cart.createIterator();
		while (iterator.hasNext()) {
			CartItem item = iterator.next();
			total += item.getPrice();
		}
		return total;
	}

}
