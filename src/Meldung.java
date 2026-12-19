import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstrakte Superklasse aus dem Klassendiagramm (Übung 5)
 * mit den gemeinsamen Attributen von Fund- und Verlustmeldung.
 * Komponente: Meldewesen.
 */
public abstract class Meldung {

    private final int meldungId;
    private final String beschreibung;
    private MeldungStatus status;
    private final List<String> fotoUrls = new ArrayList<>();

    protected Meldung(int meldungId, String beschreibung) {
        this.meldungId = meldungId;
        this.beschreibung = beschreibung;
        this.status = MeldungStatus.ERSTELLT;
    }

    public void fotoHochladen(String fotoUrl) {
        fotoUrls.add(fotoUrl);
    }

    // Kapselung: Statuswechsel nur über die fachlichen Methoden der Unterklassen
    protected void statusAendern(MeldungStatus neuerStatus) {
        this.status = neuerStatus;
    }

    public int getMeldungId() {
        return meldungId;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public MeldungStatus getStatus() {
        return status;
    }

    public List<String> getFotoUrls() {
        return Collections.unmodifiableList(fotoUrls);
    }
}
