package no.mido.gameguesser;

import java.util.List;

public record IgdbGameDto(
        Long id,
        String name,
        Long first_release_date,
        IgdbCover cover,
        List<IgdbAgeRating> age_ratings,
        List<NamedItem> platforms,
        List<NamedItem> genres,
        List<NamedItem> themes,
        List<NamedItem> game_modes,
        List<NamedItem> game_engines,
        List<NamedItem> player_perspectives,
        List<IgdbInvolvedCompany> involved_companies,
        List<NamedItem> franchises,
        List<NamedItem> collections
) {
    public record NamedItem(Long id, String name) {}
    public record IgdbCover(Long id, String image_id) {}
    public record IgdbAgeRating(NamedItem organization, RatingCategory rating_category) {}
    public record RatingCategory(Long id, String rating) {}
    public record IgdbInvolvedCompany(NamedItem company, Boolean developer, Boolean publisher) {}
}
