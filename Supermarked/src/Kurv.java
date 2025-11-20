import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Kurv {

    private final List<String> vareNumre = new ArrayList<>();

    public void tilfoejVare(String varenummer) {
        vareNumre.add(varenummer);
    }

    public Collection<String> getVareNumre() {
        return vareNumre;
    }
}
