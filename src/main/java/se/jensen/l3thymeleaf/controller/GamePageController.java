package se.jensen.l3thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import se.jensen.l3thymeleaf.model.Game;
import se.jensen.l3thymeleaf.service.GameCatalogService;

@Controller
@RequestMapping("/games")
public class GamePageController {

    private final GameCatalogService gameCatalogService;

    public GamePageController(GameCatalogService gameCatalogService) {
        this.gameCatalogService = gameCatalogService;
    }

    @GetMapping
    public String listGames(Model model) {
        model.addAttribute("pageTitle", "Spelkatalog");
        model.addAttribute("games", gameCatalogService.findAll());
        model.addAttribute("gameCount", gameCatalogService.findAll().size());
        return "games/list";
    }

    @GetMapping("/{id}")
    public String gameDetails(@PathVariable Long id, Model model) {
        Game game = gameCatalogService.findById(id).orElse(null);

        if (game == null) {
            model.addAttribute("requestedId", id);
            return "games/not-found";
        }

        model.addAttribute("game", game);
        return "games/detail";
    }

    @GetMapping("/genre/{genre}")
    public String gamesByGenre(@PathVariable String genre, Model model) {
        model.addAttribute("selectedGenre", genre);
        model.addAttribute("games", gameCatalogService.findByGenre(genre));
        return "games/genre";
    }

}
