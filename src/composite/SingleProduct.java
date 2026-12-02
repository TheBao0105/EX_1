package composite;

import util.CurrencyFormatter;
import java.util.ArrayList;
import java.util.List;

import util.CurrencyFormatter;

public class SingleProduct implements CartItem {
	private final String name;
	private final double price;

	public SingleProduct(String name, double price) {
		if (price < 0) {
			throw new IllegalArgumentException("Giá sản phẩm không được âm.");
		}
		this.name = name;
		this.price = price;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public double getPrice() {
		return price;
	}

	@Override
	public void display(String indent) {
		System.out.println(indent + "- " + name + " : " + CurrencyFormatter.format(price));
	}
}
