package no.mido.gameguesser;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "games", indexes = {
        @Index(name = "idx_game_name", columnList = "name")
})
public class Game {
    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    private Integer releaseYear;
    private String esrbRating;
    private String coverImageId;

    @ElementCollection
    @CollectionTable(name = "game_platforms", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "platform")
    private Set<String> platforms = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_genres", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "genre")
    private Set<String> genres = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_themes", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "theme")
    private Set<String> themes = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_modes", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "game_mode")
    private Set<String> gameModes = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_engines", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "game_engine")
    private Set<String> gameEngines = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_perspectives", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "perspective")
    private Set<String> perspectives = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_developers", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "developer")
    private Set<String> developers = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_publishers", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "publisher")
    private Set<String> publishers = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_franchises", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "franchise")
    private Set<String> franchises = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "game_series", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "series")
    private Set<String> series = new HashSet<>();

    protected Game() {}

    public Game(Long id, String name, Integer releaseYear) {
        this.id = id;
        this.name = name;
        this.releaseYear = releaseYear;
    }

    public Game(Long id, String name, Integer releaseYear, String esrbRating, String coverImageId, Set<String> platforms, Set<String> genres, Set<String> themes, Set<String> gameModes, Set<String> gameEngines, Set<String> perspectives, Set<String> developers, Set<String> publishers, Set<String> franchises, Set<String> series) {
        this.id = id;
        this.name = name;
        this.releaseYear = releaseYear;
        this.esrbRating = esrbRating;
        this.coverImageId = coverImageId;
        this.platforms = platforms;
        this.genres = genres;
        this.themes = themes;
        this.gameModes = gameModes;
        this.gameEngines = gameEngines;
        this.perspectives = perspectives;
        this.developers = developers;
        this.publishers = publishers;
        this.franchises = franchises;
        this.series = series;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getEsrbRating() {
        return esrbRating;
    }

    public void setEsrbRating(String esrbRating) {
        this.esrbRating = esrbRating;
    }

    public String getCoverImageId() {
        return coverImageId;
    }

    public void setCoverImageId(String coverImageId) {
        this.coverImageId = coverImageId;
    }

    public Set<String> getPlatforms() {
        return platforms;
    }

    public void setPlatforms(Set<String> platforms) {
        this.platforms = platforms;
    }

    public Set<String> getGenres() {
        return genres;
    }

    public void setGenres(Set<String> genres) {
        this.genres = genres;
    }

    public Set<String> getThemes() {
        return themes;
    }

    public void setThemes(Set<String> themes) {
        this.themes = themes;
    }

    public Set<String> getGameModes() {
        return gameModes;
    }

    public void setGameModes(Set<String> gameModes) {
        this.gameModes = gameModes;
    }

    public Set<String> getGameEngines() {
        return gameEngines;
    }

    public void setGameEngines(Set<String> gameEngines) {
        this.gameEngines = gameEngines;
    }

    public Set<String> getPerspectives() {
        return perspectives;
    }

    public void setPerspectives(Set<String> perspectives) {
        this.perspectives = perspectives;
    }

    public Set<String> getDevelopers() {
        return developers;
    }

    public void setDevelopers(Set<String> developers) {
        this.developers = developers;
    }

    public Set<String> getPublishers() {
        return publishers;
    }

    public void setPublishers(Set<String> publishers) {
        this.publishers = publishers;
    }

    public Set<String> getFranchises() {
        return franchises;
    }

    public void setFranchises(Set<String> franchises) {
        this.franchises = franchises;
    }

    public Set<String> getSeries() {
        return series;
    }

    public void setSeries(Set<String> series) {
        this.series = series;
    }
}
