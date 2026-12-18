# 7. Symulator modelu epidemicznego
Aplikacja umożliwiająca: przeprowadzanie symulacji rozprzestrzeniania się epidemii, modyfikowanie wybranych parametrów symulacji, takich, jak parametry transmisji i wyzdrowienia, zapis wyników symulacji do pliku (lub dowolnej innej warstwy trwałości danych) oraz zaprezentowanie wybranych wyników w formie graficznej lub w formie ustrukturyzowanej, możliwej do odczytu przez systemy zewnętrzne.

## Realizacja
1. (0 – 30 pkt) Realizacja paradygmatów programowania obiektowego:
    a) hermetyzacja danych, np. poprzez zastosowanie modyfikatorów dostępu,
    b) wykorzystanie mechanizmów dziedziczenia oraz abstrakcji, w tym użycie co najmniej jednej klasy abstrakcyjnej,
    c) wykorzystanie co najmniej jednego interfejsu, posiadającego co najmniej dwie implementacje,
    d) wykorzystanie polimorfizmu, np. poprzez wybór algorytmu, modelu, rozkładu czy sposobu przetwarzania na etapie przetwarzania projektu (wzorzec strategii), 
    e) organizacja projektu w ramach odpowiednich pakietów Java lub ich odpowiedników w wybranej technologii,
    f) wykorzystanie elementów zestawu praktyk SOLID lub ich dowolnej alternatywy (np. CUPID),
    g) implementacja powinna umożliwiać dodanie co najmniej jednego z następujących elementów (w zależności od wybranego tematu projektu): nowego algorytmu, modelu, strategii symulacji lub metody przetwarzania danych, bez konieczności modyfikowania głównego przebiegu działania aplikacji, tj. np. poprzez nową implementację istniejącego interfejsu bądź klasy abstrakcyjnej lub alternatywnie, zgodnie z przyjętą przez siebie architekturą.
2. (0 – 10 pkt) Poprawność funkcjonalna implementacji.
3. (0 – 10 pkt) Wykorzystanie mechanizmów trwałości danych w postaci zapisu lub odczytu danych z plików. Uwaga: alternatywnie można wykorzystać bazę danych lub dowolną inną warstwę
trwałości danych.
4. (0 – 10 pkt) Udostępnienie interfejsu graficznego umożliwiającego konfigurację wybranych, podstawowych, parametrów eksperymentu/modelu
lub 
Udostępnienie endpointu API REST umożliwiającego konfigurację wybranych, podstawowych, parametrów eksperymentu/modelu
lub
Wykorzystanie zewnętrznego endpointu API REST umożliwiającego dodatkowy import danych wejściowych (z zachowaniem pozostałych wymagań funkcjonalnych).
5. (0 – 10 pkt) Wizualizacja wybranych wyników w postaci graficznej
lub
Przedstawienie wybranych wyników w formie ustrukturyzowanej (np. JSON), możliwej do odczytu przez systemy zewnętrzne.
6. (0 – 10 pkt) Obsługa błędów aplikacji, w tym wprowadzenie co najmniej jednego własnego wyjątku oraz logowanie błędów aplikacji do pliku (lub innej, trwałej między kolejnymi uruchomieniami aplikacji, alternatywy).
7. (0 – 20 pkt) Demonstracja rozwiązania.
8. (0 – 20 pkt) (opcjonalnie – punkty dodatkowe) Wykorzystanie wielowątkowości i/lub elementów programowania asynchronicznego.




Ten projekt ma łączną pulę **80 punktów** (w tym aż 30 pkt za samą architekturę obiektową), dlatego najbezpieczniej zbudować go **od fundamentów domenowych i abstrakcji**, a interfejs graficzny/API oraz wykresy dołożyć dopiero na końcu do działającego silnika.

Poniższa struktura katalogów (pakietów w Javie lub odpowiadających im katalogów i przestrzeni nazw `namespace` w C++ / pakietów w Pythonie) od razu spełnia wymagania modularności i ułatwia późniejsze uzasadnienie zasad SOLID:

```text
epidemic-simulator/
├── model/        # Klasy danych, klasa abstrakcyjna EpidemicModel oraz modele (SIR, SEIR, SIRD)
├── solver/       # Interfejs SolverStrategy oraz implementacje (EulerSolver, RK4Solver)
├── io/           # Interfejs ResultExporter (CSV, JSON) + odczyt konfiguracji/wyników
├── logging/      # Interfejs ErrorLogger + FileErrorLogger (trwały zapis do pliku)
├── exception/    # Własna hierarchia wyjątków domenowych
├── service/      # SimulationEngine, ModelRegistry / fabryka, kalkulator statystyk
└── ui/ (lub api/)# GUI albo endpointy REST API + warstwa wizualizacji

```

