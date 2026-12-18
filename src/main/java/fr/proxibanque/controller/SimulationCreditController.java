package fr.proxibanque.controller;

import fr.proxibanque.dto.ResultatSimulationDto;
import fr.proxibanque.dto.SimulationCreditDto;
import fr.proxibanque.service.SimulationCreditService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("simulations")
@RequiredArgsConstructor
public class SimulationCreditController {

    private final SimulationCreditService simulationService;

    @PostMapping("credit")
    public ResultatSimulationDto simuler(@RequestBody @Valid SimulationCreditDto body) {
        return simulationService.simuler(body);
    }
}
