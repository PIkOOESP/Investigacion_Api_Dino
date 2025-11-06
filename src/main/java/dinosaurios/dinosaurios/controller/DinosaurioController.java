package dinosaurios.dinosaurios.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dinosaurios.dinosaurios.entity.Dinosaurio;
import dinosaurios.dinosaurios.repository.DinosaurioRepository;

@RestController
@RequestMapping("/dinosaurios")
public class DinosaurioController {
    
    private DinosaurioRepository dinosaurioRepository;

    @GetMapping("/lista")
    public List<Dinosaurio> listaDinosaurios() {
        return dinosaurioRepository.findAll();
    }
}
