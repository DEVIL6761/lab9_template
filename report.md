# Лабораторная работа № 5. Шаблоны проектирования на готовом коде

Вариант 2. Диаграммы: [docs/diagram.md](docs/diagram.md).

## Найденные шаблоны

### 1. Singleton

**Классы:** `Config`.

```java
private Config() { }
public static Config getInstance() {
    if (instance == null) { instance = new Config(); }
    return instance;
}
```

**Признак:** закрытый конструктор, статическое поле `instance`, метод `getInstance()`.

**Зачем:** общие настройки программы существуют в одном экземпляре. Эта реализация не потокобезопасна, для однопоточной программы этого достаточно.

### 2. Factory

**Классы:** `StationFactory`, `Station`, `StationType`.

```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER:
            return new Station(name, type, 4);
```

**Признак:** метод `create(...)` по параметру выбирает, какой объект построить.

**Зачем:** скрывает от вызывающего кода число путей, характерное для каждого типа станции. Это упрощённая (статическая) фабрика.

### 3. Observer

**Классы:** `StationRegistry` (издатель), `StationListener` (интерфейс подписчика), лямбда в `Main` (подписчик).

```java
stations.add(station);
for (StationListener listener : listeners) {
    listener.stationAdded(station);
}
```

**Признак:** список подписчиков, метод `subscribe()`, цикл оповещения.

**Зачем:** реестр сообщает о новой станции, не зная, кто и как обработает это событие.

### 4. Strategy

**Классы:** `TariffStrategy`, `StandardTariff`, `DiscountTariff`, `TariffCalculator`.

```java
public interface TariffStrategy {
    double cost(int wagons);
}
```

**Признак:** интерфейс с одним методом и несколько реализаций.

**Зачем:** позволяет менять способ расчёта стоимости, не меняя `TariffCalculator`.

## Улучшение кода

Цепочка `if` в `StationDescriber` заменена на `Map<StationType, String>`. Добавлен тип `TECHNICAL`: значение в `StationType`, ветка в `StationFactory` (6 путей), описание в `StationDescriber` и тест `technical()`. Код существующих типов не менялся по поведению, старые тесты не изменялись.

## Вывод

После замены цепочки `if` на `Map` выбор описания отделён от данных об описаниях. Для нового типа в `StationDescriber` достаточно добавить одну пару «тип — текст», логика метода `describe` не меняется. Код стал короче и нагляднее. Существующие тесты остались без изменений и подтверждают, что поведение программы сохранилось. При этом `switch` в `StationFactory` остался, поэтому новый тип нужно зарегистрировать и там.
