package com.dest1.reserva.controllers;


import com.dest1.reserva.entities.Reserva;
import com.dest1.reserva.repositories.ReservaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/reservas")
@RestController

public class ReservaController {

    private final ReservaRepository repository;

    public ReservaController (ReservaRepository repository) {this.repository = repository; }

    @GetMapping

    public List<Reserva> mostrar() {return repository.findAll();}



    @PostMapping
    public void criar(@RequestBody Reserva p){repository.save(p);}
    }
