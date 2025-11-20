import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Province {
    private String name;
    private List<Municipality> municipalities;

    public Province(String name) {
        this.name = name;
        this.municipalities = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addMunicipality(Municipality municipality) {
        if (!municipalities.contains(municipality)) {
            municipalities.add(municipality);
        } else {
            System.out.println("Municipality '" + municipality.getName() + "' already exists in this province.");
        }
    }

    public int calculatePopulation() {
        int total = 0;
        for (Municipality m : municipalities) {
            total += m.calculatePopulation();
        }
        return total;
    }

    public Municipality getMunicipalityByName(String municipalityName) {
        for (Municipality m : municipalities) {
            if (m.getName().equalsIgnoreCase(municipalityName)) {
                return m;
            }
        }
        return null;
    }

    public boolean deleteMunicipalityByName(String municipalityName) {
        Municipality toRemove = null;
        for (Municipality m : municipalities) {
            if (m.getName().equalsIgnoreCase(municipalityName)) {
                toRemove = m;
                break;
            }
        }
        if (toRemove != null) {
            municipalities.remove(toRemove);
            return true;
        }
        return false;
    }

    public List<Municipality> getMunicipalities() {
        return municipalities;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Province: ").append(name)
          .append(" (Population: ").append(calculatePopulation()).append(")\n");

        for (Municipality m : municipalities) {
            sb.append(m.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Province)) return false;
        Province province = (Province) o;
        return name.equalsIgnoreCase(province.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}

