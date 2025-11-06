package flower.store;

public abstract class AbstractDecorator extends Item {
    protected Item item;

    public AbstractDecorator(Item item) {
        this.item = item;
    }

    @Override
    public double getPrice() {
        return item.getPrice();
    }
}
