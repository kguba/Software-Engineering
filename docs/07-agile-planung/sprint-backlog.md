# Sprint Backlog – Sprint 1

**Dauer:** 1 Woche (KW 1/2027)
**Sprint-Ziel:** Ein Sucher findet über die Suche eine passende Fundmeldung, reserviert sie und erhält die Abholdaten erst nach der Zusage des Operators.

## Annahmen

- Team: 2 Personen, je ca. 4 Stunden pro Woche für das Projekt
- Begrenztes Copilot-Budget: ca. 1 größerer Auftrag pro Item, Rest manuell
- Kapazität ca. 7 SP pro Sprint (erster Richtwert, nach Sprint 1 prüfen)
- Bestehender Code aus Übung 6 ist die Basis, keine UI und keine Datenbank

## Ausgewählte Items (7 SP)

| Item (Story Points) | Akzeptanzkriterien (ergänzt, wo keine vorhanden) | Schritte: Implementierung · Integration · Test |
|---|---|---|
| PB-01 – Fundsuche per Stichwort (3 SP) | • Suchbegriff wird in Bezeichnung und Beschreibung gefunden (Groß-/Kleinschreibung egal)<br>• Nur veröffentlichte Fundmeldungen erscheinen<br>• Kein Treffer: leere Liste und Hinweis „Kein Treffer“ | Impl.: suchen() in Fundverwaltung, über IFundmeldung bereitstellen<br>Int.: Sucher.fundmeldungenDurchsuchen() nutzt die Fundverwaltung<br>Test: Treffer, kein Treffer, reservierte Meldung wird nicht gefunden |
| PB-02 – Fundgegenstand reservieren (1 SP) | • Nur veröffentlichte Meldungen reservierbar (R-A)<br>• Eine Meldung kann nur einmal reserviert werden<br>• Status danach RESERVIERT | Impl.: vorhanden, R-A im Team bestätigen<br>Int.: Aufruf direkt aus Suchergebnis<br>Test: bestehender Test 3 + Test Suche → Reservierung |
| PB-03 – Zusage durch Operator (3 SP) | • Nach Reservierung erhält der Sucher noch keine Abholdaten<br>• Operator erteilt Zusage → Status ZUR_ABHOLUNG_BEREIT, Sucher erhält Fundstation<br>• Operator lehnt ab → Status VEROEFFENTLICHT, Sucher wird informiert<br>• Abholung nur nach Zusage möglich | Impl.: zusageErteilen()/zusageAblehnen() in Fundverwaltung, neuer Status<br>Int.: gegenstandAbholen() prüft Zusage, Benachrichtigung verschieben<br>Test: Zusage → Abholung ok; ohne Zusage → abgelehnt; Ablehnung |

## Definition of Done

1. Code kompiliert ohne Fehler mit `javac src/*.java` und läuft über „SWE1 Main“.
2. Alle Akzeptanzkriterien des Items sind durch einen Test in `Main` nachgewiesen (Soll = Ist).
3. Bestehende Tests laufen weiterhin grün (keine Regression).
4. In die bestehende Komponentenstruktur integriert (Aufruf über die Schnittstelle, z. B. `IFundmeldung`).
5. Simulationen sind im Code gekennzeichnet, neue fachliche Regeln im Team abgestimmt.
6. Änderungen im Implementierungsprotokoll festgehalten.
7. Per Pull Request im Team-Repository gesichert und vom Teammitglied reviewt.
8. Neue Ansichten (ab Prototyp) berücksichtigen N030 Barrierefreiheit.
