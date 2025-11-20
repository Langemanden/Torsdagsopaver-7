import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class VareLager {

    private Map<String, Vare> alleVarer = new HashMap<>();
    private Map<String, Vare> tilbudsVarer = new HashMap<>();

    public void indlaesAlleVarer(String stiTilVarerCsv) throws IOException {
        alleVarer = laesCsvSomMap(stiTilVarerCsv);
    }

    public void indlaesTilbudsVarer(String stiTilTilbudCsv) throws IOException {
        tilbudsVarer = laesCsvSomMap(stiTilTilbudCsv);
    }

    private Map<String, Vare> laesCsvSomMap(String sti) throws IOException {
        Map<String, Vare> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(sti))) {
            String line = br.readLine();


            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;

                String[] tokens = line.split(";");
               
                String varenummer = tokens[0];
                String navn = tokens[1];
                String dato = tokens[2];
                double pris = Double.parseDouble(tokens[3].replace(",", "."));
                double antalEnhed = Double.parseDouble(tokens[4].replace(",", "."));
                String enhed = tokens[5];

                Vare vare = new Vare(varenummer, navn, dato, pris, antalEnhed, enhed);
                map.put(varenummer, vare);
            }
        }

        return map;
    }

    public Map<String, Vare> getAlleVarer() {
        return alleVarer;
    }

    public Map<String, Vare> getTilbudsVarer() {
        return tilbudsVarer;
    }
}
