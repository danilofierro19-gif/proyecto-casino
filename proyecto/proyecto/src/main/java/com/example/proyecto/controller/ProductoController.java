package com.example.proyecto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.proyecto.repository.ProductoRepository;

@Controller //le dice a Spring que esta clase es un controlador de Spring MVC
public class ProductoController {
    @Autowired //inyeccion de dependencias : java conecta el controlador con el repositorio para que pueda acceder a los datos de la base de datos
    private ProductoRepository productoRepository;

    @GetMapping("/")
    public String listarProductos(Model model) {
        //1. buscamos la lista de todos los productos en la base de datos de MySQL
        //2. la guardamos en el modelo para que la vista pueda acceder a ella
        model.addAttribute("productos", productoRepository.findAll());

        return "index";
    }
    @GetMapping("/categorias")
        public String vercategorias(){
        return "categorias";
    }

    @GetMapping("/productos")
    public String listarProductos(@RequestParam (name = "categoria" , required = false)String categoria, Model model){
        if(categoria != null && !categoria.isEmpty()){
            model.addAttribute("productos", productoRepository.findByCategoria(categoria));
        } else {
            model.addAttribute("productos", productoRepository.findAll());
        }
        return "index";
    }
}    

