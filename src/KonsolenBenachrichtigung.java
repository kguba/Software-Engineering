import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * SIMULATION des externen Benachrichtigungsdienstes (SMS / E-Mail).
 * Gibt Nachrichten nur auf der Konsole aus und merkt sie sich für die Tests.
 */
public class KonsolenBenachrichtigung implements IBenachrichtigung {

    private final List<String> gesendeteNachrichten = new ArrayList<>();

    @Override
    public void nachrichtSenden(String empfaenger, String text) {
        String nachricht = "[SIMULATION Benachrichtigung an " + empfaenger + "] " + text;
        gesendeteNachrichten.add(nachricht);
        System.out.println("    " + nachricht);
    }

    public List<String> getGesendeteNachrichten() {
        return Collections.unmodifiableList(gesendeteNachrichten);
    }
}
