package composite;

import util.CurrencyFormatter;
import java.util.ArrayList;
import java.util.List;

public class ProductCombo implements CartItem {
	private final String name;
	private final List<CartItem> items = new ArrayList<>();

	public ProductCombo(String name) {
		this.name = name;
	}

	public void addItem(CartItem item) {
		if (item == null || item == this) {
			throw new IllegalArgumentException("Phần tử thêm vào Combo không hợp lệ.");
		}
		items.add(item);
	}

	public void removeItem(CartItem item) {
		items.remove(item);
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public double getPrice() {
		double total = 0;
		for (CartItem item : items) {
			total += item.getPrice();
		}
		return total;
	}

	@Override
	public void display(String indent) {
		System.out.println(indent + "+ [Combo] " + name + " : " + CurrencyFormatter.format(getPrice()));
		for (CartItem item : items) {
			item.display(indent + "    ");
		}
	}

}
