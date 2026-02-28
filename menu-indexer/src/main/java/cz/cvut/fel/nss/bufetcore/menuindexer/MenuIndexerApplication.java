package cz.cvut.fel.nss.bufetcore.menuindexer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

@SpringBootApplication
@EnableElasticsearchRepositories
public class MenuIndexerApplication {

    public static void main(String[] args) {
        SpringApplication.run(MenuIndexerApplication.class, args);
    }

}
