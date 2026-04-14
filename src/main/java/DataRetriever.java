import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    public List<VenteParModele> getVenteParModele() throws Exception {
        DBConnection db = new DBConnection();

        List<VenteParModele> result = new ArrayList<>();

        String sql = """
        SELECT mv.marque, mv.modele, SUM(v.quantite) AS nbre_pieces_vendus
        FROM Modele_voiture mv
        JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
        JOIN Vente v ON v.id_piece_auto = pa.id
        GROUP BY mv.marque, mv.modele
    """;

        try (Connection conn = db.getDBConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();) {
            while(rs.next()) {

                VenteParModele obj = new VenteParModele();

                obj.setMarque(rs.getString("marque"));
                obj.setModele(rs.getString("modele"));
                obj.setNbrePiecesVendus(rs.getInt("nbre_pieces_vendus"));

                result.add(obj);
            }
        }

        return result;
    }

    public VenteParMarque getVenteParMarque() throws Exception {
        DBConnection db = new DBConnection();
        String sql = """
        SELECT
        SUM(CASE WHEN mv.marque='KIA' THEN v.quantite ELSE 0 END) AS nbre_piece_kia,
        SUM(CASE WHEN mv.marque='DAEWOO' THEN v.quantite ELSE 0 END) AS nbre_piece_daewoo
        FROM Modele_voiture mv
        JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
        JOIN Vente v ON v.id_piece_auto = pa.id
    """;

        VenteParMarque obj = new VenteParMarque();

        try (Connection conn = db.getDBConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();) {
            if(rs.next()) {

                obj.setNbrePieceKia(rs.getInt("nbre_piece_kia"));
                obj.setNbrePieceDaewoo(rs.getInt("nbre_piece_daewoo"));
            }
        }

        return obj;
    }

    public List<PourcentageVente> getPourcentageVente() throws Exception {
        DBConnection db = new DBConnection();

        List<PourcentageVente> result = new ArrayList<>();

        String sql = """
        SELECT mv.marque,
        ROUND(SUM(v.quantite)*100.0 /
            (SELECT SUM(quantite) FROM Vente WHERE date < '2026-01-01'),2) AS pourcentage
        FROM Modele_voiture mv
        JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
        JOIN Vente v ON v.id_piece_auto = pa.id
        WHERE v.date < '2026-01-01'
        GROUP BY mv.marque
    """;

        try (Connection conn = db.getDBConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();) {
            while(rs.next()) {

                PourcentageVente obj = new PourcentageVente();

                obj.setMarque(rs.getString("marque"));
                obj.setPourcentage(rs.getDouble("pourcentage"));

                result.add(obj);
            }
        }

        return result;
    }
}
