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

