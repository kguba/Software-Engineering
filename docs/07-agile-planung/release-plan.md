# Release Plan

## Annahmen

- Einwöchige Sprints, 2 Personen je ca. 4 h/Woche, begrenztes Copilot-Budget (wie im Sprint Backlog)
- Vorläufige Velocity 7 SP pro Sprint (aus Sprint 1, nach dem ersten Sprint überprüfen)
- Sprint 1 startet nach den Weihnachtsferien in KW 1/2027; Semesterende ca. Ende Januar 2027 (Termin prüfen)
- Reihenfolge und SP aus dem Product Backlog; Verweise auf Anforderungen stehen dort
- Plan wird nach jedem Sprint an Fortschritt und Nutzerfeedback (Klick-Prototyp) angepasst

## Sprintplanung

| Sprint | Zeitraum (Annahme) | Items | SP | Ziel / Release |
|---|---|---|---|---|
| Sprint 1 | KW 1: 04.–10.01.2027 | PB-01 Fundsuche, PB-02 Reservieren, PB-03 Zusage Operator | 7 | Suchen → Reservieren → Zusage (aus Sprint Backlog) |
| Sprint 2 | KW 2: 11.–17.01.2027 | PB-05 Fundmeldung Finder, PB-07 Fotos, PB-08 Abgabe registrieren, PB-04 Abholung | 7 | R1 bereitstellen |
| Sprint 3 | KW 3: 18.–24.01.2027 | PB-12 Registrierung (simuliert), PB-06 Operator erfasst, PB-09 Filter Ort/Zeit | 7 | Ausbau Richtung R2 |
| Sprint 4 | KW 4: 25.–31.01.2027 | PB-10 Kontaktfreigabe & Benachrichtigung, PB-13 Verlustmeldung | 7 | R2 bereitstellen (vor Semesterende) |
| später | nach dem Semester | PB-11, PB-14 (vorher teilen), PB-15, PB-16, PB-17 | 24 | R3 – grob, nicht verbindlich |

## Releases

| Release | Nutzen für Anwender / Szenario | Bereitstellung | Neu hinzukommende Items | Bereits nutzbare Funktionen |
|---|---|---|---|---|
| R1 – „Schlüssel zurück“ | Durchgängiges Szenario: Marianne meldet ihren Fund mit Foto und gibt ihn an der Polizeistation ab; Steffen sucht, reserviert, erhält nach Zusage die Abholdaten und holt den Schlüssel ab (S1, S2, S3). | Ende Sprint 2 (17.01.2027) | PB-01, PB-02, PB-03 (Sprint 1)<br>PB-04, PB-05, PB-07, PB-08 (Sprint 2) | Aus Übung 6: Reservieren, Abholen mit (simulierter) Identitäts-/Eigentumsprüfung, Einlagern/Auslagern in der Fundstation, Fundmeldung durch Operator anlegen, simulierte Benachrichtigung |
| R2 – „Sicher und bequem“ | Finder und Sucher sind registriert; Operator erfasst Funde direkt an der Dienststelle; Sucher filtert nach Ort/Zeit und hinterlegt eine Verlustmeldung; Finder entscheidet über Kontaktfreigabe und wird benachrichtigt. | Ende Sprint 4 (31.01.2027) | PB-06, PB-09, PB-12 (Sprint 3)<br>PB-10, PB-13 (Sprint 4) | Alles aus R1 (Melden, Abgeben, Suchen, Reservieren, Zusage, Abholen) |
| R3 – grob | Abgabeort-Vorschlag, automatischer Abgleich, Gebühr, Dankeschön-Gutschein, Datenlöschung | offen (nach Semesterende) | PB-11, PB-14, PB-15, PB-16, PB-17 | R1 + R2 |
