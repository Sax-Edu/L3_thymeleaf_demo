# L3 – Thymeleaf och webbgränssnitt

Detta är Martins code-along-projekt för lektion 3 i Programmering med Java, fortsättning.
Projektet bygger vidare på idéerna från L2: en `@Controller` för HTML-vyer, en `@RestController`
för JSON och samma service som datakälla.

## Syfte

Visa hur Thymeleaf renderar HTML på serversidan och hur en controller skickar data till en template
via Spring MVC:s `Model`. Projektet innehåller en spelöversikt och en detaljvy som stylas med Bootstrap.

## Förutsättningar

- JDK 21
- Maven 3.6.3 eller senare
- IDE, exempelvis IntelliJ IDEA
- Internetanslutning för Bootstrap CSS via CDN (själva applikationen behöver ingen extern API-tjänst)

## Starta projektet

```bash
mvn spring-boot:run
```

Öppna:

- `http://localhost:8080/games` – spelöversikt med kort
- `http://localhost:8080/games/1` – detaljvy för Hollow Knight
- `http://localhost:8080/api/games` – samma exempeldata som JSON
- `http://localhost:8080/games/999` – enkel vy om spelet inte finns

## Thymeleaf-exempel att titta på

- `xmlns:th` – deklarerar Thymeleaf-namespacet i HTML-dokumentet.
- `${pageTitle}` – hämtar ett attribut från Spring MVC `Model`.
- `th:text` – skriver ut ett värde i HTML-elementets textinnehåll.
- `th:each` – upprepar ett HTML-element för varje objekt i en lista.
- `th:href` och `@{...}` – skapar länkar till applikationens routes.
- `th:if` och `th:unless` – visar eller döljer markup utifrån ett villkor.
- `#numbers.formatDecimal(...)` – formaterar ett numeriskt värde.

`th:text` HTML-escapar innehållet som standard. Använd inte `th:utext` för osanerad information från användare.

## Bootstrap

Projektet laddar Bootstrap 5.3.9 CSS från jsDelivr CDN. Det används för layout och färdiga komponentklasser,
exempelvis `container`, `row`, `col`, `card`, `badge` och `btn`. Vi använder inte Bootstrap JavaScript i detta exempel.

Om CDN:en inte går att nå visas sidan fortfarande, men utan Bootstrap-styling.

## Viktigt om data

Spelen ligger som tillfällig exempeldata i `GameCatalogService`. Ingen databas är inkopplad ännu; det kommer senare i kursen.
