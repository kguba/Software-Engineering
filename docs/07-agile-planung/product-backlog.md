# Product Backlog – Fundbüro-App „Found“

Sortiert nach Nutzen und Abhängigkeiten (Reihenfolge = Priorität, oben zuerst).
Story Points = relativer Restaufwand; **Referenz: PB-05 = 2 SP**. Items ab PB-14 sind bewusst grob.
Story-IDs S1–S3 aus `docs/01-anforderungen/User_Stories.md`, Anforderungs-IDs aus `anforderungen.md`, UC aus `Strukturierte_Anwendungsfaelle.md`.

| ID | Backlog-Item | Story / User Story | Anforderungen | SP (Rest) | Stand / Bemerkung |
|---|---|---|---|---|---|
| PB-01 | Fundsuche per Stichwort (nur veröffentlichte Meldungen, Hinweis bei keinem Treffer) | S2 · US „Fundmeldungen durchsuchen“ | UC #01 (Ausnahme zu 5), N020 · F-Anforderung fehlt noch | 3 | offen – Sucher.fundmeldungenDurchsuchen() wirft Exception |
| PB-02 | Fundgegenstand reservieren | S2 · US „Finder kontaktieren“ | UC #03 (7) | 1 | umgesetzt (Übung 6) – Regel R-A bestätigen, Test vorhanden |
| PB-03 | Zusage durch Operator, erst danach Abholdaten an Sucher | S2 („erhält die Zusage“) | UC #03 (7) | 3 | offen – Befund B1 aus vergleich.md |
| PB-04 | Gegenstand abholen mit Identitäts- und Eigentumsnachweis | S2, S3 | UC #03 (7, Ausnahme) | 2 | umgesetzt, Prüfung nur simuliert – Rest: echte Eigentumsprüfung |
| PB-05 | Fundmeldung durch Finder veröffentlichen (Pflichtfelder prüfen) | S1 · US „Fundgegenstand veröffentlichen“ | F010, N010, N040 | 2 | Referenz-Item (2 SP) – Grundfunktion da, Validierung fehlt |
| PB-06 | Fundmeldung durch Operator erfassen und veröffentlichen | S3 | F025, F010, UC #03 (1–5) | 2 | teilweise – Formularfoto fehlt |
| PB-07 | Fotos zur Fundmeldung hochladen (1–3 Fotos) | S1, S3 · US „Fundgegenstand veröffentlichen“ | F020 | 1 | Methode vorhanden – Begrenzung und Test fehlen |
| PB-08 | Abgabe an der Dienststelle registrieren und einlagern | S1, S3 | F040, UC #02 (6), UC #03 (6) | 2 | teilweise – Ablauf über Fundverwaltung fehlt |
| PB-09 | Fundsuche filtern nach Ort und Zeitraum | S2 | N020 | 2 | offen – Teil von PB-01 abgespalten |
| PB-10 | Kontaktfreigabe festlegen und Besitzer benachrichtigen | S1, S2 · US „Besitzer benachrichtigen“ | F050, N040 | 5 | offen – Regel zur Kontaktfreigabe klären |
| PB-11 | Abgabeort vorschlagen (Liste nahegelegener Stationen) | S1 | F030, UC #02 (7) | 5 | offen – grob |
| PB-12 | Registrierung mit Telefonnummer und Verifizierungscode (simuliert) | S1, S2 | N040, UC #01 (2), UC #02 (2) | 3 | offen – grob |
| PB-13 | Verlustmeldung erstellen | S2 · US „Verlorenen Gegenstand melden“ | UC #01 (Alternativer Ablauf) | 2 | Methode vorhanden – Ablauf fehlt |
| PB-14 | Automatischer Abgleich Verlust-/Fundmeldung | S2 · US „Fundgegenstand identifizieren“ | UC #01 | 8 | grob – vor Umsetzung teilen |
| PB-15 | Gebühr bei Ausgabe erheben | S3 | UC #03 (7) | 3 | grob – Höhe/Regel offen |
| PB-16 | Dankeschön-Gutschein an Finder | S1 · US „Dankeschön erhalten“ | F060 | 3 | grob – optional |
| PB-17 | Finderdaten 30 Tage nach Abschluss löschen | S1 | N040 | 5 | grob |
| PB-18 | Barrierefreiheit (WCAG 2.1 AA) aller Ansichten | S1, S2, S3 | N030 | – | Querschnitt – über Definition of Done |

*Lucid:* Seite „Product Backlog“ im Dokument „Software Engineering – Übung 7“.
