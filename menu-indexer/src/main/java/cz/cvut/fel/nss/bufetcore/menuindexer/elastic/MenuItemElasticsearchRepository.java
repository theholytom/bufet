package cz.cvut.fel.nss.bufetcore.menuindexer.elastic;

import cz.cvut.fel.nss.bufetcore.menuindexer.model.MenuItemDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface MenuItemElasticsearchRepository extends ElasticsearchRepository<MenuItemDocument, String> {
}

