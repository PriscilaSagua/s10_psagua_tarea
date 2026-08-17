/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.s10_psagua_tarea.controller;
import com.mycompany.s10_psagua_tarea.model.Discos;
import com.mycompany.s10_psagua_tarea.repository.ArtistaRepository;
import com.mycompany.s10_psagua_tarea.repository.DiscosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
/**
 *
 * @author pri
 */
@Controller
@RequestMapping("/discos")
public class DiscoController {
    
@Autowired
    private DiscosRepository discosRepository;

    @Autowired
    private ArtistaRepository artistaRepository;

    // READ: Listar catálogo
    @GetMapping
    public String listarDiscos(Model model) {
        model.addAttribute("discos", discosRepository.findAll());
        return "discos/lista";
    }

    // CREATE: Mostrar formulario de nuevo disco
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("disco", new Discos());
        model.addAttribute("artistas", artistaRepository.findAll());
        return "discos/formulario";
    }

    // CREATE / UPDATE: Guardar datos en la BD
    @PostMapping("/guardar")
    public String guardarDisco(@ModelAttribute("disco") Discos disco) {
        discosRepository.save(disco);
        return "redirect:/discos";
    }

    // UPDATE: Cargar formulario con datos existentes
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        Discos disco = discosRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("disco", disco);
        model.addAttribute("artistas", artistaRepository.findAll());
        return "discos/formulario";
    }

    // DELETE: Eliminar un registro
    @GetMapping("/eliminar/{id}")
    public String eliminarDisco(@PathVariable("id") Long id) {
        discosRepository.deleteById(id);
        return "redirect:/discos";
    }
}