# Circle-k — instrukcje uruchamiania testów

Ten projekt zawiera proof-of-concept framework do testów API (przykład: https://jsonplaceholder.typicode.com/). Poniżej znajdziesz sprawdzone instrukcje uruchamiania testów lokalnie przy użyciu Gradle Wrappera oraz sekcję rozwiązywania problemów, która pomoże przy komunikacie "No tests found".

UWAGA: Preferowane jest użycie dostarczonego wrappera `./gradlew` (Linux/macOS) lub `gradlew.bat` (Windows) — nie ma potrzeby instalowania globalnego Gradle, o ile korzystasz z wrappera.

Spis treści
- Wymagania
- Szybkie uruchomienie testów
- Uruchamianie pojedynczej klasy/metody testowej (poprawne FQCN)
- Logi i poziomy szczegółowości
- Profile środowiskowe (Spring)
- Uruchamianie w IntelliJ
- Rozwiązywanie problemów (w tym "No tests found")

Wymagania
- Java 21 (projekt konfiguruje Java toolchain -> 21)
- Gradle Wrapper (zawarty w repozytorium: `gradlew` / `gradlew.bat`)

Szybkie uruchomienie testów

Uruchom wszystkie testy korzystając z wrappera:

```bash
./gradlew test
```

Na Windows (PowerShell / CMD):

```powershell
gradlew.bat test
```

Uruchamianie pojedynczej klasy testowej (FQCN)

Podaj pełną kwalifikowaną nazwę klasy (package + nazwa klasy). WAŻNE: używamy kropek (.), nie separatorów katalogów (/).

Przykład (klasa istnieje w projekcie w `src/test/java/com/circlek/tests/api/posts/CreatePostTests.java`):

```bash
./gradlew test --tests "com.circlek.tests.api.posts.CreatePostTests"
```

Uruchamianie pojedynczej metody testowej

Podaj nazwę w formacie `package.ClassName.methodName` lub użyj wzorca:

```bash
./gradlew test --tests "com.circlek.tests.api.posts.CreatePostTests.createPostSuccessfully"
# lub wzorzec dla wszystkich metod w klasie
./gradlew test --tests "com.circlek.tests.api.posts.CreatePostTests.*"
```

Jeżeli chcesz uruchomić wszystkie testy w pakiecie `posts`:

```bash
./gradlew test --tests "com.circlek.tests.api.posts.*"
```

Logi i poziomy szczegółowości

- Więcej informacji (stack trace, logi testów):

```bash
./gradlew test --info
```

- Jeszcze więcej (debug):

```bash
./gradlew test --debug
```

Profile Spring i konfiguracja środowiskowa

Projekt korzysta z plików `application-{profile}.yml` w `src/test/resources` i domyślnie używa profilu `test` (zobacz `application-test.yml`). Gradle można uruchomić z innym profilem przez przekazanie właściwości systemowej.

Przykłady:

```bash
# użycie niestandardowej właściwości, jeśli build.gradle czyta 'springProfile'
./gradlew test -DspringProfile=dev

# lub ustawienie bezpośrednio właściwości Spring
./gradlew test -Dspring.profiles.active=dev
```

Uruchamianie w IntelliJ

1. Otwórz projekt w IntelliJ.
2. Po prawej stronie otwórz panel Gradle (ikona słonia) — jeśli go nie ma: View → Tool Windows → Gradle.
3. W drzewie zadań przejdź do: Tasks → verification → test i kliknij uruchomienie.

Możesz także uruchamiać pojedyncze testy/metody bezpośrednio z edytora — kliknij ikonę ▶️ obok metody lub klasy i wybierz Run.

Rozwiązywanie problemów — "No tests found for given includes"

Jeżeli widzisz komunikat w stylu:

> No tests found for given includes: [com.circlek.tests.api.CreatePostTests](--tests filter)

to najczęściej oznacza, że podałeś niepoprawny FQCN (brakuje segmentu pakietu) lub testy nie skompilowały się. Sprawdź kolejno:

1) Czy podałeś poprawny FQCN? (użyj kropek):

```bash
# Poprawnie dla tego projektu:
./gradlew test --tests "com.circlek.tests.api.posts.CreatePostTests"
```

2) Skontroluj czy testy się kompilują (zwróć uwagę na błędy kompilacji):

```bash
./gradlew testClasses --info
```

3) Sprawdź czy plik klasy testowej został wygenerowany:

```bash
ls -la build/classes/java/test/com/circlek/tests/api/posts
# powinieneś zobaczyć CreatePostTests.class
```

4) Upewnij się, że `build.gradle` ma włączony JUnit Platform:

```groovy
test {
  useJUnitPlatform()
}
```

5) Jeśli używasz profili/konfiguracji Spring, upewnij się, że właściwości nie filtrują uruchamiania testów (np. specyficzne konfiguracje w CI/IDE).

6) Uruchom z dodatkową diagnostyką, aby zobaczyć co Gradle wykrywa:

```bash
./gradlew test --info
```

Dodatkowe wskazówki
- Aby wymusić pełne ponowne uruchomienie taska test (bez cache):

```bash
./gradlew test --rerun-tasks
```

- Aby szybko sprawdzić tylko testy w pakiecie posts:

```bash
./gradlew test --tests "com.circlek.tests.api.posts.*"
```

Struktura projektu (skrót)
- Kod źródłowy: `src/main/java`
- Testy: `src/test/java` (przykładowo `com.circlek.tests.api.posts.*`)
- Pliki konfiguracyjne Spring: `src/main/resources` oraz `src/test/resources` (np. `application-test.yml`)

Kontakt / następne kroki
- Jeśli chcesz, mogę uruchomić testy lokalnie w repo i przesłać wynik (`./gradlew test --tests "com.circlek.tests.api.posts.*" --info`) — daj znać, a uruchomię i wkleję logi.
- Mogę też dodać krótki fragment w README dotyczący uruchamiania konkretnego testu w IntelliJ lub pokazać jak debugować pojedynczy test.
