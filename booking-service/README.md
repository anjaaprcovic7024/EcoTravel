# Booking Service

## Opis poslovne logike

Booking Service je mikroservis zaduzen za upravljanje rezervacijama u sistemu eko-turizma. Servis omogucava:
- Kreiranje, azuriranje i otkazivanje rezervacija
- Upravljanje podacima o gostima
- Definisanje politika otkazivanja sa razlicitim procentima povrata
- Pracenje istorije promena statusa rezervacija
- Upravljanje dodatnim uslugama (add-on items)

### Entiteti

1. **Booking** - Centralni entitet za rezervacije (unitId, guest, startDate, endDate, totalPrice, status)
2. **Guest** - Podaci o gostu (firstName, lastName, email, phone, guestType)
3. **CancellationPolicy** - Politike otkazivanja (policyName, refundPercentage)
4. **BookingStatusLog** - Istorija promena statusa rezervacije
5. **AddOnItem** - Dodatne usluge po rezervaciji (serviceName, price)

### Statusi rezervacije

- `PENDING` - Rezervacija na cekanju
- `CONFIRMED` - Potvrdjena rezervacija
- `CANCELLED` - Otkazana rezervacija

## Implementirani endpointi

### Booking Controller (`/api/bookings`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/bookings` | Preuzimanje svih rezervacija |
| GET | `/api/bookings/{id}` | Preuzimanje rezervacije po ID-u |
| GET | `/api/bookings/filter` | Filtriranje rezervacija po statusu, gostu i datumima |
| POST | `/api/bookings` | Kreiranje nove rezervacije |
| PUT | `/api/bookings/{id}` | Azuriranje postojece rezervacije |
| DELETE | `/api/bookings/{id}` | Brisanje rezervacije |
| POST | `/api/bookings/{id}/confirm` | Potvrda rezervacije |
| POST | `/api/bookings/{id}/cancel` | Otkazivanje rezervacije sa izracunavanjem povrata |
| GET | `/api/bookings/{id}/status-history` | Preuzimanje istorije statusa |
| GET | `/api/bookings/by-email` | Preuzimanje rezervacija po email-u gosta (JOIN upit) |

### Guest Controller (`/api/guests`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/guests` | Preuzimanje svih gostiju |
| GET | `/api/guests/{id}` | Preuzimanje gosta po ID-u |
| POST | `/api/guests` | Kreiranje novog gosta |
| PUT | `/api/guests/{id}` | Azuriranje podataka o gostu |
| DELETE | `/api/guests/{id}` | Brisanje gosta |

### CancellationPolicy Controller (`/api/policies`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/policies` | Preuzimanje svih politika otkazivanja |
| GET | `/api/policies/{id}` | Preuzimanje politike po ID-u |
| POST | `/api/policies` | Kreiranje nove politike |

### AddOnItem Controller (`/api/addons`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/addons` | Preuzimanje svih dodatnih usluga |
| GET | `/api/addons/{id}` | Preuzimanje dodatne usluge po ID-u |
| GET | `/api/addons/booking/{bookingId}` | Preuzimanje usluga za rezervaciju |
| POST | `/api/addons` | Kreiranje nove dodatne usluge |
| DELETE | `/api/addons/{id}` | Brisanje dodatne usluge |

## Validacija podataka

- Svi ulazni podaci se validiraju putem Bean Validation anotacija
- Provera da datum pocetka mora biti pre datuma zavrsetka
- Provera preklapanja rezervacija za istu smestajnu jedinicu
- Provera postojanja gosta i politike otkazivanja pre kreiranja rezervacije

## Slozeni upiti

1. **findByFilters** - Filtriranje rezervacija sa vise opcionalnih parametara
2. **findBookingsByGuestEmail** - JOIN FETCH upit za dobijanje rezervacija po email-u gosta
3. **findOverlappingBookings** - Provera preklapanja datuma za smestajnu jedinicu

## Matematicka kalkulacija

Prilikom otkazivanja rezervacije, sistem izracunava povrat na osnovu politike otkazivanja:
```
refundAmount = totalPrice * (refundPercentage / 100)
```
