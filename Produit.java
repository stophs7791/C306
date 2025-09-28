public class Produit {
    private static final double TVA = 0.2; 

    private String nom;
    private double prixHT;

    public Produit(String nom, double prixHT) {
        this.nom = nom;
        this.prixHT = prixHT;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrixHT() {
        return prixHT;
    }

    public void setPrixHT(double prixHT) {
        this.prixHT = prixHT;
    }

    // Méthode pour calculer le prix TTC
    public double calculerPrixTTC() {
        return prixHT * (1 + TVA);
    }

    @Override
    public String toString() {
        return "Produit{" +
                "nom='" + nom + '\'' +
                ", prixHT=" + prixHT +
                ", prixTTC=" + calculerPrixTTC() +
                '}';
    }
}
