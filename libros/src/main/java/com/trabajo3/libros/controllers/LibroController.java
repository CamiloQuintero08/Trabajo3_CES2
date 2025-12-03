package com.trabajo3.libros.controllers;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.trabajo3.libros.models.Autor;
import com.trabajo3.libros.models.Genero;
import com.trabajo3.libros.models.Libro;
import com.trabajo3.libros.repositories.AutorRepository;
import com.trabajo3.libros.repositories.GeneroRepository;
import com.trabajo3.libros.repositories.LibroRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroRepository libroRepo;

    @Autowired
    private AutorRepository autorRepo;

    @Autowired
    private GeneroRepository generoRepo;

    @GetMapping("/autor/{autorId}")
    public String listarPorAutor(@PathVariable int autorId, Model model) {

        Autor autor = autorRepo.findById(autorId).orElse(null);
        if (autor == null) {
            return "redirect:/autores";
        }

        List<Libro> libros = libroRepo.findByAutorId(autorId);

        model.addAttribute("autor", autor);
        model.addAttribute("libros", libros);

        return "libros/lista";
    }

    @GetMapping("/nuevo/{autorId}")
    public String nuevo(@PathVariable int autorId, Model model) {
        Autor autor = autorRepo.findById(autorId).orElse(null);
        if (autor == null)
            return "redirect:/autores";

        Libro libro = new Libro();
        libro.setAutorId(autorId);

        model.addAttribute("autor", autor);
        model.addAttribute("libro", libro);
        model.addAttribute("generos", generoRepo.findAll());

        return "libros/form";
    }

    @GetMapping("/editar/{libroId}")
    public String editar(@PathVariable int libroId, Model model) {
        Libro libro = libroRepo.findById(libroId).orElse(null);
        if (libro == null)
            return "redirect:/autores";

        Autor autor = libro.getAutor();
        if (autor == null && libro.getAutorId() != null) {
            autor = autorRepo.findById(libro.getAutorId()).orElse(null);
        }

        model.addAttribute("autor", autor);
        model.addAttribute("libro", libro);

        List<Genero> allGeneros = generoRepo.findAll();
        List<Integer> assignedIds = libro.getGeneros().stream().map(Genero::getId).collect(Collectors.toList());

        for (Genero g : allGeneros) {
            g.setAsignado(assignedIds.contains(g.getId()));
        }

        model.addAttribute("generos", allGeneros);

        return "libros/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("libro") Libro libro,
            BindingResult result,
            @RequestParam(required = false) List<Integer> generosSeleccionados,
            Model model) {

        Autor autor = autorRepo.findById(libro.getAutorId()).orElse(null);
        if (autor == null)
            return "redirect:/autores";

        if (result.hasErrors()) {
            model.addAttribute("autor", autor);
            model.addAttribute("generos", generoRepo.findAll());
            return "libros/form";
        }

        libro.setAutor(autor);

        if (generosSeleccionados != null) {
            List<Genero> generos = generoRepo.findAllById(generosSeleccionados);
            libro.setGeneros(generos);
        } else {
            libro.setGeneros(new ArrayList<>());
        }

        libroRepo.save(libro);

        return "redirect:/libros/autor/" + libro.getAutorId();
    }

    @GetMapping("/eliminar/{libroId}")
    public String eliminar(@PathVariable int libroId) {
        Libro libro = libroRepo.findById(libroId).orElse(null);
        if (libro == null)
            return "redirect:/autores";

        int autorId = libro.getAutorId();
        libroRepo.deleteById(libroId);

        return "redirect:/libros/autor/" + autorId;
    }
}
