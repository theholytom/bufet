
# BufetCore - Microservices Architecture

BufetCore je moderní objednávkový systém pro školní bufet, přestavěný z monolitu do škálovatelné architektury založené na mikroslužbách na popud Pana vedoucího. Každá doména systému je reprezentována samostatnou službou, což zajišťuje lepší údržbu, flexibilitu a možnost nezávislého nasazení.

## Motivace

Motivací je nám nekončící čekání ve školním bufetu. Myslíme si, že efektivním objednávkovým systémem lze tento problém eliminovat.

## 🔧 Architektura

Architektura je založena na Spring Bootu a Spring Cloud s využitím komponent jako API Gateway, Eureka (service discovery), Kafka a PostgreSQL databází. Služby komunikují mezi sebou pomocí REST API nebo asynchronně přes Kafka eventy.

### 🧩 Core Infrastructure
- **API Gateway** (Spring Cloud Gateway): Centrální vstupní bod do systému.
- **Service Discovery** (Eureka): Registrace a vyhledávání služeb.
- **Auth Service**: Ověřování uživatelů přes JWT.
- **Message Broker** (Kafka): Asynchronní komunikace mezi službami.

### 📦 Order Management
- **Order Service**: Správa objednávek, rezervace zboží, komunikace s Payment a Inventory službami.
- **Payment Service**: Správa plateb a integrace s externí platební bránou.

### 🛒 Product Management
- **Inventory Service**: Správa skladu, zajištění dostupnosti položek.
- **Menu Service**: Správa denního menu a jeho rotace.

### 👥 User Management
- **User Service**: Správa dat o uživatelích.

### 🛠️ Support Services
- **Notification Service**: Posílání notifikací na základě událostí (např. objednávka vytvořena).
- **Scheduler Service**: Plánování úloh jako např. uzavření nevyzvednutých objednávek nebo rotace denní nabídky.

## 🗃️ Databáze
Každá služba má vlastní databázi (PostgreSQL), což zajišťuje izolaci dat a umožňuje nezávislý vývoj a správu datových modelů.

## 🔐 Autentizace a autorizace
Systém používá JWT tokeny pro autentizaci a autorizaci uživatelů. Auth Service je zodpovědná za vydávání tokenů.

## 🔄 Asynchronní zpracování
Kafka je využita pro event-driven komunikaci mezi službami, např. při vytvoření objednávky nebo aktualizaci skladu.

## 🔗 Integrace
- **Externí platební brána**: Payment i Order Service komunikují s externím systémem pro ověření platby. Toto není přemětem semestrální práce.

## 🧪 Testování a nasazení
Každá mikroslužba je samostatně testovatelná a nasaditelná. Komunikace probíhá přes HTTP REST nebo Kafka.

## 📌 Plánované rozšíření
- WebSockety pro real-time notifikace.
- Admin dashboard.
- Vícejazyčná podpora.

## 🎉 Release na beta server
Při každém merge requestu do develop branche se pomocí Docker Compose nasadí aktuální microservisy na Dropplet na DigitalOcean. Nalézt ho poté můžeme na adrese [beta.bufet.store](https://beta.bufet.store). Testovací endpoint se nachází [zde](https://beta.bufet.store/notifications/helloEureka).

## 🎶 Git Flow
Pro správu našeho repozitáře využíváme principů gitflow.

## 📝 Dokumentace
Pro lepší pochopení architektury doporučujeme projít [Component Diagram](./architecture/component/index.plantuml). Avšak PlantUML pomalu přestává dávat nápor všech informací, i přes to lze ze zdrojového kódu samotného diagramu ledacos vyčíst.

### Funkční požadavky

1. **Registrace a přihlášení uživatele**  
   Uživatel se může registrovat, přihlásit a spravovat svůj účet (změna hesla, e-mailu, smazání účtu).
2. **Zobrazení nabídky a přidání položek do košíku**  
   Uživatel (vč. prodávajícího, pro lokální prodej) může procházet nabídku bufetu a přidávat produkty do svého košíku.

3. **Vytvoření objednávky**  
   Uživatel (vč. prodávajícího) může odeslat objednávku, která je uložena na serveru a propojena s jeho účtem.

4. **Generování QR kódu pro platbu**  
   Po vytvoření objednávky se automaticky vygeneruje QR kód pro platbu.

5. **Ruční potvrzení platby prodávajícím**  
   Prodávající může ručně potvrdit přijetí platby, čímž se objednávka označí jako „zaplacena“.

6. **Označení objednávky jako připravené**  
   Prodávající může aktualizovat stav objednávky na „připraveno k vyzvednutí“.

7. **Real-time aktualizace stavu objednávky**  
   Zákazník uvidí stav objednávky v reálném čase díky napojení na WebSocket server.

8. **Správa uživatelů manažerem**  
   Manažer může přidávat, upravovat, blokovat a mazat uživatelské účty.

9. **Správa nabídky a skladu**  
   Manažer může přidávat nové položky nabídky a kontrolovat dostupnost produktů na skladu.

10. **Vytvoření menu**  
    Manažer může vytvářet menu z dostupných položek na skladě.

11. **Přidání položek do oblíbených**  
    Uživatel si může ukládat oblíbené produkty pro rychlejší přístup v budoucnu.

### Nefunkční požadavky

1. **Dostupnost**  
   Systém by měl být dostupný minimálně 99 % času během pracovních dní.

2. **Výkon**  
   Aplikace musí odpovědět na běžný požadavek (např. vytvoření objednávky) do 2 sekund v 95 % případů.

3. **Škálovatelnost**  
   Architektura aplikace musí podporovat jednoduché škálování (více uživatelů, více zařízení).

4. **Bezpečnost**  
   Aplikace musí využívat HTTPS, autentizaci a ochranu dat v souladu s GDPR.

5. **Modularita systému**  
   Backend musí být rozdělen do jasně oddělených služeb a vrstev (např. OrderService, PaymentService, UserService).

6. **Podpora real-time komunikace**  
   Backend musí být připraven na implementaci WebSocketů pro zasílání živých aktualizací.

7. **Kompatibilita napříč prohlížeči a zařízeními**  
   Frontend musí běžet na moderních desktopových i mobilních prohlížečích (Chrome, Firefox, Safari, Edge).

8. **Logování a audit**  
   Všechny důležité akce musí být logovány – pro účely ladění, kontroly a auditu.

### UML Class Diagram

Class diagram specifikuje entity, se kterými v rámci aplikaci pracuje, a vztahy mezi nimi.

![uml class diagram](architecture/class/image.png)

### UML Use-case Diagram

Use-case diagram definuje, které případy užití musí systém podporovat a kterým aktérů se tyto případy užití týkají.

![uml use-case diagram](architecture/use-case/image.png)

### UML Component Diagram

Smyslem component diagramu je popsat z jakých logických celků se systém skládá.

![uml component diagram](architecture/component/image.png)

### Role / Aktéři

Jak lze poznat již z diagramů, aplikace podporuje tři druhy uživatelů:

- **Zákazník** -> zákazníkem je např. student, který se rozhodne pro využití aplikace za účelem vytvoření objednávky v bufetu

- **Prodejce** -> prodejcem se rozumí zaměstnanec bufetu, který se stará o obsluhu zákazníků a výdej objednávek, avšak nemá oprávnění pro práci s nabídkou a skladem

- **Manažer / Vedoucí směny** -> manažer je nadřízeným pracovníkem prodejce, tudíž má kromě oprávnění prodejce také několik opránění navíc (viz use-case diagram)

**BufetCore** © 2025 – Architektura založená na microservices pro efektivní správu školní kantýny.