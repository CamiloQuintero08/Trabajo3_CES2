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
import com.trabajo3.libros.models.CategoriaAutor;
import com.trabajo3.libros.models.Libro;
import com.trabajo3.libros.repositories.AutorRepository;
import com.trabajo3.libros.repositories.FichaAutorRepository;
import com.trabajo3.libros.repositories.LibroRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorRepository autorRepo;

    @Autowired
    private FichaAutorRepository fichaRepo;

    @Autowired
    private LibroRepository libroRepo;

    @GetMapping
    public String listarAutores(Model model,
                                @RequestParam(defaultValue = "1") int page) {

        List<Autor> autores = autorRepo.listarPaginado(page, 10);
        model.addAttribute("autores", autores);
        model.addAttribute("currentPage", page);

        return "autores/lista";
    }

    @GetMapping("/nuevo")
    public String nuevoAutor(Model model) {
        model.addAttribute("autor", new Autor());
        model.addAttribute("categorias", CategoriaAutor.values());
        return "autores/form";
    }

    @PostMapping("/guardar")
    public String guardarAutor(@Valid @ModelAttribute("autor") Autor autor,
                               BindingResult result,
                               Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categorias", CategoriaAutor.values());
            return "autores/form";
        }

        autorRepo.crear(autor);
        return "redirect:/autores";
    }

    @GetMapping("/editar/{id}")
    public String editarAutor(@PathVariable int id, Model model) {

        Autor autor = autorRepo.buscarPorId(id);
        if (autor == null) {
            return "redirect:/autores";
        }

        model.addAttribute("autor", autor);
        model.addAttribute("categorias", CategoriaAutor.values());
        return "autores/form";
    }

    @PostMapping("/actualizar")
    public String actualizarAutor(@Valid @ModelAttribute("autor") Autor autor,
                                  BindingResult result,
                                  Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categorias", CategoriaAutor.values());
            return "autores/form";
        }

        autorRepo.editar(autor);
        return "redirect:/autores";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAutor(@PathVariable int id) {

        // Eliminar ficha si existe
        fichaRepo.eliminarPorAutorId(id);

        // Eliminar libros del autor
        List<Libro> libros = libroRepo.buscarPorAutorId(id);
        for (Libro libro : libros) {
            libroRepo.eliminar(libro.getId());
        }

        autorRepo.eliminar(id);

        return "redirect:/autores";
    }

    @GetMapping("/buscar")
    public String buscarPorId(@RequestParam("idBusqueda") int id,
                              Model model) {

        Autor autor = autorRepo.buscarPorId(id);

        if (autor == null) {
            model.addAttribute("error", "No se encontró el autor");
            model.addAttribute("autores", autorRepo.listarPaginado(1, 10));
            model.addAttribute("currentPage", 1);
            return "autores/lista";
        }

        model.addAttribute("autores", List.of(autor));
        model.addAttribute("currentPage", 1);
        return "autores/lista";
    }

    @GetMapping("/libros/{autorId}")
    public String verLibrosPorAutor(@PathVariable int autorId, Model model) {

        Autor autor = autorRepo.buscarPorId(autorId);
        if (autor == null) {
            return "redirect:/autores";
        }

        List<Libro> libros = libroRepo.buscarPorAutorId(autorId);

        model.addAttribute("autor", autor);
        model.addAttribute("libros", libros);

        return "libros/lista"; 
    }
}
