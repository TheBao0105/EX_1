package decorator;

public class ExpressDeliveryDecorator extends OrderDecorator {
	private static final double EXPRESS_DELIVERY_FEE = 30_000;

	public ExpressDeliveryDecorator(Order wrappedOrder) {
		super(wrappedOrder);
	}

	@Override
	public String getDescription() {
		return wrappedOrder.getDescription() + " + Giao hàng hỏa tốc (+30.000đ)";
	}

	@Override
	public double getTotalCost() {
		return wrappedOrder.getTotalCost() + EXPRESS_DELIVERY_FEE;
	}

}
