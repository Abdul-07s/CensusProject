import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Country {
    private String name;
    private List<Province> provinces;

    public Country(String name) {
        this.name = name;
        this.provinces = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addProvince(Province province) {
        if (!provinces.contains(province)) {
            provinces.add(province);
        } else {
            System.out.println("Province '" + province.getName() + "' already exists in the country.");
        }
    }

    public int calculateTotalPopulation() {
        int total = 0;
        for (Province p : provinces) {
            total += p.calculatePopulation();
        }
        return total;
    }

    public Province getProvinceByName(String provinceName) {
        for (Province p : provinces) {
            if (p.getName().equalsIgnoreCase(provinceName)) {
                return p;
            }
        }
        return null;
    }

    public boolean deleteProvinceByName(String provinceName) {
        Province toRemove = null;
        for (Province p : provinces) {
            if (p.getName().equalsIgnoreCase(provinceName)) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            provinces.remove(toRemove);
            return true;
        }
        return false;
    }

    public List<Province> getProvinces() {
        return provinces;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Country: ").append(name)
          .append(" (Total Population: ").append(calculateTotalPopulation()).append(")\n");

        for (Province p : provinces) {
            sb.append(p.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Country)) return false;
        Country country = (Country) o;
        return name.equalsIgnoreCase(country.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}
