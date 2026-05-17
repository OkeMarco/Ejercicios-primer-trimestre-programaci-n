package com.example.proyecto_final.controller;

import com.example.proyecto_final.repository.EquipoDAO;
import com.example.proyecto_final.model.Equipos;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipos")
public class EstadioController {

    private final EquipoDAO equipoDAO;

    public EquipoDAO(EquipoDAO equipoDAO) {
        this.EquipoDAO = equipoDAO;
    }
}
