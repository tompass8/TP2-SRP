package SRP.model;

public class Devis extends Document {

    public Devis(String client, double montant) {
        super(client, montant);
    }

    @Override
    public String getType() {
        return "DEVIS";
    }
}