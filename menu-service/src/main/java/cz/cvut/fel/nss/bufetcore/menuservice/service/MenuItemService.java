package cz.cvut.fel.nss.bufetcore.menuservice.service;

import cz.cvut.fel.nss.bufetcore.menuservice.dto.MenuItemDto;
import cz.cvut.fel.nss.bufetcore.menuservice.model.MenuItem;
import cz.cvut.fel.nss.bufetcore.menuservice.repository.MenuItemRepository;
import cz.cvut.fel.nss.bufetcore.menuservice.service.mappers.MenuItemDtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MenuItemService {

    @Autowired
    private MenuItemRepository repo;
    private MenuItemDtoMapper mapper;

    public MenuItem get(int id) {
        return repo.findById(id).get();
    }
}
