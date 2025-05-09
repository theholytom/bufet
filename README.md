
# BufetCore - Microservices Architecture

BufetCore je moderní objednávkový systém pro školní bufet, přestavěný z monolitu do škálovatelné architektury založené na mikroslužbách na popud Pana vedoucího. Každá doména systému je reprezentována samostatnou službou, což zajišťuje lepší údržbu, flexibilitu a možnost nezávislého nasazení.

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

---

**BufetCore** © 2025 – Architektura založená na microservices pro efektivní správu školní kantýny.