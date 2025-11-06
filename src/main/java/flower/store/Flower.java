package flower.store;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "flowers")
public class Flower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double sepalLength;

    @Enumerated(EnumType.STRING)
    private FlowerColor color;

    private double price;

    @Enumerated(EnumType.STRING)
    private FlowerType flowerType;

    public Flower(Flower other) {
        this.color = other.color;
        this.price = other.price;
        this.sepalLength = other.sepalLength;
        this.flowerType = other.flowerType;
    }

    public boolean matches(Flower other) {
        return this.color == other.color
                && this.flowerType == other.flowerType
                && this.price == other.price
                && this.sepalLength == other.sepalLength;
    }

    public String getColor() {
        return color.toString();
    }
}
