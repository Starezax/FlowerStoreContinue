package flower.store;

public class RibbonDecorator extends AbstractDecorator {
    public RibbonDecorator(Item item) {
        super(item);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 40;
    }
}
