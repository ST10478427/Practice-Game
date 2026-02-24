package StreamService;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ------------------ SERIES CLASS ------------------
class Series {
    private String seriesId;
    private String seriesName;
    private int seriesAge;
    private int numberOfEpisodes;

    // Shared collection of all series
    private static List<Series> seriesList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Constructor
    public Series(String id, String name, int age, int episodes) {
        this.seriesId = id;
        this.seriesName = name;
        this.seriesAge = age;
        this.numberOfEpisodes = episodes;
    }

    // ------------------ GETTERS (needed for testing) ------------------
    public String getSeriesId() { return seriesId; }
    public String getSeriesName() { return seriesName; }
    public int getSeriesAge() { return seriesAge; }
    public int getNumberOfEpisodes() { return numberOfEpisodes; }

    // ------------------ MENU METHODS ------------------

    // Capture a new series
    public static void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("****************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        int age = readValidAge();

        System.out.print("Enter the number of episodes for " + name + ": ");
        int episodes;
        try {
            episodes = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            episodes = 0;
        }

        Series newSeries = new Series(id, name, age, episodes);
        seriesList.add(newSeries);

        System.out.println("Series processed successfully!!!");
    }

    // Search for a series by ID
    public static void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String searchId = scanner.nextLine();

        Series found = findSeriesById(searchId);

        if (found != null) {
            System.out.println("----------------------------");
            System.out.println("SERIES ID: " + found.seriesId);
            System.out.println("SERIES NAME: " + found.seriesName);
            System.out.println("SERIES AGE RESTRICTION: " + found.seriesAge);
            System.out.println("NUMBER OF EPISODES: " + found.numberOfEpisodes);
            System.out.println("----------------------------");
        } else {
            System.out.println("----------------------------");
            System.out.println("Series with Series Id: " + searchId + " was not found!");
            System.out.println("----------------------------");
        }
    }

    // Update a series
    public static void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String updateId = scanner.nextLine();

        Series found = findSeriesById(updateId);

        if (found != null) {
            System.out.print("Enter the new series name: ");
            found.seriesName = scanner.nextLine();

            found.seriesAge = readValidAge();

            System.out.print("Enter the number of episodes: ");
            try {
                found.numberOfEpisodes = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                found.numberOfEpisodes = 0;
            }

            System.out.println("Series updated successfully!!!");
        } else {
            System.out.println("----------------------------");
            System.out.println("Series with Series Id: " + updateId + " was not found!");
            System.out.println("----------------------------");
        }
    }

    // Delete a series
    public static void DeleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String deleteId = scanner.nextLine();

        Series found = findSeriesById(deleteId);

        if (found != null) {
            System.out.print("Are you sure you want to delete series " + found.seriesId + " from the system? Yes (y) to delete: ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                seriesList.remove(found);
                System.out.println("--------------------------------------");
                System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
                System.out.println("--------------------------------------");
            } else {
                System.out.println("Delete operation cancelled.");
            }
        } else {
            System.out.println("--------------------------------------");
            System.out.println("Series with Series Id: " + deleteId + " was not found!");
            System.out.println("--------------------------------------");
        }
    }

    // Print series report
    public static void SeriesReport() {
        System.out.println("\nSERIES REPORT - 2025");
        System.out.println("=================================================");

        if (seriesList.isEmpty()) {
            System.out.println("No series captured yet.");
        } else {
            int counter = 1;
            for (Series s : seriesList) {
                System.out.println("Series " + counter);
                System.out.println("=================================================");
                System.out.println("SERIES ID: " + s.seriesId);
                System.out.println("SERIES NAME: " + s.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.seriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.numberOfEpisodes);
                System.out.println("=================================================");
                counter++;
            }
        }
    }

    // Exit application
    public static void ExitSeriesApplication() {
        System.out.println("Exiting application... Goodbye!");
        scanner.close();
        System.exit(0);
    }

    // ------------------ TESTABLE HELPER METHODS ------------------

    public static Series findSeriesById(String id) {
        for (Series s : seriesList) {
            if (s.seriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }

    public static boolean updateSeriesById(String id, String newName, int newAge, int newEpisodes) {
        Series s = findSeriesById(id);
        if (s != null) {
            s.seriesName = newName;
            s.seriesAge = newAge;
            s.numberOfEpisodes = newEpisodes;
            return true;
        }
        return false;
    }

    public static boolean deleteSeriesById(String id) {
        Series s = findSeriesById(id);
        if (s != null) {
            seriesList.remove(s);
            return true;
        }
        return false;
    }

    public static boolean isValidAge(int age) {
        return (age >= 2 && age <= 18);
    }

    // Testing helpers
    public static void clearSeriesList() {
        seriesList.clear();
    }

    public static void addSeries(Series s) {
        seriesList.add(s);
    }

    // ------------------ UTIL ------------------
    private static int readValidAge() {
        int age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String ageInput = scanner.nextLine();

            try {
                age = Integer.parseInt(ageInput);
                if (!isValidAge(age)) {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.println("Please re-enter the series age >> ");
                } else {
                    return age;
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.println("Please re-enter the series age >> ");
            }
        }
    }
}

// ------------------ STREAMSERVICE (MAIN CLASS) ------------------
public class StreamService {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Welcome Screen
        System.out.println("LATEST SERIES - 2025");
        System.out.println("****************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");

        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            System.out.println("Exiting application... Goodbye!");
            System.exit(0);
        }

        // Main Menu Loop
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter choice: ");

            int option;
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                continue;
            }

            switch (option) {
                case 1:
                    Series.CaptureSeries();
                    break;
                case 2:
                    Series.SearchSeries();
                    break;
                case 3:
                    Series.UpdateSeries();
                    break;
                case 4:
                    Series.DeleteSeries();
                    break;
                case 5:
                    Series.SeriesReport();
                    break;
                case 6:
                    Series.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid option. Please select 1 - 6.");
            }
        }
    }
}