package fr.proxibanque.service;

import fr.proxibanque.dto.CompteDto;
import fr.proxibanque.dto.OuvertureCompteDto;

import java.util.List;

public interface CompteService {
    CompteDto ouvrir(Long clientId, OuvertureCompteDto dto);
    List<CompteDto> lister(Long clientId);
}
