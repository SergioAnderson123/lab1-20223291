package org.example.lab20223291.controller;


import org.example.lab20223291.entity.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
public class HomeController {

    @PostMapping("/creacion/pedido")
    public String crear(@RequestParam("nombre_cliente") String nombre_cliente,
                        @RequestParam("tipo_pedido") String tipo_pedido) {

        System.out.println("nombre_cliente: "+nombre_cliente);
        System.out.println("tipo_pedido: "+tipo_pedido);

        return "redirect:/creacion/pedido";
    }

    @GetMapping("/cambio_datos")
    public String cambioDatos(Model model) {

        Dish dish = new Dish(plato: "Arroz Chaufa");
        model.addAttribute("dish", dish);
        model.addAttribute("tipo_pedido", "Arroz Chaufa");


    }
























}

