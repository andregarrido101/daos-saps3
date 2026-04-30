package com.daos.saps3.infrastructure.entrypoiny.rest;

import com.daos.saps3.application.usecase.CalcularSaps3UseCase;
import com.daos.saps3.domain.entity.Saps3;
import com.daos.saps3.infrastructure.entrypoiny.rest.input.Saps3Input;
import com.daos.saps3.infrastructure.entrypoiny.rest.output.Saps3Output;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/saps3")
@RequiredArgsConstructor
public class Saps3Rest {

    private final CalcularSaps3UseCase calcularSaps3UseCase;

    @PostMapping("/calcular")
    public Saps3Output calcular(@RequestBody Saps3Input input) {
        Saps3 saps3 = calcularSaps3UseCase.execute(input);
        return new Saps3Output(saps3.getPontuacao(), saps3.getMortalidade());
    }
}