1. **Wybierz technologię i utwórz szkielet pakietów:** Utwórz osobny folder i namespace/package dla każdej warstwy od razu na starcie.
Dobierz stos technologiczny tak, aby łatwo było w nim pokazać abstrakcję, interfejsy, eksport JSON/CSV oraz proste GUI lub REST API:

* **Java:** klasy abstrakcyjne (`abstract class`), `interface`, pakiety `simulator.*`, Maven/Gradle, do GUI np. JavaFX (z wbudowanym `LineChart`) albo REST API w Javalin / Spring Boot; JSON przez Jackson/Gson; logowanie np. własnym loggerem lub SLF4J + Logback.
* **C++:** katalogi `include/` i `src/` plus `namespace`, klasy abstrakcyjne z metodami czysto wirtualnymi (`virtual ... = 0`), CMake, JSON np. `nlohmann/json`, REST API np. `cpp-httplib` / Crow lub GUI w Qt; logi przez `std::ofstream` z `std::ios::app`.
* **Python:** pakiety z `__init__.py`, `abc.ABC` + `@abstractmethod` dla klas abstrakcyjnych i interfejsów (`Protocol` lub `ABC`), moduły `csv`, `json`, `logging`, a warstwa prezentacji przez Streamlit/Tkinter + Matplotlib albo FastAPI.

Utwórz też na początku katalogi wyjściowe (np. `data/` na wyniki oraz `logs/` na logi) i zainicjuj repozytorium Git — łatwiej udokumentujesz kolejne etapy prac.


2. **Zaimplementuj własne wyjątki i trwałe logowanie błędów:** Zrób to przed logiką symulacji, aby od razu podpiąć walidację w kolejnych klasach.
W pakiecie `exception/` utwórz krótką hierarchię wyjątków dziedziczącą po bazowym wyjątku języka (`Exception` / `RuntimeException`, `std::runtime_error`):

* `SimulationException` — wspólny bazowy wyjątek aplikacji,
* `InvalidParameterException` — ujemne lub nielogiczne parametry ($\beta$, $\gamma$, populacja, krok czasowy),
* `SimulationIOException` — problemy z zapisem lub odczytem plików CSV/JSON.

W pakiecie `logging/` utwórz interfejs `ErrorLogger` (metody `info`, `warn`, `error`) i implementację `FileErrorLogger`, która:

1. Otwiera plik (np. `logs/app.log`) w trybie **dopisywania (`append`)**, dzięki czemu wpisy przetrwają kolejne uruchomienia programu.
2. Do każdego wpisu dopisuje datę i godzinę (ISO 8601), poziom zdarzenia, kontekst (nazwę klasy/operacji) oraz treść błędu.
3. Tworzy katalog `logs/`, jeśli jeszcze nie istnieje.

Nie wyciszaj wyjątków pustymi blokami `catch` — każdy złapany błąd powinien trafić do loggera, a następnie zostać sensownie obsłużony w warstwie UI lub API.


3. **Zaprojektuj modele danych i klasę abstrakcyjną EpidemicModel:** Tu realizujesz hermetyzację, dziedziczenie, abstrakcję i poprawność matematyczną.
Zacznij od trzech obiektów danych w pakiecie `model/` z **prywatnymi polami** (hermetyzacja), getterami i walidacją w konstruktorach lub setterach:

* `SimulationConfig` — populacja całkowita $N$, stan początkowy (np. wektor lub mapa kompartmentów $S_0, I_0, R_0, \dots$), czas symulacji $T$ (w dniach), krok czasowy $\Delta t$ oraz słownik parametrów modelu (`beta`, `gamma`, opcjonalnie `sigma` lub `mu`).
* `SimulationPoint` — pojedynczy krok czasowy: czas $t$ i wartości kompartmentów.
* `SimulationResult` — metadane uruchomienia (nazwa modelu, użyty solver, parametry, wyliczone $R_0$, dzień i wartość szczytu zakażeń) oraz niemodyfikowalna z zewnątrz lista punktów `SimulationPoint`.

Następnie utwórz **klasę abstrakcyjną** `EpidemicModel`:

