package cz.cvut.fel.nss.bufetcore.menuindexer.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.util.List;

@Document(indexName = "menuitems")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MenuItemDocument {
    @Id
    private String id;
    private String name;
    private String description;
    private double price;
    private String category;
    private boolean available;
    private List<Long> stockItemIds;
}

