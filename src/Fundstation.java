import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Fundstation aus dem Klassendiagramm.
 * Aggregation: Fundstation "verwahrt" 0..* Gegenstand.
 * Komponente: Stationsverwaltung, stellt IStation bereit.
 */
public class Fundstation implements IStation {

    private final int stationId;
    private final String name;
    private final String typ;
    private final String adresse;
    private final String lagerort;
    private final String oeffnungszeiten;

    private final List<Gegenstand> gegenstaende = new ArrayList<>();

    public Fundstation(int stationId, String name, String typ,
                       String adresse, String lagerort, String oeffnungszeiten) {
        this.stationId = stationId;
        this.name = name;
        this.typ = typ;
        this.adresse = adresse;
        this.lagerort = lagerort;
        this.oeffnungszeiten = oeffnungszeiten;
    }

    @Override
    public void gegenstandEinlagern(Gegenstand gegenstand) {
        if (gegenstand == null) {
            throw new IllegalArgumentException("Gegenstand darf nicht null sein.");
        }
        if (!gegenstaende.contains(gegenstand)) {
            gegenstaende.add(gegenstand);
            gegenstand.setFundstation(this);
        }
    }

    @Override
    public void gegenstandAuslagern(Gegenstand gegenstand) {
        if (!gegenstaende.contains(gegenstand)) {
            throw new IllegalStateException("Gegenstand wird nicht in " + name + " verwahrt.");
        }
        gegenstaende.remove(gegenstand);
        gegenstand.setFundstation(null);
    }

    @Override
    public boolean verwahrt(Gegenstand gegenstand) {
        return gegenstaende.contains(gegenstand);
    }

    // OFFEN: echte Entfernungsberechnung ist im Modell nicht festgelegt
    public double entfernungBerechnen(String standort) {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }

    // OFFEN: Öffnungszeiten-Prüfung ist im Modell nicht festgelegt
    public boolean istGeoeffnet(LocalDateTime zeitpunkt) {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }

    public int getStationId() {
        return stationId;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getTyp() {
        return typ;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getLagerort() {
        return lagerort;
    }

    public String getOeffnungszeiten() {
        return oeffnungszeiten;
    }

    public List<Gegenstand> getGegenstaende() {
        return Collections.unmodifiableList(gegenstaende);
    }
}
