package com.itsqmet.controller;

import com.itsqmet.entity.Pedidos;
import com.itsqmet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PedidoController {

    @Autowired private PedidoRepository pedidoRepository;
    @Autowired private ClientesRepository clienteRepository; // Asegúrate que se llame así en tu repo
    @Autowired private EmpleadoRepository empleadoRepository;
    @Autowired private ProductoRepository productoRepository; // ¡Añadido para el menú de productos!

    // 1. VISTA ADMINISTRATIVA (Para el cajero)
    @GetMapping("/pedidos/nuevo")
    public String formulario(Model model) {
        model.addAttribute("pedido", new Pedidos());
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("empleados", empleadoRepository.findAll());
        return "pages/pedidos";
    }

    // 2. GUARDAR PEDIDO (Desde administración o desde el cliente)
    @PostMapping("/pedidos/guardar")
    public String guardar(@ModelAttribute Pedidos pedido) {
        pedidoRepository.save(pedido);
        // Te sugiero redirigir a /pedidos o /ordenar para ver el resultado
        return "redirect:/pedidos/nuevo";
    }

    // 3. VISTA PARA EL CLIENTE (El "Kiosco" que mencionamos)
    @GetMapping("/ordenar")
    public String mostrarMenuParaCliente(Model model) {
        model.addAttribute("pedido", new Pedidos());
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("productos", productoRepository.findAll());
        model.addAttribute("empleados", empleadoRepository.findAll());
        return "pages/pedidos";
    }
}