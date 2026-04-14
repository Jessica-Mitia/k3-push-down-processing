import java.util.Objects;

public class PourcentageVente {

    private String marque;
    private double pourcentage;

    public PourcentageVente() {}

    public PourcentageVente(String marque, double pourcentage) {
        this.marque = marque;
        this.pourcentage = pourcentage;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public double getPourcentage() {
        return pourcentage;
    }

    public void setPourcentage(double pourcentage) {
        this.pourcentage = pourcentage;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PourcentageVente that = (PourcentageVente) o;
        return Double.compare(pourcentage, that.pourcentage) == 0 && Objects.equals(marque, that.marque);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marque, pourcentage);
    }

    @Override
    public String toString() {
        return "PourcentageVente{" +
                "marque='" + marque + '\'' +
                ", pourcentage=" + pourcentage +
                '}';
    }
}