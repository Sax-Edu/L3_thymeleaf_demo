package se.jensen.l3thymeleaf.service;

import org.springframework.stereotype.Service;
import se.jensen.l3thymeleaf.model.Game;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class GameCatalogService {

    // Tillfällig exempeldata. Databas och Spring Data kopplas in senare i kursen.
    private final List<Game> games = List.of(
            new Game(1L, "Hollow Knight", "Metroidvania", "PC / Switch",
                    "Utforska ett stort sammanhängande kungarike under ytan. Upptäck hemligheter, möt märkliga figurer och utmana svåra fiender.",
                    new BigDecimal("149.00"), true),
            new Game(2L, "Stardew Valley", "Simulation", "PC / Konsol",
                    "Ta över en gammal gård, odla, fiska, lär känna byborna och bygg upp ett nytt liv i Stardew Valley.",
                    new BigDecimal("129.00"), false),
            new Game(3L, "Baldur's Gate 3", "RPG", "PC / PS5 / Xbox",
                    "Samla ett sällskap, fatta svåra beslut och forma berättelsen i ett stort rollspel baserat på Dungeons & Dragons.",
                    new BigDecimal("599.00"), true),
            new Game(4L, "Celeste", "Platformer", "PC / Switch / PlayStation",
                    "Hjälp Madeline att bestiga ett berg i ett precisionsbaserat plattformsspel om utmaningar och uthållighet.",
                    new BigDecimal("199.00"), false),
            new Game(5L, "Hades", "Roguelike", "PC / Switch / PlayStation / Xbox",
                    "Kämpa dig ut ur underjorden i ett snabbt actionspel där varje försök för berättelsen framåt.",
                    new BigDecimal("249.00"), true),
            new Game(6L, "Portal 2", "Puzzle", "PC / Konsol",
                    "Lös kluriga testkammare med en portalpistol och upptäck vad som döljer sig bakom laboratoriets väggar.",
                    new BigDecimal("99.00"), false),
            new Game(66L, "Classic Snake Game", "Simulation", "PC",
                    "Orma runt nått så in i norden",
                    new BigDecimal("999.00"), true)
    );

    public List<Game> findAll() {
        return games;
    }

    public Optional<Game> findById(Long id) {
        return games.stream()
                .filter(game -> game.getId().equals(id))
                .findFirst();
    }

    public List<Game> findByGenre(String genre) {
        return games.stream()
                .filter(game -> game.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

}
