# TM AutoPilot – wersja testowa

To jest **projekt źródłowy Android**, nie gotowy plik APK.

## Co robi
- Co 3 sekundy sprawdza aktywne okno.
- Szuka widocznego, aktywnego elementu dostępności zawierającego tekst `Wyślij Wszystkie`.
- Jeśli znajdzie klikalny element nadrzędny, naciska go.
- Po kliknięciu robi 30 sekund przerwy, żeby uniknąć wielokrotnego klikania.

## Ważne ograniczenie
Niektóre gry rysują cały interfejs jako grafikę (Canvas/WebGL) i nie udostępniają tekstów/przycisków usłudze dostępności Androida. Wtedy ta wersja nie wykryje przycisku. Nie wykonuje w ciemno kliknięć w stałe współrzędne, bo mogłoby to nacisnąć niewłaściwy element.

## Budowanie APK
1. Otwórz projekt w Android Studio (wersja z obsługą Android Gradle Plugin 8.7.3).
2. Poczekaj na synchronizację Gradle.
3. Wybierz Build → Build Bundle(s) / APK(s) → Build APK(s).
4. Zainstaluj APK na telefonie.
5. Otwórz TM AutoPilot i włącz usługę w Ustawienia → Dostępność → Pobrane aplikacje/usługi → TM AutoPilot.
6. Zostaw Truck Manager 2026 otwarty na ekranie.

## Pierwszy test
Najpierw sprawdź przy jednej ciężarówce. Jeżeli po pojawieniu się przycisku `Wyślij Wszystkie` automat go nie naciśnie, gra prawdopodobnie nie udostępnia tekstu w drzewie dostępności. Wtedy trzeba przygotować wariant z OCR i przechwytywaniem ekranu (wymaga dodatkowej zgody Androida).
