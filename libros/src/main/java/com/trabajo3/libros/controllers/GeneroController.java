package com.trabajo3.libros.controllers;

import com.trabajo3.libros.models.Genero;
import com.trabajo3.libros.repositories.GeneroRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/generos")
public class GeneroController {

    @Autowired
    private GeneroRepository generoRepository;

    // --- CRUD BÁSICO ---
    @GetMapping("/crud")
    public String listarCrud(Model model) {
        model.addAttribute("generos", generoRepository.findAll());
        return "genero/crud_list";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioCrear(Model model) {
        model.addAttribute("genero", new Genero());
        model.addAttribute("accion", "Crear");
        return "genero/crud_form";
    }

    @PostMapping("/guardar/crud")
    public String guardarCrud(@Valid @ModelAttribute Genero genero, BindingResult result, RedirectAttributes flash,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("accion", "Crear");
            return "genero/crud_form";
        }
        generoRepository.save(genero);
        flash.addFlashAttribute("success", "Género creado con éxito.");
        return "redirect:/generos/crud";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
        Genero genero = generoRepository.findById(id).orElse(null);
        if (genero == null)
            return "redirect:/generos/crud";
        model.addAttribute("genero", genero);
        model.addAttribute("accion", "Editar");
        return "genero/crud_form";
    }

    @PostMapping("/actualizar/crud")
    public String actualizarCrud(@Valid @ModelAttribute Genero genero, BindingResult result, RedirectAttributes flash,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("accion", "Editar");
            return "genero/crud_form";
        }
        generoRepository.save(genero);
        flash.addFlashAttribute("success", "Género actualizado con éxito.");
        return "redirect:/generos/crud";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCrud(@PathVariable int id, RedirectAttributes flash) {
        generoRepository.deleteById(id);
        flash.addFlashAttribute("success", "Género eliminado con éxito.");
        return "redirect:/generos/crud";
    }
}
