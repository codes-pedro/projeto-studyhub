package org.example.infra.modulos.controller;

import org.example.infra.modulos.service.EstudanteService;

// chamadas dos metodos pela aplicacao visual, nao contem logica alguma
// somente para documentacao e chamadas externas
public class EstudanteController {

    private final EstudanteService estudanteService;

    public EstudanteController(EstudanteService estudanteService) {
        this.estudanteService = estudanteService;
    }
}
