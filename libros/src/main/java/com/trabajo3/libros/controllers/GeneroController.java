package com.trabajo3.libros.controllers;

import com.trabajo3.libros.models.Autor;
import com.trabajo3.libros.models.Genero;
import com.trabajo3.libros.repositories.AutorRepository;
import com.trabajo3.libros.repositories.GeneroRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/generos")
public class GeneroController {

    @Autowired
    private GeneroRepository generoRepository;

    @Autowired
    private AutorRepository autorRepository;

    // --- CRUD BÁSICO ---
    @GetMapping("/crud")
    public String listarCrud(Model model) {
        model.addAttribute("generos", generoRepository.listar());
        return "genero/crud_list";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioCrear(Model model) {
        model.addAttribute("genero", new Genero());
        model.addAttribute("accion", "Crear");
        return "genero/crud_form";
    }

    @PostMapping("/guardar/crud")
    public String guardarCrud(@Valid @ModelAttribute Genero genero, BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) {
            return "genero/crud_form";
        }
        generoRepository.crear(genero);
        flash.addFlashAttribute("success", "Género creado con éxito.");
        return "redirect:/generos/crud";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
        Genero genero = generoRepository.buscarPorId(id);
        if (genero == null) return "redirect:/generos/crud";
        model.addAttribute("genero", genero);
        model.addAttribute("accion", "Editar");
        return "genero/crud_form";
    }

    @PostMapping("/actualizar/crud")
    public String actualizarCrud(@Valid @ModelAttribute Genero genero, BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) return "genero/crud_form";
        generoRepository.editar(genero);
        flash.addFlashAttribute("success", "Género actualizado con éxito.");
        return "redirect:/generos/crud";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCrud(@PathVariable int id, RedirectAttributes flash) {
        generoRepository.eliminar(id);
        flash.addFlashAttribute("success", "Género eliminado con éxito.");
        return "redirect:/generos/crud";
    }

    // --- ASIGNACIÓN N:M A AUTORES ---
    @GetMapping("/asignar/{autorId}")
    public String mostrarFormularioAsignacion(@PathVariable int autorId, Model model) {
        Autor autor = autorRepository.buscarPorId(autorId);
        if (autor == null) return "redirect:/autores";
        List<Genero> generos = generoRepository.listarGenerosConEstado(autorId);
        model.addAttribute("autor", autor);
        model.addAttribute("generos", generos);
        model.addAttribute("accion", "Asignar");
        return "genero/asignar";
    }

    @PostMapping("/asignar/guardar")
    public String guardarAsignaciones(@RequestParam int autorId, 
                                      @RequestParam(required = false) List<Integer> generosSeleccionados, 
                                      RedirectAttributes flash) {
        generoRepository.eliminarAsignaciones(autorId);
        if (generosSeleccionados != null && !generosSeleccionados.isEmpty()) {
            generosSeleccionados.forEach(id -> generoRepository.asignarGenero(autorId, id));
            flash.addFlashAttribute("success", "Géneros asignados correctamente.");
        } else {
            flash.addFlashAttribute("success", "Todas las asignaciones de géneros eliminadas.");
        }
        return "redirect:/generos/asignar/" + autorId;
    }
}
