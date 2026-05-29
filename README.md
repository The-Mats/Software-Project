# NavInside

NavInside ist ein System zur Innenraumnavigation für Servicetechniker. Die Android-App ermöglicht es Mitarbeitern, ihnen zugewiesene Aufträge einzusehen und sich per QR-Code-Scanning und graphbasierter Navigation zu Wartungsobjekten innerhalb eines Gebäudes führen zu lassen. Das zugehörige Web-Backend erlaubt Administratoren, Standorte, Knoten, Aufgaben und Nutzerkonten zu verwalten sowie Aufträge zuzuweisen.

Die vollständige Aufgabenstellung ist hier einsehbar: [Aufgabenstellung.pdf](Aufgabenstellung.pdf)

---

## Demo

<table width="100%">
  <tr>
    <td width="50%" align="center"><img src="demo/app1.png" width="100%"/></td>
    <td width="50%" align="center"><img src="demo/app2.png" width="100%"/></td>
  </tr>
  <tr>
    <td width="50%" align="center"><img src="demo/app3.png" width="100%"/></td>
    <td width="50%" align="center"><img src="demo/app4.png" width="100%"/></td>
  </tr>
</table>

<img src="demo/website.png" width="100%"/>

---

## Pflichtenheft

Das Pflichtenheft beschreibt die funktionalen und nicht-funktionalen Anforderungen des Systems.

**[Pflichtenheft.pdf ansehen](Pflichtenheft.pdf)**

---

## Entwurfsdokumentation

Die Entwurfsdokumentation enthält Architekturdiagramme, Datenbankschema und Schnittstellenbeschreibungen.

**[Entwurfsdoku.pdf ansehen](Entwurfsdoku.pdf)**

---

## Code-Übersicht

> **Hinweis:** Nicht alle Teile des Codes sind zwingend noch funktionsfähig. Eine Bereinigung des Repositories steht noch aus (TODO).

Das Projekt besteht aus zwei Teilkomponenten:

### `android-app/`

Android-Anwendung (Java, min SDK 26). Einstiegspunkt ist [MainActivity.java](android-app/app/src/main/java/com/example/android_navinside/MainActivity.java).

| Paket | Inhalt |
|---|---|
| `ui/login` | Login-Flow mit JWT-Authentifizierung |
| `ui/home` | Auftragsübersicht (`HomeFragment`, `AuftragsuebersichtFragment`) |
| `ui/navigation` | Schritt-für-Schritt-Navigation (`NavigationFragment`, `CurrentStepFragment`) |
| `ui/capture` | QR-Code-Scanner zur Standortbestimmung (`QRCodeReader`, `CameraFragment`) |
| `ui/dashboard` | Dashboard-Übersicht |
| `ui/setting` | Einstellungen und Logout |
| `ui/sync` | Hintergrundsynchronisierung mit dem Backend (`SyncJob`, `SyncJobs`) |
| `model/` | Room-Entities: `Node`, `Edge`, `Job`, `Task`, `Location`, `Image`, `JobLog` |
| `network/` | Retrofit-Client für Auth, Jobs und Waypoints |
| `persistence/` | Room-Datenbank (`MobileDatabase`) |

### `backend-website/`

Spring Boot Web-Anwendung mit Thymeleaf-Frontend und REST-API für die App. Einstiegspunkt ist [WebApplication.java](backend-website/src/main/java/de/navinside/WebApplication.java).

| Paket | Inhalt |
|---|---|
| `controller/` | Thymeleaf-Controller für Web-UI (Locations, Jobs, Tasks, Accounts) |
| `restController/` | REST-Endpunkte für die Android-App (Auth, Jobs, Waypoints) |
| `model/` | JPA-Entities: `Account`, `Node`, `Edge`, `Job`, `Task`, `Location`, `JobLog` |
| `repository/` | Spring Data JPA Repositories |
| `security/` | JWT-Filter, `SecurityConfiguration`, `AuthService` |

Die Datenbank ist H2 (file-based). Die Konsole ist unter `/console` erreichbar (nur für Entwicklung). Docker-Support ist über [docker-compose.yml](backend-website/docker-compose.yml) und [Dockerfile](backend-website/Dockerfile) vorhanden.
