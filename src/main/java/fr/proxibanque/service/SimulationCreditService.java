package fr.proxibanque.service;

import fr.proxibanque.dto.ResultatSimulationDto;
import fr.proxibanque.dto.SimulationCreditDto;

public interface SimulationCreditService {
    ResultatSimulationDto simuler(SimulationCreditDto demande);
}