* Przechowuje wspólne chronione/prywatne dane (nazwę modelu, listę nazw kompartmentów, wspólną metodę walidacji, np. sprawdzającą czy $N$ jest dodatnie oraz czy parametry $\beta, \gamma$ są nieujemne i czy suma stanów początkowych odpowiada $N$).
* Deklaruje metody abstrakcyjne, np.: `getCompartmentNames()`, `validateParameters(config)` oraz `computeDerivatives(state, config)` zwracającą wektor pochodnych dla aktualnego stanu.

Na jej bazie napisz co najmniej **dwie konkretne klasy pochodne**:

* **`SIRModel`** — kompartmenty $S, I, R$ (podatni, zakażeni, ozdrowieńcy/usunięci):

$$\frac{dS}{dt} = -\beta \frac{S I}{N}, \quad \frac{dI}{dt} = \beta \frac{S I}{N} - \gamma I, \quad \frac{dR}{dt} = \gamma I$$


* **`SEIRModel`** — dodaje fazę utajoną/inkubacji $E$ z parametrem szybkości progresji $\sigma$:

$$\frac{dS}{dt} = -\beta \frac{S I}{N}, \quad \frac{dE}{dt} = \beta \frac{S I}{N} - \sigma E, \quad \frac{dI}{dt} = \sigma E - \gamma I, \quad \frac{dR}{dt} = \gamma I$$



Upewnij się, że dla `SIR` i `SEIR` suma pochodnych wynosi dokładnie $0$ — gwarantuje to zachowanie liczebności populacji $N$ w modelu ciągłym.


4. **Dodaj interfejs SolverStrategy z dwiema implementacjami:** Realizacja interfejsu, polimorfizmu i wzorca strategii (Strategy).
Oddziel *co opisuje epidemię* (model) od *jak rozwiązujemy równania różniczkowe* (metoda numeryczna). W pakiecie `solver/` zdefiniuj interfejs `SolverStrategy` z metodą:

```text
step(model, currentState, dt, config) -> nextState

```

Dostarcz **dwie implementacje**:

1. **`EulerSolver`** — prosta metoda Eulera: oblicza $y_{n+1} = y_n + \Delta t \cdot f(y_n)$ na podstawie `model.computeDerivatives(...)`. Łatwa do implementacji, ale wymaga małego kroku (zazwyczaj $\Delta t$ w okolicach `0.01`–`0.1` dnia), by nie rozbiegała się numerycznie.
2. **`RK4Solver`** — klasyczna metoda Runge-Kutty 4. rzędu dla układów autonomicznych:

$$k_1 = f(y_n), \quad k_2 = f\!\left(y_n + \frac{\Delta t}{2} k_1\right), \quad k_3 = f\!\left(y_n + \frac{\Delta t}{2} k_2\right), \quad k_4 = f(y_n + \Delta t \cdot k_3)$$


$$y_{n+1} = y_n + \frac{\Delta t}{6}(k_1 + 2k_2 + 2k_3 + k_4)$$



Zastosowanie dwóch solverów pozwala w czasie działania programu (np. z poziomu dropdownu w GUI lub pola w żądaniu REST) **polimorficznie** podmienić strategię całkowania bez żadnych instrukcji warunkowych wewnątrz pętli symulacji.


5. **Zbuduj silnik SimulationEngine zgodnie z SOLID:**
W pakiecie `service/` umieść klasę `SimulationEngine`. Jej jedyną odpowiedzialnością (zasada **SRP**) jest orkiestracja pojedynczej symulacji:

1. Przyjmuje zależności przez konstruktor — abstrakcje `ErrorLogger`, opcjonalnie rejestr modeli/solverów (zasada **DIP** — brak bezpośrednich zależności do konkretnych klas typu `CsvResultExporter`).
2. Przed startem wywołuje `model.validateParameters(config)` oraz sprawdza podstawowe ograniczenia ($\Delta t$ dodatnie, czas $T$ dodatni, brak wartości ujemnych).
3. W pętli od $t = 0$ do $T$ co krok $\Delta t$ wywołuje `solver.step(...)`, pilnując niezmienników: wartości kompartmentów nieujemne, brak `NaN`/`Infinity` oraz suma bliska $N$ (odchylenie numeryczne mniejsze od tolerancji, np. `1e-3`).
4. Po zakończeniu pętli wylicza statystyki podsumowujące i zwraca `SimulationResult`: szczyt zakażeń (`peakInfected`), dzień szczytu (`peakDay`), końcową liczbę ozdrowieńców oraz bazowy współczynnik reprodukcji ($R_0 = \beta / \gamma$ dla standardowych SIR/SEIR).


