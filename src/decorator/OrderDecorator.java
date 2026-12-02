package decorator;

public abstract class OrderDecorator implements Order {
	protected final Order wrappedOrder;

	protected OrderDecorator(Order wrappedOrder) {
		this.wrappedOrder = wrappedOrder;
	}

	@Override
	public String getDescription() {
		return wrappedOrder.getDescription();
	}

	@Override
	public double getTotalCost() {
		return wrappedOrder.getTotalCost();
	}

}
