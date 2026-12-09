# Klassen-zu-Komponenten-Zuordnung (Übung 5)

Fachlicher Bezug: Fundbüro-App *Found* (Anwendungsfälle Fundmeldung / Verlustmeldung / Abgabe).

| Komponente | Stereotype | Zugeordnete Klassen / Schnittstellen | Bemerkung |
|---|---|---|---|
| Benutzerverwaltung | – | `Benutzer` (abstrakt), `Finder`, `Sucher`, `Operator`, `«interface» Authentifizierbar` | Registrierung und Anmeldung |
| Meldewesen | – | `Meldung` (abstrakt), `Fundmeldung`, `Verlustmeldung`, `Gegenstand`, `Abgleich`, `«interface» Archivierbar` | Kern der Fallstudie |
| Stationsverwaltung | – | `Fundstation` | Ein-/Auslagerung, Öffnungszeiten |
| Mobile App UI | `«presentation»` | – (keine Fachklasse) | Darstellung und Eingabe |
| Benachrichtigungsdienst | `«external»` | – | z. B. SMS/E-Mail bei Kontaktfreigabe |
| Persistenz / Datenbank | `«persistence»` | – | Speicherung aller Fachobjekte |

## Schnittstellen der Komponenten (Aufgabe 3)

| Schnittstelle | bereitgestellt von | benötigt von | typische Operationen |
|---|---|---|---|
| `IAuthentifizierung` | Benutzerverwaltung | UI, Meldewesen | `anmelden`, `registrieren` |
| `IFundmeldung` | Meldewesen | UI | `erstellen`, `veroeffentlichen`, `reservieren`, `archivieren` |
| `IVerlustmeldung` | Meldewesen | UI | `erstellen`, `suchen`, `abgleichen` |
| `IStation` | Stationsverwaltung | UI, Meldewesen | `einlagern`, `auslagern`, `istGeoeffnet` |
| `IBenachrichtigung` | Benachrichtigungsdienst | Meldewesen | `nachrichtSenden` |
| `IPersistenz` | Persistenz | Benutzerverwaltung, Meldewesen, Stationsverwaltung | `speichern`, `laden` |

## Modellentscheidungen (kurz)

1. **Generalisierung:** `Finder`/`Sucher`/`Operator` → abstrakte Superklasse `Benutzer`; `Fundmeldung`/`Verlustmeldung` → abstrakte Superklasse `Meldung`.
2. **Schnittstellen (Klassenebene):** `Authentifizierbar`, `Archivierbar`.
3. **Spezielle Assoziationen:** Komposition Fundmeldung–Gegenstand; Aggregation Fundstation–Gegenstand; Assoziationsklasse `Abgleich` für „passt zu“.
