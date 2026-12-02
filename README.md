# Async sleep

A `CompletableFuture` aszinkron futtatásának kipróbálása.

- a future 2 másodperc után adja vissza az `End of future` szöveget
- a főprogram közben tovább fut, 3 másodpercig
- JUnit tesztek a sikeres és a sikertelen handlerre

## Futtatás

```bash
./mvnw compile exec:java
./mvnw test
```
