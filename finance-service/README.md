# Finance Service

## Opis poslovne logike

Finance Service je mikroservis zaduzen za upravljanje finansijskim operacijama u sistemu eko-turizma. Servis omogucava:
- Kreiranje i upravljanje fakturama
- Obrada transakcija i placanja
- Upravljanje poreskim stopama
- Upravljanje metodama placanja
- Integraciju sa Booking Service-om putem OpenFeign klijenta

### Entiteti

1. **Invoice** - Faktura (bookingId, taxRate, subtotal, totalAmount, status, dueDate)
2. **TaxRate** - Poreska stopa (taxName, percentage)
3. **Transaction** - Transakcija placanja (invoice, paymentMethod, amount, transactionDate)
4. **PaymentMethod** - Metoda placanja (methodName, isActive)

### Statusi fakture

- `PENDING` - Faktura ceka placanje
- `PAID` - Faktura placena
- `CANCELLED` - Faktura otkazana

## Dizajn paterni

### Factory Method Pattern

Koristi se za kreiranje razlicitih tipova faktura:
- **RegularInvoiceFactory** - Kreira standardne fakture za obicne goste
- **CorporateInvoiceFactory** - Kreira fakture za korporativne klijente sa posebnim uslovima

### Strategy Pattern

Koristi se za izracunavanje poreza:
- **StandardVatStrategy** - Standardni PDV od 20%
- **EcoFriendlyVatStrategy** - Snizeni PDV od 8% za eko-prijateljske smestaje
- **TourismTaxStrategy** - Turisticka taksa od 15%

Strategija se automatski bira na osnovu tipa smestajne jedinice iz rezervacije.

## Implementirani endpointi

### Invoice Controller (`/api/invoices`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/invoices` | Preuzimanje svih faktura |
| GET | `/api/invoices/{id}` | Preuzimanje fakture po ID-u |
| GET | `/api/invoices/filter` | Filtriranje faktura po statusu, rezervaciji i datumima |
| POST | `/api/invoices` | Kreiranje nove fakture |
| PUT | `/api/invoices/{id}/status` | Azuriranje statusa fakture |
| POST | `/api/invoices/{id}/cancel` | Otkazivanje fakture |

### Transaction Controller (`/api/transactions`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/transactions` | Preuzimanje svih transakcija |
| GET | `/api/transactions/{id}` | Preuzimanje transakcije po ID-u |
| POST | `/api/transactions` | Kreiranje nove transakcije |
| DELETE | `/api/transactions/{id}` | Brisanje transakcije |

### TaxRate Controller (`/api/tax-rates`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/tax-rates` | Preuzimanje svih poreskih stopa |
| GET | `/api/tax-rates/{id}` | Preuzimanje poreske stope po ID-u |
| POST | `/api/tax-rates` | Kreiranje nove poreske stope |

### PaymentMethod Controller (`/api/payment-methods`)

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/payment-methods` | Preuzimanje svih metoda placanja |
| GET | `/api/payment-methods/{id}` | Preuzimanje metode placanja po ID-u |
| GET | `/api/payment-methods/active` | Preuzimanje aktivnih metoda placanja |
| POST | `/api/payment-methods` | Kreiranje nove metode placanja |

## Feign Client - Integracija sa Booking Service

Finance Service komunicira sa Booking Service-om putem OpenFeign klijenta:

```java
@FeignClient(name = "booking-client", url = "${booking-service.url}")
public interface BookingClient {
    BookingDTO getBookingById(Long id);
    List<BookingDTO> getBookingsByGuestId(Long guestId);
    List<BookingDTO> getAllBookings();
}
```

### Resilience4j - Otpornost na greske

- **Circuit Breaker** - Prekida pozive ka nedostupnom servisu nakon 5 neuspelih pokusaja
- **Retry** - 3 automatska pokusaja za operacije citanja
- **Fallback** - Vraca podrazumevane vrednosti kada je servis nedostupan

## Validacija podataka

- Provera da li vec postoji aktivna faktura za rezervaciju
- Provera da je subtotal pozitivan broj
- Provera da datum dospeca nije u proslosti
- Validacija ulaznih podataka putem Bean Validation anotacija

## Slozeni upiti

1. **findByFilters** - Filtriranje faktura sa vise opcionalnih parametara
2. **findInvoicesByTaxRateName** - JOIN FETCH upit za fakture po nazivu poreske stope
3. **getInvoiceStatisticsByStatus** - Agregacija sa GROUP BY za statistiku po statusu

## Matematicka kalkulacija

Prilikom kreiranja fakture, sistem izracunava ukupan iznos:
```
taxAmount = subtotal * (taxRate.percentage / 100)
totalAmount = subtotal + taxAmount
```

## Monitoring

Servis izlaze sledece metrike putem Actuator-a:
- Health status
- Circuit breaker stanje
- Metrike performansi
- Info o aplikaciji
