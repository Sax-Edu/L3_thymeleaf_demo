package se.jensen.l3thymeleaf.model;

import java.math.BigDecimal;

public class Game {

    private final Long id;
    private final String title;
    private final String genre;
    private final String platform;
    private final String description;
    private final BigDecimal price;
    private final boolean featured;

    public Game(Long id, String title, String genre, String platform,
                String description, BigDecimal price, boolean featured) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.description = description;
        this.price = price;
        this.featured = featured;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getPlatform() {
        return platform;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isFeatured() {
        return featured;
    }
}
