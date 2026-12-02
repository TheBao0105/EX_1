package decorator;

public class GiftWrapDecorator extends OrderDecorator {
	private static final double GIFT_WRAP_FEE = 20_000;

	public GiftWrapDecorator(Order wrappedOrder) {
		super(wrappedOrder);
	}

	@Override
	public String getDescription() {
		return wrappedOrder.getDescription() + " + Gói quà tặng (+20.000đ)";
	}

	@Override
	public double getTotalCost() {
		return wrappedOrder.getTotalCost() + GIFT_WRAP_FEE;
	}

}
