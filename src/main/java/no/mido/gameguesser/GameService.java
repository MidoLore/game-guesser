package no.mido.gameguesser;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final IgdbClient igdbClient;

    public GameService(GameRepository gameRepository, IgdbClient igdbClient) {
        this.gameRepository = gameRepository;
        this.igdbClient = igdbClient;
    }

    /**
     * Returns all games as DTOs.
     */
    @Transactional(readOnly = true)
    public List<GameDetailDto> getGames(){
        return gameRepository.findAll()
                .stream()
                .map(game -> new GameDetailDto(
                        game.getId(),
                        game.getName(),
                        game.getReleaseYear(),
                        game.getEsrbRating(),
                        game.getCoverImageId(),
                        Set.copyOf(game.getPlatforms()),
                        Set.copyOf(game.getGenres()),
                        Set.copyOf(game.getThemes()),
                        Set.copyOf(game.getGameModes()),
                        Set.copyOf(game.getGameEngines()),
                        Set.copyOf(game.getPerspectives()),
                        game.getDevelopers(),
                        game.getPublishers(),
                        Set.copyOf(game.getFranchises()),
                        Set.copyOf(game.getSeries())

                ))
                .toList();
    }

    /**
     * Saves the game to the database. Overwrites any game with the same ID
     * */
    public void insertGame(GameDetailDto dto) {
        gameRepository.save(new Game(
                dto.id(), dto.name(), dto.releaseYear(),
                dto.esrbRating(), dto.coverImageId(),
                dto.platforms(), dto.genres(), dto.themes(),
                dto.gameModes(), dto.gameEngines(), dto.perspectives(),
                dto.developers(), dto.publishers(),
                dto.franchises(), dto.series()
        ));
    }

    private Game toGameEntity(IgdbGameDto dto) {
        Integer releaseYear = (dto.first_release_date() != null)
                ? Instant.ofEpochSecond(dto.first_release_date()).atZone(ZoneOffset.UTC).getYear()
                : null;

        String coverImageId = (dto.cover() != null)
                ? dto.cover().image_id()
                : null;

        String esrbRating = (dto.age_ratings()!= null)
                ? dto.age_ratings().stream()
                .filter(r -> r.organization() != null && "ESRB".equalsIgnoreCase(r.organization().name()))
                .map(r -> r.rating_category() != null ? r.rating_category().rating() : null)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse(null)
                : null;



        return new Game(
                dto.id(),
                dto.name(),
                releaseYear,
                esrbRating,
                coverImageId,
                extractNames(dto.platforms()),
                extractNames(dto.genres()),
                extractNames(dto.themes()),
                extractNames(dto.game_modes()),
                extractNames(dto.game_engines()),
                extractNames(dto.player_perspectives()),
                extractCompanies(dto.involved_companies(), true),
                extractCompanies(dto.involved_companies(), false),
                extractNames(dto.franchises()),
                extractNames(dto.collections())
        );
    }

    private Set<String> extractNames(List<IgdbGameDto.NamedItem> items) {
        if (items == null) return new HashSet<>();

        return items.stream()
                .map(IgdbGameDto.NamedItem::name)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }

    private Set<String> extractCompanies(List<IgdbGameDto.IgdbInvolvedCompany> companies, boolean isDeveloper) {
        if (companies == null) return new HashSet<>();

        return companies.stream()
                .filter(c -> c.company() != null && c.company().name() != null)
                .filter(c -> isDeveloper ? Boolean.TRUE.equals(c.developer()) : Boolean.TRUE.equals(c.publisher()))
                .map(c -> c.company().name())
                .collect(Collectors.toSet());
    }

    @Transactional
    public void importTestBatch(int limit) {
        List<IgdbGameDto> igdbGames = igdbClient.fetchGamesBatch(limit);
        List<Game> entities = new ArrayList<>();

        for (IgdbGameDto igdbGame : igdbGames) {
            Game entity = toGameEntity(igdbGame);
            entities.add(entity);
        }

        gameRepository.saveAll(entities);
    }


}