import java.util.Objects;

public class VenteParModele {

    private String marque;
    private String modele;
    private int nbrePiecesVendus;

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getNbrePiecesVendus() {
        return nbrePiecesVendus;
    }

    public void setNbrePiecesVendus(int nbrePiecesVendus) {
        this.nbrePiecesVendus = nbrePiecesVendus;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VenteParModele that = (VenteParModele) o;
        return nbrePiecesVendus == that.nbrePiecesVendus && Objects.equals(marque, that.marque) && Objects.equals(modele, that.modele);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marque, modele, nbrePiecesVendus);
    }

    @Override
    public String toString() {
        return "VenteParModele{" +
                "marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", nbrePiecesVendus=" + nbrePiecesVendus +
                '}';
    }
}