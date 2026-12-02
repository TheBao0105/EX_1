package iterator;

import composite.CartItem;

public interface CartIterator {
	boolean hasNext();

	CartItem next();

}
