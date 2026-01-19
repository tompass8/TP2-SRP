package SRP.model;

// Classe abstraite : on ne peut pas créer un "Document" vide, ce sera soit une Facture, soit un Devis.
public abstract class Document {
    protected String client;
    protected double montantHorsTaxe;

    public Document(String client, double montantHorsTaxe) {
        this.client = client;
        this.montantHorsTaxe = montantHorsTaxe;
    }

    public String getClient() {
        return client;
    }

    public double getMontantHorsTaxe() {
        return montantHorsTaxe;
    }

    // Méthode abstraite pour forcer les enfants à dire quel type de document c'est
    public abstract String getType();
}