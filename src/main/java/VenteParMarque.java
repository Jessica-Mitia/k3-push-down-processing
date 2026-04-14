import java.util.Objects;

public class VenteParMarque {

    private int nbrePieceKia;
    private int nbrePieceDaewoo;

    public int getNbrePieceKia() {
        return nbrePieceKia;
    }

    public void setNbrePieceKia(int nbrePieceKia) {
        this.nbrePieceKia = nbrePieceKia;
    }

    public int getNbrePieceDaewoo() {
        return nbrePieceDaewoo;
    }

    public void setNbrePieceDaewoo(int nbrePieceDaewoo) {
        this.nbrePieceDaewoo = nbrePieceDaewoo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VenteParMarque that = (VenteParMarque) o;
        return nbrePieceKia == that.nbrePieceKia && nbrePieceDaewoo == that.nbrePieceDaewoo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nbrePieceKia, nbrePieceDaewoo);
    }

    @Override
    public String toString() {
        return "VenteParMarque{" +
                "nbrePieceKia=" + nbrePieceKia +
                ", nbrePieceDaewoo=" + nbrePieceDaewoo +
                '}';
    }
}