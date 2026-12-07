package se.jensen.l3thymeleaf.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.jensen.l3thymeleaf.model.Game;
import se.jensen.l3thymeleaf.service.GameCatalogService;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameApiController {

    private final GameCatalogService gameCatalogService;

    public GameApiController(GameCatalogService gameCatalogService) {
        this.gameCatalogService = gameCatalogService;
    }

    @GetMapping
    public List<Game> getAllGames() {
        return gameCatalogService.findAll();
    }
}
