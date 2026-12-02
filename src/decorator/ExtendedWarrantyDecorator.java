package decorator;

public class ExtendedWarrantyDecorator extends OrderDecorator {
	private static final double WARRANTY_FEE = 120_000;

	public ExtendedWarrantyDecorator(Order wrappedOrder) {
		super(wrappedOrder);
	}

	@Override
	public String getDescription() {
		return wrappedOrder.getDescription() + " + Bảo hành mở rộng (+120.000đ)";
	}

	@Override
	public double getTotalCost() {
		return wrappedOrder.getTotalCost() + WARRANTY_FEE;
	}
}
