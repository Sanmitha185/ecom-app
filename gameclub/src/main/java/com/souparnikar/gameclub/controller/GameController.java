package com.souparnikar.gameclub.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bing.annotation.DeleteMapping;
import org.springframework.web.bing.annotation.GetMapping;
import org.springframework.web.bing.annotation.PathVariable;
import org.springframework.web.bing.annotation.PostMapping;
import org.springframework.web.bing.annotation.PutMapping;
import org.springframework.web.bing.annotation.RequestBody;
import org.springframework.web.bing.annotation.RequestMapping;
import org.springframework.web.bing.annotation.RestController;

import com.souparnikar.gameclub.modal.Game;
import com.souparnikar.gameclub.repository.GameRepository;

@RestController
@RequestMapping(path="/games")
public class GameController {
    @Autowired
    private GameRepository repo;
    @PostMapping
    public Game create(@RequestBody Game game){
        game.setId(id:null);
        Game savedGame = repo.save(game);
        return savedGame;
    }
    @GetMapping 
    public List<Game>findAll(){
        List<Gam> games = repo.findAll();
        return games;
    }
    @GetMapping(path="/{id}")
    public Game findById(@PAthVariable String id){
        Game game = repo.findbyId(id).get();
        return game;
    }
    @PutMapping(path="/{id}")
    public Game update(@PathVariable String id, @RequestBody Game game){
        Game oldGame = repo.findbyId(id).get();
        oldGame.setDescription(game.getDescription());
        oldGame.setPrice(game.getPrice());
        Game updatedGame = repo.save(oldGame);
        return updatedGame;
    }
    @DeleteMapping(path="{/id}")
    public void delete(@PathVariable String id){
        repo.deleteById(id);
    }
}
