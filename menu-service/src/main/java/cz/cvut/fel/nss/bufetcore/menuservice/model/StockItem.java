package cz.cvut.fel.nss.bufetcore.menuservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StockItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private int quantity;
    private String unit;
    private int reorderLevel;

    @JsonIgnore
    @ManyToMany(mappedBy = "ingredients")
    private List<MenuItem> menuItems = new ArrayList<>();

    public void addQuantity(int amount) {
        this.quantity += amount;
    }

    public void removeQuantity(int amount) {
        this.quantity -= amount;
    }

    public void updateItem(Map<String, Object> details) {
    }

    public boolean isLowStock() {
        return quantity <= reorderLevel;
    }
}


