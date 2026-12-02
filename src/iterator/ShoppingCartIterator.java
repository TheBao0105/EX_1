package iterator;

import composite.CartItem;
import java.util.List;
import java.util.NoSuchElementException;

public class ShoppingCartIterator implements CartIterator {
	private final List<CartItem> items;
	private int currentIndex = 0;

	public ShoppingCartIterator(List<CartItem> items) {
		this.items = items;
	}

	@Override
	public boolean hasNext() {
		return currentIndex < items.size();
	}

	@Override
	public CartItem next() {
		if (!hasNext()) {
			throw new NoSuchElementException("Không còn phần tử nào trong giỏ hàng.");
		}
		return items.get(currentIndex++);
	}
}
