# BufetCore

## Popis aplikace

Aplikace představuje jednoduchý objednávkový systém pro školní bufet obohacený o možnost spravovat skladové zásoby bufetu. Student má možnost vyhnout se frontě a objednat si občerstvení na předem ujednaný čas. Po vytvoření objednávky bude nucen zaplatit přes QR kód, který mu bude vygenerován. V ideálním případě by na druhé straně (prodávající) fungovala automatická kontrola přes API libovolné banky, avšak víme, že tento bod nebudeme schopni splnit. Proto bude fungovat ruční kontrola od prodávajícího, přičemž při přijetí platby se posune stav objednávky na straně kupce do fáze *Objednávka byla zaplacena*. Prodávající následně potvrdí připravení objednávky na určitý čas. Rádi bychom řešili i realtime změny v napojení např. na [Socket.io](https://socket.io/), kdyby zákazník viděl změny objednávky bez nutnosti ruční aktualizace.

## Motivace

Motivací je nám nekončící čekání ve školním bufetu. Myslíme si, že efektivním objednávkovým systémem lze tento problém eliminovat.

## Architektura

Architektura aplikace Bufet je založena na moderním přístupu odděleného frontendu (BufetApp) a backendu (BufetCore), který umožňuje snadný rozvoj, škálování a údržbu systému. Apliakce využívá **vícevrstvou architekturu**.

### Frontend

Frontendová část je implementována ve frameworku Vue.js. Vue zajišťuje responsivní a interaktivní uživatelské rozhraní, které umožňuje studentům pohodlně vytvářet a sledovat své objednávky. Mezi hlavní funkce frontendu patří:

* výběr a objednání produktů z nabídky bufetu
* generování QR kódu pro platbu
* zobrazení stavu objednávky v reálném čase (v budoucnu pomocí Socket.io)
* přístup pro prodávajícího ke správě objednávek a skladových zásob

### Backend

Backend je postaven na Spring Boot REST API, které slouží jako jádro aplikace a zajišťuje:

* správu objednávek, jejich stavů a propojení s uživateli
* správu produktů a skladových zásob
* autentizaci a autorizaci uživatelů
* logiku validace a aktualizace stavu objednávek (např. při přijetí platby)
* komunikaci se Socket serverem pro realtime aktualizace (v případě implementace)

### Komunikace mezi frontendem a backendem

Frontend a backend spolu komunikují pomocí REST API. Výměna dat probíhá ve formátu JSON, přičemž frontend odesílá požadavky a z backendu přijímá odpovědi, které pak zpracovává a zobrazuje uživateli.

### Budoucí rozšíření

Architektura počítá s možností nasazení:

* real-time aktualizací přes WebSockety (např. Socket.io na straně frontendu a Spring WebSocket backend)
* připojení k externím API (např. bankovní ověření platby)
* notifikací (např. e-mail, push notifikace)
* admin rozhraní pro správu bufetu (uživatelé, produkty, statistiky)

## Funkční požadavky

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

## Nefunkční požadavky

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

## Návrh

V úvodní fázi tvorby aplikace proběhla pečlivá analýza dané problematiky. Výstupem jsou následující diagramy:

### UML Class Diagram

Class diagram specifikuje entity, se kterými v rámci aplikaci pracuje, a vztahy mezi nimi.

![uml class diagram](architecture/class/image.png)

### UML Use-case Diagram

Use-case diagram definuje, které případy užití musí systém podporovat a kterým aktérů se tyto případy užití týkají.

![uml use-case diagram](architecture/use-case/image.png)

### UML Component Diagram

Smyslem component diagramu je popsat z jakých logických celků se systém skládá.

![uml component diagram](architecture/component/image.png)

### UML Sequence Diagramy

Sekvenční diagramy mají za cíl v detailu modelovat komunikaci mezi jednotlivými vrstvami systému v čase.

#### Přidání položky do Menu

Tento diagram modeluje proces přidání položky do Menu.

![uml sequence diagram - menu item addtion](architecture/sequence/menu_item_addition/image.png)

#### Vytvoření objednávky

Tento diagram modeluje proces vytvoření objednávky včetně přidání položky do košíku.

![uml sequence diagram - order creation](architecture/sequence/order_creation/image.png)

#### Příprava objednávky

Tento diagram modeluje proces přípravy objednávky pro vyzvednutí.

![uml sequence diagram - order preparantion](architecture/sequence/order_preparation/image.png)

#### Vytvoření účtu prodejce

Tento diagram modeluje proces vytvoření nového účtu prodejce.

![uml sequence diagram - shop assistant account creation](architecture/sequence/shop-assistant_account_creation/image.png)

### Role / Aktéři

Jak lze poznat již z diagramů, aplikace podporuje tři druhy uživatelů:

- **Zákazník** -> zákazníkem je např. student, který se rozhodne pro využití aplikace za účelem vytvoření objednávky v bufetu

- **Prodejce** -> prodejcem se rozumí zaměstnanec bufetu, který se stará o obsluhu zákazníků a výdej objednávek, avšak nemá oprávnění pro práci s nabídkou a skladem

- **Manažer / Vedoucí směny** -> manažer je nadřízeným pracovníkem prodejce, tudíž má kromě oprávnění prodejce také několik opránění navíc (viz use-case diagram)