6. **Udowodnij rozszerzalność bez modyfikacji głównego przebiegu:** Kluczowy punkt na maksimum punktów z części 1g (oraz zasady OCP).
Przygotuj prostą klasę rejestru/fabryki (`ModelRegistry` / `SolverRegistry`), która przechowuje mapę nazwa $\to$ obiekt/konstruktor i pozwala rejestrować nowe modele. Aby realnie zweryfikować spełnienie warunku **1g**, dołóż trzeci model — np. **`SIRDModel`** (dodaje kompartment zgonów $D$ ze wskaźnikiem śmiertelności $\mu$):

$$\frac{dS}{dt} = -\beta \frac{S I}{N}, \quad \frac{dI}{dt} = \beta \frac{S I}{N} - \gamma I - \mu I, \quad \frac{dR}{dt} = \gamma I, \quad \frac{dD}{dt} = \mu I$$

*(Uwaga: w modelu SIRD efektywne tempo opuszczania stanu $I$ to $\gamma + \mu$, więc $R_0 = \frac{\beta}{\gamma + \mu}$.)*

Jeśli projekt jest dobrze podzielony, dodanie `SIRDModel` polega wyłącznie na utworzeniu nowej klasy dziedziczącej po `EpidemicModel` i zarejestrowaniu jej w rejestrze (albo przekazaniu instancji do silnika) — kod `SimulationEngine`, solverów i eksporterów pozostaje **nietknięty**.


7. **Wdróż warstwę trwałości danych (CSV i JSON):** Drugi interfejs z dwiema implementacjami + obsługa odczytu.
W pakiecie `io/` zdefiniuj interfejs `ResultExporter` z metodą `export(result, filePath)` oraz **dwie implementacje**:

* **`CsvResultExporter`** — zapisuje nagłówek z nazwami kolumn (`day,S,I,R,...`) i kolejne kroki czasowe (łatwy import do Excela lub skryptów analitycznych).
* **`JsonResultExporter`** — zapisuje ustrukturyzowany obiekt możliwy do odczytu przez systemy zewnętrzne, np.:

```json
{
  "model": "SIR",
  "solver": "RK4",
  "parameters": { "N": 10000, "beta": 0.35, "gamma": 0.1, "dt": 0.1, "days": 100 },
  "summary": { "r0": 3.5, "peakInfected": 3560.2, "peakDay": 26.8 },
  "series": [
    { "day": 0.0, "S": 9990.0, "I": 10.0, "R": 0.0 }
  ]
}

```

Aby pewnie zaliczyć również **odczyt** z warstwy trwałości, dodaj prostą klasę `ConfigLoader` wczytującą parametry symulacji z pliku JSON (np. gotowe presety scenariuszy) albo `ResultReader` odczytujący wcześniej zapisane wyniki symulacji. Wszelkie błędy I/O przechwytuj, loguj przez `ErrorLogger` i rzucaj jako `SimulationIOException`.


8. **Dodaj interfejs wejściowy (GUI lub REST API) i wizualizację:**
Wystarczy wybrać **jedną** z dwóch poniższych ścieżek (obie spełniają wymaganie 4, a z JSON-em z poprzedniego kroku spełniają też wymaganie 5):

* **Ścieżka A — Desktopowe GUI (najprostsza prezentacja na żywo):**
Formularz z wyborem modelu (`SIR` / `SEIR` / `SIRD`), solvera (`Euler` / `RK4`), polami liczbowymi ($N, I_0, \beta, \gamma$, dni, $\Delta t$), przyciskiem **Uruchom** oraz przyciskami **Zapisz CSV/JSON** i **Wczytaj konfigurację**. Obok umieść wykres liniowy (krzywe $S(t), I(t), R(t)$ w różnych kolorach) i komunikaty walidacji dla błędnych danych.
* **Ścieżka B — Lekkie REST API (dobre pod integrację systemową):**
* `GET /api/models` — lista dostępnych modeli i ich parametrów,
* `POST /api/simulations` — przyjmuje konfigurację w JSON, uruchamia `SimulationEngine`, zapisuje wynik na dysk i zwraca ustrukturyzowany JSON z podsumowaniem i serią czasową (przy błędzie parametrów zwraca HTTP `400 Bad Request` z komunikatem z `InvalidParameterException`),
* `GET /api/simulations/{id}` — odczytuje zapisany wcześniej wynik z dysku (przy braku pliku zwraca `404`).
* Wizualizację możesz wówczas zostawić jako ustrukturyzowaną odpowiedź JSON (wystarczy do wymagań) albo opcjonalnie dorzucić prosty plik HTML z wykresem JS.



