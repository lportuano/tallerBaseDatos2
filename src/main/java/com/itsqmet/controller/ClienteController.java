package com.itsqmet.controller;

import com.itsqmet.entity.Clientes;
import com.itsqmet.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class ClienteController {

    @Autowired
    private ClientesRepository clienteRepository;

    // Redirige al index (fuera de pages)
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // 1. LISTAR CLIENTES (Leer)
    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("nuevoCliente", new Clientes()); // Para el formulario de crear
        return "pages/clientes"; // Ruta de tu HTML
    }

    // 2. GUARDAR / ACTUALIZAR (Crear y Editar)
    @PostMapping("/clientes/guardar")
    public String guardarCliente(@ModelAttribute("nuevoCliente") Clientes cliente) {
        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }

    // 3. FORMULARIO PARA EDITAR
    @GetMapping("/clientes/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        Optional<Clientes> cliente = clienteRepository.findById(id);
        if (cliente.isPresent()) {
            model.addAttribute("nuevoCliente", cliente.get());
            model.addAttribute("clientes", clienteRepository.findAll());
            return "pages/clientes";
        }
        return "pages/clientes";
    }

    // 4. ELIMINAR (Borrar)
    @GetMapping("/clientes/eliminar/{id}")
    public String eliminarCliente(@PathVariable("id") Long id) {
        clienteRepository.deleteById(id);
        return "redirect:/clientes";
    }
}