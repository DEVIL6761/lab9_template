package by.bch.stations;

import java.util.Map;

/** Выдаёт короткое описание станции. */
public class StationDescriber {

    /** Описания, выбираемые по типу станции. */
    private final Map<StationType, String> descriptions = Map.of(
            StationType.PASSENGER, "пассажирская станция, посадка и высадка",
            StationType.FREIGHT, "грузовая станция, погрузка и выгрузка",
            StationType.SORTING, "сортировочная станция, формирование составов",
            StationType.TECHNICAL, "техническая станция, ремонт и осмотр составов"
    );

    public String describe(Station station) {
        String description = descriptions.get(station.getType());
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return station.getName() + ": " + description;
    }
}
