package com.itb.inf2em.pizzariae.controller;



import com.itb.inf2em.pizzariae.model.entity.Categoria;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/v1/categoria")
public class  CategoriaController {

    private List<Categoria> categorias = new ArrayList<Categoria>();


    @GetMapping
    public List<Categoria> finadAllCategoria() {

        Categoria c1 = new Categoria();
        c1.setId(1L);
        c1.setNome("Pizzas");
        c1.setDescricao("Categoria das pizzas");
        c1.setCodStatus(true);


        Categoria c2 = new Categoria();
        c2.setId(2L);
        c2.setNome("Bebidas");
        c2.setDescricao("Categoria das bebidas");
        c2.setCodStatus(true);

        categorias.add(c1);
        categorias.add(c2);

        return categorias;
    }
}
