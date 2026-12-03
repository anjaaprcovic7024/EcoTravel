# EcoTravel Microservices Platform

Platforma za ekološki turizam razvijena u okviru predmeta **Programiranje Sistema** na RAF-u. Sistem omogućava kompletno upravljanje eco-friendly smještajem, rezervacijama, avanturističkim turama i vodičima.

## O projektu

EcoTravel je zamišljen kao sistem za manje turističke agencije koje nude ekološki odgovoran smještaj (šatori, kolibe, treehouse, glamping, eco lodge) i avanturističke aktivnosti u prirodi. Platforma pokriva:

- Upravljanje smještajnim jedinicama sa dinamičkim cijenama
- Kompletni booking flow sa politikama otkazivanja
- Fakturisanje sa različitim poreskim stopama za eco-friendly smještaj
- Organizaciju avantura sa sistemom ocjenjivanja
- Evidenciju vodiča sa sertifikatima
- Održavanje smještajnih objekata

## Servisi - detaljan opis

### Config Server (:8888)
Centralizovana konfiguracija za sve mikroservise. Omogućava promjenu konfiguracije bez restarta servisa.

### Gateway Service (:8080)
Jedina ulazna tačka u sistem. Funkcionalnosti:
- **Rutiranje** - prosljeđuje zahtjeve odgovarajućim servisima
- **Autentifikacija** - validira API ključeve preko Auth servisa
- **Rate Limiting** - ograničava broj zahtjeva (30 req/10s po IP adresi)
- **Tracing** - dodaje X-Trace-Id svakom zahtjevu za praćenje kroz sistem

### Auth Service (:8083)
Autentifikacija korisnika putem API ključeva.
- Validacija `X-API-KEY` headera
- Podrška za role (ADMIN, USER)
- Gateway poziva ovaj servis za svaki zaštićeni endpoint

### Accommodation Service (:8081)
Upravljanje smještajnim jedinicama.

**Entiteti:**
- **Unit** - smještajna jedinica (SATOR, KOLIBA, TREEHOUSE, GLAMPING, ECO_LODGE)
- **Facility** - sadržaji (WiFi, parking, bazen...) sa dodatnom cijenom
- **PriceTier** - sezonske cijene sa multiplierom
- **AvailabilityCalendar** - kalendar zauzetosti

**Funkcionalnosti:**
- CRUD operacije za smještajne jedinice
- Dinamički izračun cijene (bazna cijena × sezonski multiplier + dodaci)
- Provjera i blokiranje dostupnosti (rezervacija, održavanje, vlasnik)
- Filtriranje po tipu, gradu, maksimalnoj cijeni

### Maintenance Service (:8082)
Održavanje smještajnih objekata.

**Entiteti:**
- **Worker** - radnici (CLEANER, ELECTRICIAN, PLUMBER, HVAC, HANDYMAN)
- **MaintenanceTask** - tipovi zadataka sa procijenjenim trajanjem
- **WorkOrder** - radni nalozi (PENDING → IN_PROGRESS → COMPLETED)

**Funkcionalnosti:**
- Kreiranje radnih naloga za smještajne jedinice
- Dodjeljivanje radnika po specijalnosti
- Praćenje statusa i vremena završetka
- Strategy pattern za određivanje prioriteta zadataka

### Booking Service (:8084)
Rezervacije smještaja.

**Entiteti:**
- **Guest** - gosti (REGULAR ili CORPORATE sa podacima o firmi)
- **Booking** - rezervacija sa statusom (PENDING → CONFIRMED → COMPLETED/CANCELLED)
- **CancellationPolicy** - politike otkazivanja sa procentom povrata
- **AddOnItem** - dodatne usluge

**Funkcionalnosti:**
- Kompletni booking lifecycle
- Validacija dostupnosti (samo jedna aktivna rezervacija po jedinici)
- Automatski izračun povrata pri otkazivanju
- Istorija svih promjena statusa rezervacije
- Podrška za korporativne goste

### Finance Service (:8085)
Fakturisanje i plaćanja.

**Entiteti:**
- **Invoice** - faktura (PENDING → PAID/CANCELLED)
- **Transaction** - transakcije plaćanja
- **PaymentMethod** - načini plaćanja
- **TaxRate** - poreske stope

**Funkcionalnosti:**
- Generisanje faktura na osnovu rezervacija
- Factory pattern za redovne vs. korporativne fakture
- Strategy pattern za izračun poreza:
  - StandardTaxStrategy - standardna stopa
  - EcoFriendlyTaxStrategy - smanjena stopa za eco smještaj
  - TourismTaxStrategy - turistička taksa
- Praćenje transakcija plaćanja

### Adventures Service (:8086)
Avanturističke ture i aktivnosti.

**Entiteti:**
- **Adventure** - avantura sa težinom (LAKA, SREDNJA, TESKA)
- **AdventureCategory** - kategorije (planinarenje, rafting, zip-line...)
- **TimeSlot** - termini sa brojem slobodnih mjesta
- **AdventureReview** - ocjene i recenzije
- **GearRequirement** - potrebna oprema

**Funkcionalnosti:**
- Upravljanje avanturama sa kategorizacijom
- Praćenje slobodnih mjesta po terminima
- Sistem ocjenjivanja sa prosječnom ocjenom
- Factory pattern za filtriranje
- Strategy pattern za rangiranje (po cijeni, ocjeni)

### Guides Service (:8087)
Turistički vodiči.

**Entiteti:**
- **GuideProfile** - profil vodiča sa ocjenom
- **Certification** - sertifikati sa rokom važenja
- **Language** - jezici koje vodič govori

**Funkcionalnosti:**
- Upravljanje profilima vodiča
- Praćenje sertifikata i njihove aktivnosti
- Top vodiči po ocjeni
- Filtriranje vodiča sa aktivnim sertifikatima