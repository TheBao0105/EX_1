package iterator;

import composite.CartItem;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart implements CartAggregate {
	private final List<CartItem> items = new ArrayList<>();

	public void addItem(CartItem item) {
		if (item == null) {
			throw new IllegalArgumentException("Không thể thêm phần tử rỗng vào giỏ hàng.");
		}
		items.add(item);
	}

	public void removeItem(CartItem item) {
		items.remove(item);
	}

	@Override
	public CartIterator createIterator() {
		return new ShoppingCartIterator(items);
	}

}
