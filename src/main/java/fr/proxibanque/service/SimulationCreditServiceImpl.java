package fr.proxibanque.service;

import fr.proxibanque.dto.ResultatSimulationDto;
import fr.proxibanque.dto.SimulationCreditDto;
import fr.proxibanque.dto.TypeCredit;
import org.springframework.stereotype.Service;

@Service
public class SimulationCreditServiceImpl implements SimulationCreditService {

    @Override
    public ResultatSimulationDto simuler(SimulationCreditDto demande) {
        TypeCredit type = demande.type();
        if (demande.dureeMois() > type.getDureeMaxMois()) {
            throw new IllegalArgumentException(
                    "Durée maximum pour un crédit " + type + " : " + type.getDureeMaxMois() + " mois");
        }

        double capital = demande.montant();
        int n = demande.dureeMois();
        double tauxMensuel = type.getTauxAnnuel() / 12;

        // Formule de la mensualité constante : M = C * t / (1 - (1 + t)^-n)
        double mensualite = capital * tauxMensuel / (1 - Math.pow(1 + tauxMensuel, -n));
        double coutTotal = mensualite * n;

        return new ResultatSimulationDto(
                type,
                capital,
                n,
                type.getTauxAnnuel(),
                arrondir(mensualite),
                arrondir(coutTotal),
                arrondir(coutTotal - capital));
    }

    private double arrondir(double valeur) {
        return Math.round(valeur * 100) / 100.0;
    }
}
