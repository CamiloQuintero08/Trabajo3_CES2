package com.trabajo3.libros.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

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

        Autor autor = autorRepo.findById(autorId).orElse(null);
        if (autor == null) {
            model.addAttribute("error", "El autor no existe");
            return "redirect:/autores";
        }

        FichaAutor ficha = fichaRepo.findByAutorId(autorId);

        model.addAttribute("autor", autor);
        model.addAttribute("ficha", ficha);

        return "fichas/ficha";
    }

    @GetMapping("/form/{autorId}")
    public String formFicha(@PathVariable int autorId, Model model) {

        Autor autor = autorRepo.findById(autorId).orElse(null);
        if (autor == null) {
            return "redirect:/autores";
        }

        FichaAutor ficha = fichaRepo.findByAutorId(autorId);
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

        Autor autor = autorRepo.findById(ficha.getAutorId()).orElse(null);
        if (autor == null) {
            return "redirect:/autores";
        }

        if (result.hasErrors()) {
            model.addAttribute("autor", autor);
            return "fichas/form";
        }

        FichaAutor existente = fichaRepo.findByAutorId(ficha.getAutorId());

        if (existente != null) {
            existente.setSitioWeb(ficha.getSitioWeb());
            existente.setBiografiaBreve(ficha.getBiografiaBreve());
            existente.setAgenciaLiteraria(ficha.getAgenciaLiteraria());
            fichaRepo.save(existente);
        } else {
            ficha.setAutor(autor);
            fichaRepo.save(ficha);
        }

        return "redirect:/fichas/" + ficha.getAutorId();
    }

    @GetMapping("/eliminar/{autorId}")
    public String eliminarFicha(@PathVariable int autorId) {
        Autor autor = autorRepo.findById(autorId).orElse(null);
        if (autor != null) {
            autor.setFichaAutor(null);
            autorRepo.save(autor);
        }
        return "redirect:/fichas/" + autorId;
    }
}
