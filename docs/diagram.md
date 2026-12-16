# Диаграммы классов (вариант 2)

## Singleton

```mermaid
classDiagram
    class Config {
        <<Одиночка>>
        -Config instance$
        -String divisionName
        -Config()
        +getInstance()$ Config
        +getDivisionName() String
    }
    class Main {
        <<Клиент>>
        +main(args)$
    }
    Main ..> Config : getInstance()
    Config --> Config : instance
```

## Observer

```mermaid
classDiagram
    class StationRegistry {
        <<Издатель>>
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(listener)
        +add(station)
        +getStations() List~Station~
    }
    class StationListener {
        <<interface>>
        +stationAdded(station)
    }
    class MainLambda {
        <<Подписчик>>
        +stationAdded(station)
    }
    class Station {
        <<Данные события>>
    }
    StationRegistry o--> "0..*" StationListener : оповещает
    StationListener <|.. MainLambda
    StationRegistry o--> "0..*" Station
    StationListener ..> Station
```

`MainLambda` — лямбда-выражение в классе `Main` (отдельного именованного класса нет).
