# Java Core & Concurrency Practice

Практические задачи по многопоточности, потокобезопасным коллекциям и проектированию неизменяемых (Immutable) классов в Java.

### Структура репозитория:
* **`concurrency/CallableFutureDemo.java`** — асинхронное выполнение задач через `ExecutorService`, работа с `Callable`, `Future` и проверка статуса выполнения (`isDone()`).
* **`concurrency/ExecutorShutdownDemo.java`** — управление жизненным циклом пула потоков и корректное ожидание завершения задач (`shutdown` + `awaitTermination`).
* **`concurrency/ThreadLocalExample.java`** — изоляция пользовательского контекста в рамках потока при работе с пулом потоков и очистка ресурсов в `finally`.
* **`collections/ThreadSafeStudentRegistry.java`** — потокобезопасные CRUD-операции над списком с использованием `Collections.synchronizedList` и явной синхронизации.
* **`collections/ConcurrentMapDemo.java`** — конкурентная запись данных из нескольких потоков в `ConcurrentHashMap`.
* **`immutability/ImmutableStudent.java`** — реализация неизменяемого объекта (`Immutable`) с вложенным неизменяемым типом `Address` и валидацией параметров.

**Стек:** Java 17+, Java Concurrency API, Collections Framework.
