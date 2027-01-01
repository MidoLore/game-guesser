package no.mido.gameguesser;

import java.util.Set;

public record GameDetailDto(
        Long id,
        String name,
        Integer releaseYear,
        String esrbRating,
        String coverImageId,
        Set<String> platforms,
        Set<String> genres,
        Set<String> themes,
        Set<String> gameModes,
        Set<String> gameEngines,
        Set<String> perspectives,
        Set<String> developers,
        Set<String> publishers,
        Set<String> franchises,
        Set<String> series
) {}
