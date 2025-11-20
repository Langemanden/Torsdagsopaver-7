import java.util.HashMap;
import java.util.Map;

public class Kasseapparat {

    private final Map<String, Vare> alleVarer;
    private final Map<String, Vare> tilbudsVarer;

    public Kasseapparat(Map<String, Vare> alleVarer, Map<String, Vare> tilbudsVarer) {
        this.alleVarer = alleVarer;
        this.tilbudsVarer = tilbudsVarer;
    }

    public void udskrivBon(Kurv kurv) {

        Map<String, Integer> antalPerVare = new HashMap<>();
        for (String varenummer : kurv.getVareNumre()) {
            antalPerVare.merge(varenummer, 1, Integer::sum);
        }

        double total = 0.0;
        double totalNormalPris = 0.0;

        for (Map.Entry<String, Integer> entry : antalPerVare.entrySet()) {
            String varenummer = entry.getKey();
            int antal = entry.getValue();

            Vare normalVare = alleVarer.get(varenummer);
            if (normalVare == null) {
                System.out.println("UKENDT VARE: " + varenummer);
                continue;
            }

            Vare tilbudVare = tilbudsVarer.get(varenummer);

            double normalPris = normalVare.getPris();
            double prisDerSkalBruges = (tilbudVare != null) ? tilbudVare.getPris() : normalPris;

            double linjeTotal = prisDerSkalBruges * antal;
            double normalLinjeTotal = normalPris * antal;

            total += linjeTotal;
            totalNormalPris += normalLinjeTotal;


            System.out.printf("%-20s %3d x %7.2f kr%n",
                    normalVare.getNavn(), antal, prisDerSkalBruges);

            System.out.printf("  Linjetotal: %26.2f kr%n", linjeTotal);


            if (tilbudVare != null) {
                double rabat = linjeTotal - normalLinjeTotal;
                System.out.printf("  SPAR: %31.2f kr%n", rabat);
            }

            System.out.println();
        }
        System.out.printf("Subtotal (normalpris): %12.2f kr%n", totalNormalPris);
        System.out.printf("Total:                 %12.2f kr%n", total);

        double moms = beregnMomsDelAfPris(total, 0.25);
        System.out.printf("Heraf moms (25%%):      %12.2f kr%n", moms);

    }


    private double beregnMomsDelAfPris(double total, double momsSats) {
        double eksMoms = total / (1.0 + momsSats);
        return total - eksMoms;
    }
}
