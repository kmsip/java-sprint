package sprint;

import java.util.Map;
import java.util.TreeMap; // numbrite järjekorda hoiab TreeMap paigas

public class WeatherStation {

    private final Map<Integer, String> connectIDToWeather;
    private final Map<String, Float> defaultWeatherStates;

    public WeatherStation() {
        connectIDToWeather = new TreeMap<>();
        connectIDToWeather.put(1, "airTemp");
        connectIDToWeather.put(2, "airPressure");
        connectIDToWeather.put(7, "precipitation");
        connectIDToWeather.put(11, "windSpeed");
        connectIDToWeather.put(12, "windDirection");
        connectIDToWeather.put(13, "humidity");
        connectIDToWeather.put(14, "dewPoint");
        connectIDToWeather.put(15, "soilMoisture");
        connectIDToWeather.put(22, "cloudCover");

        defaultWeatherStates = new TreeMap<>();
        defaultWeatherStates.put("airTemp", null);
        defaultWeatherStates.put("airPressure", null);
        defaultWeatherStates.put("precipitation", null);
        defaultWeatherStates.put("windSpeed", null);
        defaultWeatherStates.put("windDirection", null);
        defaultWeatherStates.put("humidity", null);
        defaultWeatherStates.put("dewPoint", null);
        defaultWeatherStates.put("soilMoisture", null);
        defaultWeatherStates.put("cloudCover", null);

    }

    // message võtab vastu CSV stringi (ID,muutuja)

    public void updateState(String message) {

        String[] splitLines = message.split("\n");

        for (String lines : splitLines) {
            String[] splitMessage = lines.split(",");

            int id = Integer.parseInt(splitMessage[0].trim());
            String valueString = splitMessage[1].trim();
            Float value = null;

            if (!valueString.equalsIgnoreCase("NULL")) { // kontrollib, et CSV-s poleks "NULL"
                value = Float.parseFloat(valueString);
            }

            if (connectIDToWeather.containsKey(id)) {
                String weatherName = connectIDToWeather.get(id);
                defaultWeatherStates.put(weatherName, value);
            }

        }

        // peab ignoreerima infot, mis minu weatherStatedele ei vasta
        // kui sisestatav value on null või 0, siis olemasolevad valued ei muutu
        // kuidas CSV info convertida loetavaks?

    }

    public String getState() {
        System.out.println("DEBUG: inside getState");
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<Integer, String> entry : connectIDToWeather.entrySet()) {

            String weatherName = entry.getValue();
            Float value = defaultWeatherStates.get(weatherName);

            sb.append(weatherName)
                    .append(":");
            if (value == null) {
                sb.append("NULL");
            } else {
                sb.append(value);
            }
            sb.append("\n");

        }
        return sb.toString();

    }

    public void clearState() {

        for (String key : defaultWeatherStates.keySet()) { // saab Mapi key kätte
            defaultWeatherStates.put(key, null); // put MUUDAB selle tagasi nulliks
        }

    }

}
