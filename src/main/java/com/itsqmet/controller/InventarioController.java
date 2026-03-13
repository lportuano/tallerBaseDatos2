package com.itsqmet.controller;

import com.itsqmet.entity.Inventario;
import com.itsqmet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class InventarioController {

    @Autowired private InventarioRepository inventarioRepository;
    @Autowired private ProductoRepository productoRepository;

    @GetMapping("/inventario/nuevo")
    public String formulario(Model model) {
        model.addAttribute("inventario", new Inventario());
        model.addAttribute("productos", productoRepository.findAll());
        return "pages/inventario"; // Ruta corregida
    }

    @PostMapping("/inventario/guardar")
    public String guardar(@ModelAttribute Inventario inventario) {
        inventarioRepository.save(inventario);
        return "redirect:/";
    }
}