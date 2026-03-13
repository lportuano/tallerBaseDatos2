package com.itsqmet.controller;

import com.itsqmet.entity.Productos;
import com.itsqmet.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/productos/nuevo")
    public String formulario(Model model) {
        model.addAttribute("producto", new Productos());
        return "pages/productos"; // Ruta corregida
    }

    @PostMapping("/productos/guardar")
    public String guardar(@ModelAttribute Productos producto) {
        productoRepository.save(producto);
        return "redirect:/";
    }
}