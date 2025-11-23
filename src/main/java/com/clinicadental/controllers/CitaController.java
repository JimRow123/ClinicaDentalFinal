package com.clinicadental.controllers;

import com.clinicadental.entities.Cita;     
import com.clinicadental.services.CitaService; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping("/citas")
    public List<Cita> listarCitas() {
        return citaService.listarCitas();
    }
}
