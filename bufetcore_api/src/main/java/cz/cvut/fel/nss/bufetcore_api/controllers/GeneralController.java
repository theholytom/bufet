package cz.cvut.fel.nss.bufetcore_api.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/")
public class GeneralController {

    @Value("${app.version}")
    private String version;

    @GetMapping("/me")
    public String me() {
        return "Project version: " + version;
    }
}
