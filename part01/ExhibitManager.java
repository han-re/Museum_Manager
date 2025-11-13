package part01;

import java.util.ArrayList;
import java.util.Scanner;

public class ExhibitManager extends ArtifactManager {
    
    // List to store all the exhibits
    private static ArrayList<Exhibit> exhibitsL = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);
    private static ArrayList<Artifact> exhibitArtifacts = new ArrayList<>();

    // Method to add a new exhibit
    public void addExhibit() {
        try {
            // Prompt the user to enter the name of the exhibit
            System.out.print("Enter Exhibit name: ");
            String userExhibitName = input.nextLine();
            System.out.println();
            System.out.println("To create an exhibit, you will have to create 5 artifacts first");

            // Clear the list to ensure it starts empty for each new exhibit
            exhibitArtifacts.clear();

            // Loop to add 5 artifacts to the exhibit
            for (int i = 0; i < 5; i++) {
                ArtifactManager artifactManager = new ArtifactManager();
                artifactManager.addArtifact(); // Add an artifact using the ArtifactManager class
                // Add the last artifact created to the exhibitArtifacts list
                exhibitArtifacts.add(artifactsL.get(artifactsL.size() - 1));
            }

            // Create a new exhibit with the name and list of artifacts
            Exhibit exhibit = new Exhibit(userExhibitName, exhibitArtifacts);
            exhibitsL.add(exhibit); // Add the new exhibit to the list of exhibits
            System.out.println("Exhibit has been created.\n");
            printAllExhibits(); // Print all exhibits to show the updated list

        } catch (Exception ex) {
            // Catch any exceptions that happen during the exhibit creation process
            System.out.println("Problem creating Artifact instance.\n");
            System.out.println(ex);
        }
    }

    // Method to delete an exhibit based on its ID
    public void deleteExhibit() {
        if (exhibitsL.isEmpty()) {
            // If there are no exhibits, inform the user
            System.out.println("No exhibits found.");
            return;
        }

        // Prompt the user to enter an exhibit ID
        System.out.print("Enter Exhibit ID to delete: ");
        printAllExhibits(); // Print all exhibits to help the user choose an ID

        boolean validInput = false; // To track if a valid ID was provided

        while (!validInput) {
            try {
                System.out.print("Enter the ID Number of the exhibit you want to delete: ");
                String userIDNum = input.nextLine(); // Get user input for the exhibit ID

                // Iterate through the list of exhibits to find a match
                for (int i = 0; i < exhibitsL.size(); i++) {
                    if (String.valueOf(exhibitsL.get(i).getId()).equals(userIDNum)) {
                        exhibitsL.remove(i); // Remove the exhibit from the list
                        System.out.println("Exhibit deleted successfully.");
                        validInput = true; // Mark input as valid
                        break; // Exit loop since the exhibit has been found and removed
                    }
                }
                System.out.println("\nNo Exhibit found with the given ID. Please try again.\n");

            } catch (Exception ex) {
                // Handle any exceptions that occur during deletion
                System.out.println("An error occurred, Please try again. " + ex.getMessage());
                input.nextLine(); // Clear any invalid input
            }
        }
    }

    // Method to update the details of an existing exhibit
    public void updateExhibit() {
        if (exhibitsL.isEmpty()) {
            // If there are no exhibits, inform the user
            System.out.println("To Update an Exhibit you will have to create one first, Please Try Again.");
            return;
        }

        // Print all exhibits to help the user choose one to update
        printAllExhibits();

        System.out.println("Enter Exhibit ID to update: ");
        String userIDNum = input.nextLine(); // Get the ID of the exhibit to update

        // Loop through the exhibits to find the one with the matching ID
        for (Exhibit e : exhibitsL) {
            if (String.valueOf(e.getId()).equals(userIDNum)) {
                try {
                    // Show current exhibit details
                    System.out.println("Current details: " + e);

                    // Prompt the user for a new name and update if provided
                    System.out.print("Enter New Name (press enter to keep current): ");
                    String newName = input.nextLine();
                    if (newName != null && !newName.isEmpty()) {
                        e.setName(newName);
                    }

                    System.out.println("Modify Artifacts in Current Exhibit");
                    ArrayList<Artifact> ea = e.getExhibitArtifacts();

                    // Check if there are any artifacts to modify
                    if (ea.isEmpty()) {
                        System.out.println("To Modify an Artifact you will have to create one first, Please Try Again.");
                        return;
                    }

                    // Print current artifacts for reference
                    for (Artifact artifacts : ea) {
                        System.out.println(artifacts);
                    }

                    // Prompt the user to select an artifact to update
                    System.out.print("Enter Artifact ID to update: ");
                    String userIDNum2 = input.nextLine();

                    boolean artifactID = false; // To track if the artifact ID is valid

                    // Loop through artifacts to find the one to update
                    for (Artifact a : ea) {
                        if (String.valueOf(a.getId()).equals(userIDNum2)) {
                            artifactID = true; // Mark artifact ID as valid
                            try {
                                // Show current artifact details
                                System.out.println("Current details: " + a);

                                // Update the artifact's name if provided
                                System.out.print("Enter New Name (Press enter to keep current): ");
                                String newName2 = input.nextLine();
                                if (newName2 != null && !newName2.isEmpty()) {
                                    a.setName(newName2);
                                }

                                // Update the artifact type if provided
                                System.out.print("Enter a New Type from the list below (Press enter to keep current):");
                                for (String list : Resources.listTypes) {
                                    System.out.print(list + ", ");
                                }
                                System.out.println();
                                String newType = input.nextLine();
                                if (newType != null && !newType.isEmpty()) {
                                    try {
                                        a.setType(ArtifactType.valueOf(newType.toUpperCase()));
                                    } catch (IllegalArgumentException ex) {
                                        System.out.println("Invalid type! Type not updated.");
                                    }
                                }

                                // Update the artifact's engagement time if provided
                                System.out.print("Enter New Engagement Time (Press enter to keep current): ");
                                String newEngagementTime = input.nextLine();
                                if (newEngagementTime != null && !newEngagementTime.isEmpty()) {
                                    try {
                                        int time = Integer.parseInt(newEngagementTime);
                                        if (time >= 0) {
                                            a.setEngagementTime(time);
                                        } else {
                                            System.out.println("Engagement time must be positive. Not updated.");
                                        }
                                    } catch (NumberFormatException ex) {
                                        System.out.println("Invalid input. Engagement time not updated.");
                                    }
                                }
                            } catch (Exception ex) {
                                // Handle any exceptions that occur while updating the artifact
                                System.out.println("Error updating Artifact: " + ex.getMessage());
                            }

                            // Confirm the artifact was updated
                            System.out.println("Artifact updated successfully!");
                            break;
                        }
                    }

                    // If artifact ID was not found, show an error message
                    if (!artifactID) {
                        System.out.println("Could not find artifact with this ID.");
                    }

                } catch (Exception ex) {
                    // Handle any exceptions that occur while updating the exhibit
                    System.out.println("Error updating Exhibit: " + ex.getMessage());
                }

                // Confirm the exhibit was updated
                System.out.println("Exhibit updated successfully!");
                break;
            }
        }
    }

    // Method to view exhibits with sorting options
    public static void viewExhibit() {
        if (exhibitsL.isEmpty()) {
            // If there are no exhibits, inform the user
            System.out.println("To View an Exhibit you will have to create one first, Please Try Again.");
            return;
        }

        System.out.println("1. View exhibits by Name\n2. View exhibits by ID Number\n Enter your choice here (1 or 2): ");
        int choice = input.nextInt(); // Get user choice
        input.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                sortExhibitsByName(); // Sort and display exhibits by name
                break;
            case 2:
                printAllExhibits(); // Print all exhibits by ID
                break;
            default:
                System.out.println("Invalid Number"); // Handle invalid choice
        }
    }

    // Helper method to sort exhibits by name (using bubble sort)
    private static void sortExhibitsByName() {
        for (int i = 0; i < exhibitsL.size() - 1; i++) {
            for (int j = 0; j < exhibitsL.size() - i - 1; j++) {
                // Compare names case-insensitively
                if (exhibitsL.get(j).getName().compareToIgnoreCase(exhibitsL.get(j + 1).getName()) > 0) {
                    swap(j, j + 1); // Swap exhibits if they are out of order
                }
            }
        }
        printAllExhibits(); // Print the sorted list
    }

    // Method to swap two exhibits in the list
    private static void swap(int i, int j) {
        Exhibit temp = exhibitsL.get(i);
        exhibitsL.set(i, exhibitsL.get(j));
        exhibitsL.set(j, temp);
    }

    // Method to search for an exhibit by ID, name, or part of the name
    public void searchExhibit() {
        System.out.println("1. Search by ID\n2. Search by Name\n3. Search by Part of Name\nEnter your choice: ");
        int choice = input.nextInt();
        input.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                // Search by exact ID
                System.out.print("Enter ID to search: ");
                String idSearch = input.nextLine();
                for (Exhibit e : exhibitsL) {
                    if (String.valueOf(e.getId()).equals(idSearch)) {
                        System.out.println("Exhibit found: " + e);
                        return;
                    }
                }
                System.out.println("Exhibit not found.");
                break;
            case 2:
                // Search by exact name
                System.out.print("Enter Name to search: ");
                String nameSearch = input.nextLine();
                for (Exhibit e : exhibitsL) {
                    if (e.getName().equalsIgnoreCase(nameSearch)) {
                        System.out.println("Exhibit found: " + e);
                        return;
                    }
                }
                System.out.println("Exhibit not found.");
                break;
            case 3:
                // Search by part of the name
                System.out.print("Enter part of the name to search: ");
                String partialName = input.nextLine();
                for (Exhibit e : exhibitsL) {
                    if (e.getName().toLowerCase().contains(partialName.toLowerCase())) {
                        System.out.println("Exhibit found: " + e);
                    }
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // Method to print all exhibits in the list
    public static void printAllExhibits() {
        if (exhibitsL.isEmpty()) {
            System.out.println("No Exhibits available.");
        } else {
            System.out.println("List of Exhibits:");
            for (Exhibit exhibit : exhibitsL) {
                System.out.println(exhibit);
            }
        }
    }
}
