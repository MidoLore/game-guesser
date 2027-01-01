package no.mido.gameguesser;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/v1/games")
public class GameController {

    private final GameService gameService;
    private IgdbClient igdbClient;

    public GameController(GameService gameService, IgdbClient igdbClient) {
        this.gameService = gameService;
        this.igdbClient = igdbClient;
    }

    @GetMapping
    public List<GameDetailDto> getGames() {
        return gameService.getGames();
    }

    @PostMapping
    public void addNewGame(GameDetailDto game){
        gameService.insertGame(game);
    }

    @GetMapping("/igdb-test/1")
    public void testIgdb() {
        gameService.importTestBatch(100);
    }


    public List<Game> getGameById(){
        return null;
    }
}
