package cz.cvut.fel.nss.bufetcore.menuservice.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MenuItemEvent {
    private Integer id;
    private String name;
    private String description;
    private String category;
    private boolean available;
    private double price;

    private List<Integer> stockItemIds;
}

