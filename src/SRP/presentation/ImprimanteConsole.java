package SRP.presentation;

import SRP.model.Document;
import SRP.service.CalculateurTVA;

public class ImprimanteConsole {

    // On a besoin du calculateur pour afficher les infos calculées, mais on ne fait pas le calcul ici.
    private CalculateurTVA calculateur = new CalculateurTVA();

    public void afficherDetails(Document doc) {
        double tva = calculateur.calculerMontantTVA(doc.getMontantHorsTaxe());
        double ttc = calculateur.calculerMontantTTC(doc.getMontantHorsTaxe());

        System.out.println("=================================");
        System.out.println("Type   : " + doc.getType());
        System.out.println("Client : " + doc.getClient());
        System.out.println("HT     : " + doc.getMontantHorsTaxe() + " €");
        System.out.println("TVA    : " + tva + " €");
        System.out.println("TTC    : " + ttc + " €");
        System.out.println("=================================");
    }
}