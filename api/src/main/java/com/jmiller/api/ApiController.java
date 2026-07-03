package com.jmiller.api;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.jmiller.api.Model.*;

@RestController
public class ApiController {
    
    @PostMapping("/new_game")
    public GameState createNewGame(@RequestBody NewGameRequest newGameRequest) {

        GameState gameState = new GameState(newGameRequest.getDifficulty());

        return gameState;
    }
}
