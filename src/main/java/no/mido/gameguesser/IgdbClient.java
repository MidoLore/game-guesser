package no.mido.gameguesser;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.List;

@Component
public class IgdbClient {
    private final RestClient http = RestClient.create();
    private final String clientId;
    private final String clientSecret;

    public IgdbClient(@Value("${twitch.client-id}") String clientId,
                      @Value("${twitch.client-secret}") String clientSecret) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    private record Token(@JsonProperty("access_token") String accessToken) {}

    private String fetchToken() {
        var form = new LinkedMultiValueMap<String, String>();
        form.add("client_id", clientId);
        form.add("client_secret", clientSecret);
        form.add("grant_type", "client_credentials");

        Token body = http.post().uri("https://id.twitch.tv/oauth2/token")
                .body(form).retrieve().body(Token.class);
        assert body != null;
        return body.accessToken();
    }

    public String fetchGame(long id) {
        return http.post().uri("https://api.igdb.com/v4/games")
                .header("Client-ID", clientId)
                .header("Authorization", "Bearer " + fetchToken())
                .contentType(MediaType.TEXT_PLAIN)
                .body("""
                        fields name, first_release_date, cover.image_id,
                        age_ratings.organization.name, age_ratings.rating_category.rating,
                        platforms.name, genres.name, themes.name,
                        game_modes.name, game_engines.name, player_perspectives.name,
                        involved_companies.company.name, involved_companies.developer,
                        involved_companies.publisher,
                        franchises.name, collections.name;
                        where id = %d;
                        """.formatted(id))
                .retrieve().body(String.class);
    }

    public String fetchGames(int offset) {
        return http.post().uri("https://api.igdb.com/v4/games")
                .header("Client-ID", clientId)
                .header("Authorization", "Bearer " + fetchToken())
                .contentType(MediaType.TEXT_PLAIN)
                .body("fields name, first_release_date, genres.name; "
                        + "sort id asc; limit 10; offset " + offset + ";")
                .retrieve().body(String.class);
    }

    public List<IgdbGameDto> fetchGamesBatch(int limit) {
        long now = Instant.now().getEpochSecond();
        String query = """
            fields name, first_release_date, cover.image_id,
            age_ratings.organization.name, age_ratings.rating_category.rating,
            platforms.name, genres.name, themes.name,
            game_modes.name, game_engines.name, player_perspectives.name,
            involved_companies.company.name, involved_companies.developer,
            involved_companies.publisher,
            franchises.name, collections.name;
            where parent_game = null & version_parent = null & first_release_date != null & first_release_date <= %d;
            sort id asc; limit %d;
            """.formatted(now, limit);

        IgdbGameDto[] games = http.post()
                .uri("https://api.igdb.com/v4/games")
                .header("Client-ID", clientId)
                .header("Authorization", "Bearer " + fetchToken())
                .contentType(MediaType.TEXT_PLAIN)
                .body(query)
                .retrieve()
                .body(IgdbGameDto[].class);

        return games != null ? List.of(games) : List.of();
    }
}
