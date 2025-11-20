public class Main {
    public static void main(String[] args) {
        VareLager lager = new VareLager();
        try {
            lager.indlaesAlleVarer("data/varer.csv");
            lager.indlaesTilbudsVarer("data/tilbud.csv");
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }


        Kurv kurv = new Kurv();
        kurv.tilfoejVare("1234567890123");
        kurv.tilfoejVare("1234567890123");
        kurv.tilfoejVare("2222222222222");

        Kasseapparat kasseapparat = new Kasseapparat(
                lager.getAlleVarer(),
                lager.getTilbudsVarer()
        );

        kasseapparat.udskrivBon(kurv);
    }
}
