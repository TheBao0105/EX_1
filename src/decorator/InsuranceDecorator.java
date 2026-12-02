package decorator;

public class InsuranceDecorator extends OrderDecorator {
	private static final double INSURANCE_FEE = 50_000;

	public InsuranceDecorator(Order wrappedOrder) {
		super(wrappedOrder);
	}

	@Override
	public String getDescription() {
		return wrappedOrder.getDescription() + " + Bảo hiểm rơi vỡ (+50.000đ)";
	}

	@Override
	public double getTotalCost() {
		return wrappedOrder.getTotalCost() + INSURANCE_FEE;
	}
}
