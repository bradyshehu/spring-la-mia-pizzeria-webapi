package org.lessons.java.spring_la_mia_pizzeria_crud.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_la_mia_pizzeria_crud.models.Pizza;
import org.lessons.java.spring_la_mia_pizzeria_crud.services.PizzaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/pizzas")
public class PizzaRestController {

    @Autowired
    PizzaService service;

    @GetMapping()
    public List<Pizza> index() {
        return service.findAll();
    }

    @GetMapping("/searchByName")
    public List<Pizza> indexFilteredByName (@RequestParam String name) {
        return service.findByName(name);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pizza> show(@PathVariable("id") Integer id) {
        Optional<Pizza> pizza = service.findById(id);

        if(pizza.isEmpty()){
            return new ResponseEntity<Pizza>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Pizza>(pizza.get(), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<Pizza> store(@RequestBody Pizza pizza) {
        return new ResponseEntity<Pizza>(service.create(pizza), HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Pizza> update(@PathVariable("id") Integer id, @RequestBody Pizza pizza) {
        
        if(service.findById(id).isEmpty()){
            return new ResponseEntity<Pizza>(HttpStatus.NOT_FOUND);
        }

        pizza.setId(id);
        return new ResponseEntity<Pizza>(service.update(pizza), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        if(service.findById(id).isEmpty()){
            return new ResponseEntity<Void>(HttpStatus.NOT_FOUND);
        }
        service.deleteById(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}
