package com.trabajo3.libros.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.trabajo3.libros.models.Autor;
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

        Autor autor = autorRepo.buscarPorId(autorId);
        if (autor == null) {
            return "redirect:/autores";
        }

        List<Libro> libros = libroRepo.buscarPorAutorId(autorId);

        model.addAttribute("autor", autor);
        model.addAttribute("libros", libros);

        return "libros/lista";
    }

    @GetMapping("/nuevo/{autorId}")
    public String nuevo(@PathVariable int autorId, Model model) {
        Autor autor = autorRepo.buscarPorId(autorId);
        if (autor == null)
            return "redirect:/autores";

        Libro libro = new Libro();
        libro.setAutorId(autorId);

        model.addAttribute("autor", autor);
        model.addAttribute("libro", libro);
        model.addAttribute("generos", generoRepo.listar()); // lista de géneros para checkboxes

        return "libros/form";
    }

    @GetMapping("/editar/{libroId}")
    public String editar(@PathVariable int libroId, Model model) {
        Libro libro = libroRepo.buscarPorId(libroId);
        if (libro == null)
            return "redirect:/autores";

        Autor autor = autorRepo.buscarPorId(libro.getAutorId());

        model.addAttribute("autor", autor);
        model.addAttribute("libro", libro);
        model.addAttribute("generos", generoRepo.listarGenerosConEstadoLibro(libroId)); // géneros con estado

        return "libros/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("libro") Libro libro,
            BindingResult result,
            @RequestParam(required = false) List<Integer> generosSeleccionados,
            Model model) {

        Autor autor = autorRepo.buscarPorId(libro.getAutorId());
        if (autor == null)
            return "redirect:/autores";

        if (result.hasErrors()) {
            model.addAttribute("autor", autor);
            model.addAttribute("generos", generoRepo.listar());
            return "libros/form";
        }

        // Asignar los géneros seleccionados al libro
        libro.setGenerosIds(generosSeleccionados);

        if (libro.getId() == 0) {
            libroRepo.crear(libro);
        } else {
            libroRepo.editar(libro);
        }

        return "redirect:/libros/autor/" + libro.getAutorId();
    }

    @GetMapping("/eliminar/{libroId}")
    public String eliminar(@PathVariable int libroId) {
        Libro libro = libroRepo.buscarPorId(libroId);
        if (libro == null)
            return "redirect:/autores";

        libroRepo.eliminar(libroId);

        return "redirect:/libros/autor/" + libro.getAutorId();
    }
}
