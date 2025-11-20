package com.trabajo3.libros.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.trabajo3.libros.models.Autor;
import com.trabajo3.libros.models.FichaAutor;
import com.trabajo3.libros.repositories.AutorRepository;
import com.trabajo3.libros.repositories.FichaAutorRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/fichas")
public class FichaAutorController {

    @Autowired
    private AutorRepository autorRepo;

    @Autowired
    private FichaAutorRepository fichaRepo;

    @GetMapping("/{autorId}")
    public String verFicha(@PathVariable int autorId, Model model) {

        Autor autor = autorRepo.buscarPorId(autorId);
        if (autor == null) {
            model.addAttribute("error", "El autor no existe");
            return "redirect:/autores";
        }

        FichaAutor ficha = fichaRepo.buscarPorAutorId(autorId);

        model.addAttribute("autor", autor);
        model.addAttribute("ficha", ficha);

        return "fichas/ficha";
    }

    @GetMapping("/form/{autorId}")
    public String formFicha(@PathVariable int autorId, Model model) {

        Autor autor = autorRepo.buscarPorId(autorId);
        if (autor == null) {
            return "redirect:/autores";
        }

        FichaAutor ficha = fichaRepo.buscarPorAutorId(autorId);
        if (ficha == null) {
            ficha = new FichaAutor();
            ficha.setAutorId(autorId);
        }

        model.addAttribute("autor", autor);
        model.addAttribute("ficha", ficha);

        return "fichas/form";
    }

    @PostMapping("/guardar")
    public String guardarFicha(
            @Valid @ModelAttribute("ficha") FichaAutor ficha,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            Autor autor = autorRepo.buscarPorId(ficha.getAutorId());
            model.addAttribute("autor", autor);
            return "fichas/form";
        }

        FichaAutor existente = fichaRepo.buscarPorAutorId(ficha.getAutorId());

        if (existente == null) {
            fichaRepo.crear(ficha);
        } else {
            fichaRepo.editar(ficha);
        }

        return "redirect:/fichas/" + ficha.getAutorId();
    }
}
