package org.lessons.java.spring_la_mia_pizzeria_crud.services;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_la_mia_pizzeria_crud.models.Offer;
import org.lessons.java.spring_la_mia_pizzeria_crud.models.Pizza;
import org.lessons.java.spring_la_mia_pizzeria_crud.repository.OfferRepository;
import org.lessons.java.spring_la_mia_pizzeria_crud.repository.PizzasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PizzaService {

    @Autowired
    PizzasRepository pizzaRepository;
    @Autowired
    OfferRepository offerRepository;

    // INDEX 
    public List<Pizza> findAll(){
        return pizzaRepository.findAll();
    }
    // ORDINAMENTO ALFABETICO
    public List<Pizza> findAllSortedByName(){
        return pizzaRepository.findAll(Sort.by("name"));
    }
    // FILTRO PER NOME
    public List<Pizza> findByName(String nameToFilter){
        return pizzaRepository.findByNameContainingIgnoreCase(nameToFilter);
    }
    // SHOW
    public Optional<Pizza> findById(Integer id){
        return pizzaRepository.findById(id);
    }
    // CREATE
    public Pizza create(Pizza pizza){
        return pizzaRepository.save(pizza);
    }
    // UPDATE
    public Pizza update(Pizza pizza){
        // MAGARI CONTROLLO SU ID ESISTENTE
        return pizzaRepository.save(pizza);
    }
    // DELETE PER PIZZA
    public void deleteByPizza(Pizza pizza){
        for(Offer offerToDelete : pizza.getOffers()){
            offerRepository.delete(offerToDelete);
        }
        pizzaRepository.delete(pizza);
    }
    // DELETE PER ID
    public void deleteById(Integer id){
        Pizza pizza = findById(id).get();
        for(Offer offerToDelete : pizza.getOffers()){
            offerRepository.delete(offerToDelete);
        }
        pizzaRepository.delete(pizza);
    }

    
}
