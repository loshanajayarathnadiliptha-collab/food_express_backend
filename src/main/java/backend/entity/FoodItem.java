package backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class FoodItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private Status status; // AVAILABLE, OUT_OF_STOCK

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonIgnoreProperties("foodItems")
    private Category category;

    public enum Status {
        AVAILABLE, OUT_OF_STOCK
    }
}