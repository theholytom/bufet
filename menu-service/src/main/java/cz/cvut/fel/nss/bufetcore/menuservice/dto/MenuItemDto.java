package cz.cvut.fel.nss.bufetcore.menuservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MenuItemDto {
    private String name;
    private String description;
    private double price;
    private String category;
    private boolean available;
    private String image;

    private List<Integer> stockItemIds;
}
