import java.util.Scanner;

public class Interface {
    private Country country;
    private Scanner scanner;

    public Interface() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        int option;
        do {
            printMenu();
            option = readInt("Choose an option: ");

            switch (option) {
                case 1:
                    readInitialData();
                    break;
                case 2:
                    addProvince();
                    break;
                case 3:
                    addMunicipalityToProvince();
                    break;
                case 4:
                    addCityToMunicipality();
                    break;
                case 5:
                    showCountrySummary();
                    break;
                case 6:
                    showTotalPopulation();
                    break;
                case 7:
                    deleteCity();
                    break;
                case 8:
                    deleteMunicipality();
                    break;
                case 9:
                    deleteProvince();
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (option != 0);
    }

    private void printMenu() {
        System.out.println("\n===== NATIONAL CENSUS SYSTEM =====");
        System.out.println("1. Read initial data input");
        System.out.println("2. Add a new Province");
        System.out.println("3. Add a Municipality to a Province");
        System.out.println("4. Add a City to a Municipality");
        System.out.println("5. Show country summary");
        System.out.println("6. Show total population");
        System.out.println("7. Delete a City");
        System.out.println("8. Delete a Municipality");
        System.out.println("9. Delete a Province");
        System.out.println("0. Exit");
    }

    private void readInitialData() {
        System.out.println("\n--- Read initial data input ---");

        String countryName = readLine("Enter country name: ");
        country = new Country(countryName);

        int numProvinces = readInt("How many provinces do you want to add? ");
        for (int i = 0; i < numProvinces; i++) {
            System.out.println("\nProvince " + (i + 1) + ":");
            String provinceName = readLine("  Name: ");
            Province province = new Province(provinceName);
            country.addProvince(province);

            int numMunicipalities = readInt("  How many municipalities in this province? ");
            for (int j = 0; j < numMunicipalities; j++) {
                System.out.println("  Municipality " + (j + 1) + ":");
                String municipalityName = readLine("    Name: ");
                Municipality municipality = new Municipality(municipalityName);
                province.addMunicipality(municipality);

                int numCities = readInt("    How many cities in this municipality? ");
                for (int k = 0; k < numCities; k++) {
                    System.out.println("    City " + (k + 1) + ":");
                    String cityName = readLine("      Name: ");
                    int population = readInt("      Population: ");
                    City city = new City(cityName, population);
                    municipality.addCity(city);
                }
            }
        }

        System.out.println("Initial data loaded successfully.");
    }

    private void addProvince() {
        if (!checkCountryCreated()) return;

        System.out.println("\n--- Add a new Province ---");
        String provinceName = readLine("Enter province name: ");
        Province province = new Province(provinceName);
        country.addProvince(province);
        System.out.println("Province added.");
    }

    private void addMunicipalityToProvince() {
        if (!checkCountryCreated()) return;

        System.out.println("\n--- Add a Municipality to a Province ---");
        String provinceName = readLine("Enter province name: ");
        Province province = country.getProvinceByName(provinceName);
        if (province == null) {
            System.out.println("Province not found.");
            return;
        }

        String municipalityName = readLine("Enter municipality name: ");
        Municipality municipality = new Municipality(municipalityName);
        province.addMunicipality(municipality);
        System.out.println("Municipality added.");
    }

    private void addCityToMunicipality() {
        if (!checkCountryCreated()) return;

        System.out.println("\n--- Add a City to a Municipality ---");
        String provinceName = readLine("Enter province name: ");
        Province province = country.getProvinceByName(provinceName);
        if (province == null) {
            System.out.println("Province not found.");
            return;
        }

        String municipalityName = readLine("Enter municipality name: ");
        Municipality municipality = province.getMunicipalityByName(municipalityName);
        if (municipality == null) {
            System.out.println("Municipality not found.");
            return;
        }

        String cityName = readLine("Enter city name: ");
        int population = readInt("Enter city population: ");
        City city = new City(cityName, population);
        municipality.addCity(city);
        System.out.println("City added.");
    }

    private void showCountrySummary() {
        if (!checkCountryCreated()) return;

        System.out.println("\n--- Country Summary ---");
        System.out.println(country.toString());
    }

    private void showTotalPopulation() {
        if (!checkCountryCreated()) return;

        int total = country.calculateTotalPopulation();
        System.out.println("\n--- Total Population ---");
        System.out.println("Total population of " + country.getName() + ": " + total);
    }

    private void deleteCity() {
        if (!checkCountryCreated()) return;

        System.out.println("\n--- Delete a City ---");
        String provinceName = readLine("Enter province name: ");
        Province province = country.getProvinceByName(provinceName);
        if (province == null) {
            System.out.println("Province not found.");
            return;
        }

        String municipalityName = readLine("Enter municipality name: ");
        Municipality municipality = province.getMunicipalityByName(municipalityName);
        if (municipality == null) {
            System.out.println("Municipality not found.");
            return;
        }

        String cityName = readLine("Enter city name: ");
        boolean deleted = municipality.deleteCityByName(cityName);
        if (deleted) {
            System.out.println("City deleted.");
        } else {
            System.out.println("City not found.");
        }
    }

    private void deleteMunicipality() {
        if (!checkCountryCreated()) return;

        System.out.println("\n--- Delete a Municipality ---");
        String provinceName = readLine("Enter province name: ");
        Province province = country.getProvinceByName(provinceName);
        if (province == null) {
            System.out.println("Province not found.");
            return;
        }

        String municipalityName = readLine("Enter municipality name: ");
        boolean deleted = province.deleteMunicipalityByName(municipalityName);
        if (deleted) {
            System.out.println("Municipality deleted.");
        } else {
            System.out.println("Municipality not found.");
        }
    }

    private void deleteProvince() {
        if (!checkCountryCreated()) return;

        System.out.println("\n--- Delete a Province ---");
        String provinceName = readLine("Enter province name: ");
        boolean deleted = country.deleteProvinceByName(provinceName);
        if (deleted) {
            System.out.println("Province deleted.");
        } else {
            System.out.println("Province not found.");
        }
    }

    private boolean checkCountryCreated() {
        if (country == null) {
            System.out.println("No country created yet. Use option 1 first (Read initial data input).");
            return false;
        }
        return true;
    }

    // Helpers to avoid Scanner.nextLine() issues

    private String readLine(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
