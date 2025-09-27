public class Observer {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();
        WeatherObserver phoneDisplay = new PhoneDisplay();
        weatherData.addObserver(phoneDisplay);
        weatherData.setMeasurements(25.5f, 65.0f, 1013.2f);
    }
}
