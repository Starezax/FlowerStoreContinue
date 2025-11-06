package flower.store;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DecoratorTest {

    @Test
    public void testPaperDecoratorAddsPrice() {
        Item bucket = new FlowerBucket();
        Flower flower = new Flower();
        flower.setPrice(20);
        ((FlowerBucket) bucket).addFlower(flower);

        double basePrice = bucket.getPrice();
        Item decorated = new PaperDecorator(bucket);

        assertEquals(basePrice + 13, decorated.getPrice());
    }

    @Test
    public void testRibbonDecoratorAddsPrice() {
        Item bucket = new FlowerBucket();
        Flower flower = new Flower();
        flower.setPrice(15);
        ((FlowerBucket) bucket).addFlower(flower);

        double basePrice = bucket.getPrice();
        Item decorated = new RibbonDecorator(bucket);

        assertEquals(basePrice + 40, decorated.getPrice());
    }

    @Test
    public void testBasketDecoratorAddsPrice() {
        Item bucket = new FlowerBucket();
        Flower flower = new Flower();
        flower.setPrice(10);
        ((FlowerBucket) bucket).addFlower(flower);

        double basePrice = bucket.getPrice();
        Item decorated = new BasketDecorator(bucket);

        assertEquals(basePrice + 4, decorated.getPrice());
    }

    @Test
    public void testMultipleDecoratorsStack() {
        Item bucket = new FlowerBucket();
        Flower flower = new Flower();
        flower.setPrice(30);
        ((FlowerBucket) bucket).addFlower(flower);

        Item decorated = new PaperDecorator(new RibbonDecorator(new BasketDecorator(bucket)));
        double expectedPrice = bucket.getPrice() + 13 + 40 + 4;

        assertEquals(expectedPrice, decorated.getPrice());
    }
}