Niezależnie od wyboru pamiętaj, że warstwa UI/API **nie zawiera żadnej logiki równań** — wyłącznie zbiera dane, wywołuje `SimulationEngine` oraz `ResultExporter` i prezentuje wynik lub obsługuje wyjątek.


9. **Przetestuj poprawność funkcjonalną i ścieżki błędów:** Sprawdź te scenariusze przed oddaniem projektu i przygotowaniem dokumentacji.
Uruchom krótkie testy jednostkowe lub ręczne scenariusze kontrolne:

1. **Przypadki brzegowe modelu:** $I_0 = 0$ (liczba zakażonych pozostaje równa $0$ przez cały czas), $\beta = 0$ (brak nowych zakażeń, $I(t)$ monotonicznie maleje), $\gamma = 0$ w modelu SIR (brak ozdrowieńców, $R(t) = 0$).
2. **Niezmiennik populacji:** w każdym kroku symulacji sprawdź, czy suma wszystkich kompartmentów zgadza się z $N$ z dokładnością np. do `1e-3`.
3. **Porównanie strategii:** uruchom ten sam scenariusz dla `EulerSolver` i `RK4Solver` przy małym kroku (wyniki powinny być bardzo zbliżone) oraz przy większym kroku (pokażesz w dokumentacji przewagę RK4).
4. **Obsługa błędów i logi:** podaj ujemne $\beta$, $I_0$ większe od $N$, $\Delta t = 0$ oraz spróbuj zapisać plik do nieistniejącego/zablokowanego katalogu. Zweryfikuj, czy aplikacja nie wywala się niekontrolowanie, pokazuje czytelny komunikat i dopisuje nowe wpisy błędów do `logs/app.log` również po restarcie programu.
5. **Dokumentacja na obronę:** przygotuj krótki `README.md` (jak uruchomić, przykładowe wywołanie, krótki opis wzorca Strategii, SOLID oraz instrukcja w 2 punktach: *jak dodać nowy model bez zmiany silnika*).


### Szybka lista kontrolna względem punktacji (80 pkt)

| Kryterium | Punkty | Gdzie jest zrealizowane w projekcie |
| --- | --- | --- |
| **1a.** Hermetyzacja | (część z 30) | Prywatne pola i walidacja w `SimulationConfig`, `SimulationPoint`, `SimulationResult`, `EpidemicModel` |
| **1b.** Dziedziczenie i abstrakcja | (część z 30) | Klasa abstrakcyjna `EpidemicModel` $\to$ `SIRModel`, `SEIRModel`, `SIRDModel` |
| **1c.** Interfejs (min. 2 impl.) | (część z 30) | `SolverStrategy` (`EulerSolver`, `RK4Solver`) oraz `ResultExporter` (`CsvResultExporter`, `JsonResultExporter`) |
| **1d.** Polimorfizm | (część z 30) | Wybór modelu, solvera i eksportera w runtime przez typy bazowe/interfejsy |
| **1e.** Organizacja pakietów | (część z 30) | Podział na `model`, `solver`, `io`, `logging`, `exception`, `service`, `ui`/`api` |
| **1f.** Praktyki SOLID | (część z 30) | SRP (rozdzielone warstwy), OCP (nowe modele/solvery), LSP (zamienność modeli), ISP (małe interfejsy), DIP (DI w `SimulationEngine`) |
| **1g.** Rozszerzalność bez zmian rdzenia | (część z 30) | Dodanie np. `SIRDModel` lub nowego solvera przez `ModelRegistry` bez edycji `SimulationEngine` |
| **2.** Poprawność funkcjonalna | 0–10 | Równania różniczkowe, $S+I+R(+E/D)=N$, $R_0$, testy brzegowe |
| **3.** Trwałość danych | 0–10 | Zapis wyników CSV/JSON oraz odczyt konfiguracji/wyników z pliku |
| **4.** GUI lub REST API | 0–10 | Formularz GUI albo endpointy `POST/GET /api/simulations` |
| **5.** Wizualizacja lub JSON | 0–10 | Wykres linii $S/I/R$ i/lub ustrukturyzowany plik/odpowiedź JSON |
| **6.** Wyjątek i logowanie do pliku | 0–10 | `SimulationException`, `InvalidParameterException`, `SimulationIOException` + `FileErrorLogger` (`append` do `logs/app.log`) |
