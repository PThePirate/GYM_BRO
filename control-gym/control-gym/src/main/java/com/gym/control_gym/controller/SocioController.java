/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gym.control_gym.controller;

import com.gym.control_gym.model.Socio;
import com.gym.control_gym.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SocioController {

    @Autowired
    private SocioRepository socioRepository;

    // Ruta para ver la lista y el formulario
    @GetMapping("/socios")
    public String listarSocios(Model model) {
        model.addAttribute("socios", socioRepository.findAll());
        model.addAttribute("nuevoSocio", new Socio()); // Objeto vacío para el formulario
        return "index";
    }

    // Ruta para guardar el socio
    @PostMapping("/guardar")
    public String guardarSocio(Socio socio) {
        socioRepository.save(socio); // ¡Aquí ocurre la magia de JPA!
        return "redirect:/socios"; // Recarga la página para ver al nuevo socio
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminarSocio(@PathVariable("id") Long id) {
    socioRepository.deleteById(id); // JPA busca el ID y lo borra de la DB
    return "redirect:/socios"; // Regresa a la lista actualizada
    }
}