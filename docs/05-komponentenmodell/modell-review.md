# Modell-Review Übung 5

- Geprüfte Diagramme: `docs/05-komponentenmodell/klassendiagramm.png`, `docs/05-komponentenmodell/komponentendiagramm.png`
- Ausgangscommit: `373954951190a655db90ac2f6d5d21a422137bbd`
- Fachliche Referenz: Fundbüro-App Found; Zuordnung in `klassen-zu-komponenten.md`
- Grenzen: Lucid-Chart war ohne Login nicht einsehbar; Review stützt sich auf die committed PNGs. Keine Java-Änderungen in dieser Übung.

| ID | Modellstelle | Befund und Kategorie | Reviewfrage | Antwort des Teams | Entscheidung und Begründung | Änderung |
|---|---|---|---|---|---|---|
| R1 | Klassendiagramm: `Benutzer` ← `Finder`/`Sucher`/`Operator` | **offene Entscheidung** – Ist-ein-Beziehung für Operator ist diskutierbar (Mitarbeiter vs. App-Nutzer). | Soll `Operator` wirklich von `Benutzer` erben, oder lieber nur `Authentifizierbar` realisieren? | Nur `Authentifizierbar` realisieren, nicht von `Benutzer` erben. | Übernommen: Operator ist Mitarbeiterrolle (Name/Dienstgrad), kein App-Nutzer wie Finder/Sucher. Gemeinsam bleibt nur die Anmeldung über das Interface. | Klassendiagramm angepasst: keine Generalisierung Operator→Benutzer; `operatorId` ergänzt. |
| R2 | Klassendiagramm: Komposition `Fundmeldung *-- Gegenstand` | **begründbare Alternative** – Komposition setzt gemeinsamen Lebenszyklus voraus. | Soll der Gegenstand mit der Fundmeldung gelöscht werden (Komposition), oder reicht Aggregation/Assoziation? | Komposition behalten. | Beibehalten: Der konkrete Fundgegenstand entsteht mit der Fundmeldung und gehört zu genau dieser 1:1-Beziehung. | keine (bewusst beibehalten) |
| R3 | Komponentendiagramm: `Meldewesen` benötigt `IAuthentifizierung` und `IStation` | **mögliches fachliches Missverständnis** – Schnittstellenzuordnung muss zu Verantwortlichkeiten passen. | Soll Identität prüfen und Einlagerung wirklich über Komponenten-Schnittstellen laufen, oder gehört das eher in die UI-Orchestrierung? | Über Komponenten-Schnittstellen. | Beibehalten: Meldewesen braucht Stations- und Auth-Dienste fachlich; die UI orchestriert nur Aufrufe und besitzt die Logik nicht. | keine (bewusst beibehalten); Notiz in Zuordnung präzisiert |
