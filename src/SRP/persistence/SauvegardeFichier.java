package SRP.persistence;

import SRP.model.Document;
import java.io.FileWriter;
import java.io.IOException;

public class SauvegardeFichier {

    public void sauvegarder(Document doc) {
        // Nom du fichier : Client_Type.txt (ex: Dupuy_FACTURE.txt)
        String nomFichier = doc.getClient() + "_" + doc.getType() + ".txt";

        try (FileWriter writer = new FileWriter(nomFichier)) {
            writer.write("Document : " + doc.getType() + "\n");
            writer.write("Client : " + doc.getClient() + "\n");
            writer.write("Montant HT : " + doc.getMontantHorsTaxe() + "\n");

            System.out.println(">> Succès : Fichier '" + nomFichier + "' enregistré !");
        } catch (IOException e) {
            System.err.println(">> Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }
}