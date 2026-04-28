package com.example.it210_museum_artifact_management.controller;

import com.example.it210_museum_artifact_management.model.Artifact;
import com.example.it210_museum_artifact_management.repository.ArtifactRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class ArtifactController {
    private final ArtifactRepository artifactRepository;

    @GetMapping
    public String showTable(Model model){
        model.addAttribute("artifacts", artifactRepository.findAll());
        return "artifact-table";
    }

    @GetMapping("/add")
    public String showForm(Model model){
        model.addAttribute("artifact", new Artifact());
        return "artifact-form";
    }
    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute(name = "artifact") Artifact artifact,
            BindingResult result
    ){
        if(result.hasErrors()){
            if(artifact.getId() == null){
                return "artifact-form";
            }else{
                return  "artifact-form-edit";
            }
        }
        artifactRepository.save(artifact);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showFormEdit(@PathVariable("id") Long id, Model model){
        model.addAttribute("artifact", artifactRepository.findById(id).orElseThrow());
        return "artifact-form-edit";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id){
        artifactRepository.deleteById(id);
        return "redirect:/";
    }
}
