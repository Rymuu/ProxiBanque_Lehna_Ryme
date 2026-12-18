package fr.proxibanque.service;

public interface VirementService {
    void virement(String compteSource, String compteDestination, double montant);
}
