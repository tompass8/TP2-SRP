package SRP.service;

public class CalculateurTVA {

    private static final double TAUX_TVA = 0.20; // 20%

    public double calculerMontantTVA(double montantHT) {
        return montantHT * TAUX_TVA;
    }

    public double calculerMontantTTC(double montantHT) {
        return montantHT * (1 + TAUX_TVA);
    }
}