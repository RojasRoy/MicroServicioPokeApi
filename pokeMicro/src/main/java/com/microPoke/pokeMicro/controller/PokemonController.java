package com.microPoke.pokeMicro.controller;

import com.microPoke.pokeMicro.DTO.PokemonDTO;
import com.microPoke.pokeMicro.repository.IPokeClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PokemonController {

    @Autowired
    private IPokeClient pokeClient;

    @GetMapping("/pokemon/{pokemonId}")
    public PokemonDTO getPokemonInfo(@PathVariable ("pokemonId")int pokemonId){
        return pokeClient.getPokemonInfo(pokemonId);
    }

}
