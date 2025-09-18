package com.microPoke.pokeMicro.repository;

import com.microPoke.pokeMicro.DTO.PokemonDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PokeApi", url = "https://pokeapi.co/api/v2")
public interface IPokeClient {

    @GetMapping("/pokemon/{pokemonId}")
    public PokemonDTO getPokemonInfo(@PathVariable ("pokemonId") int pokemonId);

}
