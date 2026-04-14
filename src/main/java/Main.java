public class Main {
    public static void main(String[] args) throws Exception {
        DataRetriever data = new DataRetriever();

        System.out.println(data.getVenteParMarque());
        System.out.println(data.getVenteParModele());
        System.out.println(data.getPourcentageVente());
    }
}
