public class PhoneDisplay implements WeatherObserver {
    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.printf("Phone Display: Temperature=%.1f°C, Humidity=%.1f%%, Pressure=%.1f\n",
                          temperature, humidity, pressure);
    }
}
