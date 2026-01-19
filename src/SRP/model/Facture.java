package SRP.model;

public class Facture extends Document {

    public Facture(String client, double montant) {
        super(client, montant);
    }

    @Override
    public String getType() {
        return "FACTURE";
    }
}