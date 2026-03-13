package com.itsqmet.controller;

import com.itsqmet.entity.Empleados;
import com.itsqmet.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmpleadoController {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @GetMapping("/empleados/nuevo")
    public String formulario(Model model) {
        model.addAttribute("empleado", new Empleados());
        return "pages/empleados"; // Ruta corregida
    }

    @PostMapping("/empleados/guardar")
    public String guardar(@ModelAttribute Empleados empleado) {
        empleadoRepository.save(empleado);
        return "redirect:/";
    }
}