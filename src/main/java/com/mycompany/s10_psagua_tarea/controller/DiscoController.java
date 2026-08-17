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
    private DiscosRepository discoRepository;

    @Autowired
    private ArtistaRepository artistaRepository;

    @GetMapping
    public String listarDiscos(Model model) {
        model.addAttribute("discos", discoRepository.findAll());
        return "discos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("disco", new Discos());
        model.addAttribute("artistas", artistaRepository.findAll());
        return "discos/formulario";
    }

    @PostMapping("/guardar")
    public String guardarDisco(@ModelAttribute Discos disco) {
        discoRepository.save(disco);
        return "redirect:/discos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        Discos disco = discoRepository.findById(id).orElse(null);
        model.addAttribute("disco", disco);
        model.addAttribute("artistas", artistaRepository.findAll());
        return "discos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarDisco(@PathVariable("id") Long id) {
        discoRepository.deleteById(id);
        return "redirect:/discos";
    }
}