package part01;

import java.util.ArrayList;

public class AnnualPlan {
    private String year;
    private ArrayList<ArrayList<Exhibit>> exhibitsByMonth;

    // Constructor
    public AnnualPlan(String year) {
        this.year = year;
        exhibitsByMonth = new ArrayList<>();

        // Initialize each month with empty lists
        for (int i = 0; i < 12; i++) {
            exhibitsByMonth.add(new ArrayList<>());
        }
    }

    // Add an exhibit to a specific month and hall
    public void addExhibit(int month, int hall, Exhibit exhibit) {
        if (month < 1 || month > 12 || hall < 1 || hall > 3) {
            System.out.println("Invalid month or hall. Please check your input.");
            return;
        }

        ArrayList<Exhibit> monthExhibits = exhibitsByMonth.get(month - 1);

        // Simplified handling: expand list only if necessary
        while (monthExhibits.size() < hall) {
            monthExhibits.add(null);
        }

        if (monthExhibits.get(hall - 1) != null) {
            System.out.println("Replacing exhibit in Month " + month + ", Hall " + hall + ".");
        } else {
            System.out.println("Adding exhibit to Month " + month + ", Hall " + hall + ".");
        }

        monthExhibits.set(hall - 1, exhibit);
    }

    // Display the annual plan
    public void displayPlan() {
        System.out.println("\n--- Annual Plan for " + year + " ---");
        for (int month = 0; month < exhibitsByMonth.size(); month++) {
            System.out.println("\nMonth: " + getMonthName(month));
            ArrayList<Exhibit> monthExhibits = exhibitsByMonth.get(month);

            for (int hall = 0; hall < 3; hall++) {
                String exhibitDetails = hall < monthExhibits.size() && monthExhibits.get(hall) != null
                        ? monthExhibits.get(hall).getName() + " (" + monthExhibits.get(hall).getType() + ")"
                        : "Empty";
                System.out.println("  Hall " + (hall + 1) + ": " + exhibitDetails);
            }
        }
    }

    // Update an exhibit in a specific month and hall
    public void updateExhibit(int month, int hall, Exhibit newExhibit) {
        if (month < 1 || month > 12 || hall < 1 || hall > 3) {
            System.out.println("Invalid month or hall. Please check your input.");
            return;
        }

        ArrayList<Exhibit> monthExhibits = exhibitsByMonth.get(month - 1);

        if (hall <= monthExhibits.size() && monthExhibits.get(hall - 1) != null) {
            monthExhibits.set(hall - 1, newExhibit);
            System.out.println("Exhibit updated for Month " + month + ", Hall " + hall + ".");
        } else {
            System.out.println("No exhibit found in Month " + month + ", Hall " + hall + ".");
        }
    }

    // Helper to get month name
    private String getMonthName(int index) {
        String[] months = {"January", "February", "March", "April", "May", "June",
                           "July", "August", "September", "October", "November", "December"};
        return months[index];
    }
}
