import model.Facture;
import model.Devis;
import presentation.ImprimanteConsole;
import persistence.SauvegardeFichier;

public class Main {
    public static void main(String[] args) {
        // 1. Création des données (Models)
        Facture maFacture = new Facture("Passerman.co", 50000.0);
        Devis monDevis = new Devis("Spark", 120000.0);

        // 2. Préparation des outils (Services)
        ImprimanteConsole imprimante = new ImprimanteConsole();
        SauvegardeFichier sauvegarde = new SauvegardeFichier();

        // 3. Exécution pour la Facture
        System.out.println("--- Traitement Facture ---");
        imprimante.afficherDetails(maFacture);
        sauvegarde.sauvegarder(maFacture);

        System.out.println(); // Saut de ligne

        // 4. Exécution pour le Devis
        System.out.println("--- Traitement Devis ---");
        imprimante.afficherDetails(monDevis);
        sauvegarde.sauvegarder(monDevis);
    }
}