package cz.cvut.fel.nss.bufetcore.menuservice.controller;

import cz.cvut.fel.nss.bufetcore.menuservice.service.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/menu-items")
public class MenuItemController {

    @Autowired
    private MenuItemService service;

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getMenuItem(@PathVariable int id) {
        try {
            return ResponseEntity.ok().body(service.get(id));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getCause());
        }
    }
}
