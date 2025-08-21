package cz.cvut.fel.nss.bufetcore.menuindexer.controller;

import cz.cvut.fel.nss.bufetcore.menuindexer.elastic.MenuItemElasticsearchRepository;
import cz.cvut.fel.nss.bufetcore.menuindexer.model.MenuItemDocument;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

    private final MenuItemElasticsearchRepository repository;

    public MenuItemController(MenuItemElasticsearchRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Iterable<MenuItemDocument> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemDocument> findById(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

