package sprint;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap; // numbrite järjekorda hoiab TreeMap paigas
import java.util.function.Function;
import java.util.stream.Collectors;

public class WeatherStation {

    public enum WeatherState { // seostab ID ja ilmanähtuse muutumatult

        AIR_TEMP(1, "airTemp"),
        AIR_PRESSURE(2, "airPressure"),
        PRECIPITATION(7, "precipitation"),
        WIND_SPEED(11, "windSpeed"),
        WIND_DIRECTION(12, "windDirection"),
        HUMIDITY(13, "humidity"),
        DEW_POINT(14, "dewPoint"),
        SOIL_MOISTURE(15, "soilMoisture"),
        CLOUD_COVER(22, "cloudCover");

        private final int id;
        private final String weatherKey;

        WeatherState(int id, String weatherKey) {
            this.id = id;
            this.weatherKey = weatherKey;
        }

        public int getId() {
            return id;
        }

        public String getweatherKey() {
            return weatherKey;
        }

        // leiab õige state'i ID järgi
        private static final Map<Integer, WeatherState> BY_ID = Arrays.stream(values())
                .collect(Collectors.toMap(
                        WeatherState::getId,
                        Function.identity()));

        public static WeatherState fromId(int id) {
            return BY_ID.get(id);
        }
    }

    // algne state = kõik NULL, seda hakkab updateState muutma, state peab jääma
    // muudetuks
    public Map<WeatherState, Double> getState() {

        Map<WeatherState, Double> defaultWeatherStates = new TreeMap<>(Comparator.comparingInt(WeatherState::getId));
        for (WeatherState state : WeatherState.values()) {
            defaultWeatherStates.put(state, null);
        }

        // kuidas panna see tagastama juba uuendatud infot? praegu tagastab nullid
        return defaultWeatherStates;

    }

    // string=key (ilm), integer=value(data point ID)
    // message võtab vastu CSV stringi (ID,muutuja)
    public Map<String, Double> updateState(String message) {

        // peab ignoreerima infot, mis minu weatherStatedele ei vasta
        // kui sisestatav value on null või 0, siis olemasolevad valued ei muutu

        // vastuvõetud csv salvestub faili? et ära ei kaoks?
        PrintWriter writer = new PrintWriter(new FileWriter("weatherdata.csv", true)); // true is for append mode
        for (Map.Entry<String, Double> entry : defaultWeatherStates.entrySet()) {
            writer.println(entry.getKey() + "," + entry.getValue());
        }
        writer.close();

    } // tagastama peab uuendatud andmed message põhjal

    public Map<String, Double> clearState() {

    }// muudab tagasi algsesse state'i

}
