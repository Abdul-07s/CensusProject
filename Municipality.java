import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Municipality {
    private String name;
    private List<City> cities;

    public Municipality(String name) {
        this.name = name;
        this.cities = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addCity(City city) {
        if (!cities.contains(city)) {
            cities.add(city);
        } else {
            System.out.println("City '" + city.getName() + "' already exists in this municipality.");
        }
    }

    public int calculatePopulation() {
        int total = 0;
        for (City c : cities) {
            total += c.getPopulation();
        }
        return total;
    }

    public City getCityByName(String cityName) {
        for (City c : cities) {
            if (c.getName().equalsIgnoreCase(cityName)) {
                return c;
            }
        }
        return null;
    }

    public boolean deleteCityByName(String cityName) {
        City toRemove = null;
        for (City c : cities) {
            if (c.getName().equalsIgnoreCase(cityName)) {
                toRemove = c;
                break;
            }
        }
        if (toRemove != null) {
            cities.remove(toRemove);
            return true;
        }
        return false;
    }

    public List<City> getCities() {
        return cities;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("  Municipality: ").append(name)
          .append(" (Population: ").append(calculatePopulation()).append(")\n");

        for (City c : cities) {
            sb.append("    ").append(c.toString()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Municipality)) return false;
        Municipality that = (Municipality) o;
        return name.equalsIgnoreCase(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}
