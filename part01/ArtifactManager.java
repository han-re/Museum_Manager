package part01;

import java.util.ArrayList;
import java.util.Scanner;

public class ArtifactManager {
	
	protected static ArrayList<Artifact> artifactsL = new ArrayList<>();
	private static Scanner input = new Scanner(System.in);
	
	
	
	public void addArtifact() {
		System.out.print("Enter Artifact name: ");
		String userArtifactName = input.nextLine();
		
		
		for (String list: Resources.listTypes) {
			System.out.print(list);
			System.out.print(", ");
		}
		System.out.println();
		System.out.print("Enter a Type from the list above: ");
		
		ArtifactType userArtifactType;
		try {
			userArtifactType = ArtifactType.valueOf(input.nextLine().toUpperCase());
		
		}catch(IllegalArgumentException e){
			System.out.println("Invalid choice, Try Again.");
			return;
		}
		
		System.out.print("Enter number of minutes of engagement: ");
		int userEngagementTime = input.nextInt();
		input.nextLine();
		
		
		try {
			Artifact artifact = new Artifact(userArtifactName, userArtifactType, userEngagementTime);
			artifactsL.add(artifact);
			System.out.println("Artifact has been created.\n");
			System.out.println();
			for(Artifact artifacts: artifactsL) {
				System.out.println(artifacts);
			}
		} catch (Exception ex) {
			System.out.println("Problem creating Artifact instance.\n");
			System.out.println(ex);
		}
		
	}
	
	public void deleteArtifact() {
	    if (artifactsL.isEmpty()) {
	        System.out.println("No artifacts found.");
	        return;
	    }
	    
	    printAllArtifacts();

	    boolean validInput = false; 

	    while (!validInput) {
	        try {
	            System.out.print("Enter the ID Number of the artifact you want to delete: ");
	            String userIDNum = input.nextLine();

	            for (int i = 0; i < artifactsL.size(); i++) {
	                if (String.valueOf(artifactsL.get(i).getId()).equals(userIDNum)) {
	                    artifactsL.remove(i);
	                    System.out.println("Artifact deleted successfully.");
	                    validInput = true; 
	                    break;
	                }
	            }
	            System.out.println("\nNo artifact found with the given ID. Please try again.\n");
	            
	        } catch (Exception ex) {
	            System.out.println("An error occured, Please try again. " + ex.getMessage());
	            input.nextLine(); // Clear any invalid input
	        }
	    }
	}
		
		
	
	public void viewArtifact() {
		
		if (artifactsL.isEmpty()) {
            System.out.println("No artifacts found.");
            return;
        }
		
		System.out.println("1. View Artifacts by Name\n2. View Artifacts by Type\n3. View Artifacts by ID Number\n Enter your choice here (1-3): ");
		int choice = input.nextInt();
		input.nextLine();
		
		switch(choice) {
			case 1:
				sortArtifactsByName();
				break;
			
			case 2: 
				sortArtifactsByType();
				break;
				
			case 3:
				printAllArtifacts();
				break;
			
			default:
				System.out.println("Invalid Number");
		}
	}
	

    private void sortArtifactsByName() {
        for (int i = 0; i < artifactsL.size() - 1; i++) {
            for (int j = 0; j < artifactsL.size() - i - 1; j++) {
                // Compare names case-insensitively
                if (artifactsL.get(j).getName().compareToIgnoreCase(artifactsL.get(j + 1).getName()) > 0) {
                    swap(j, j + 1);
                }
            }
        }
        printAllArtifacts();

    }

	

    private void sortArtifactsByType() {
        for (int i = 0; i < artifactsL.size() - 1; i++) {
            for (int j = 0; j < artifactsL.size() - i - 1; j++) {
                // Compare types case-insensitively
                if (artifactsL.get(j).getType().compareTo(artifactsL.get(j + 1).getType()) > 0) {
                    swap(j, j + 1);
                }
            }
        }
    }
    


    private void swap(int i, int j) {
        Artifact temp = artifactsL.get(i);
        artifactsL.set(i, artifactsL.get(j));
        artifactsL.set(j, temp);
    }
    
	
	public void updateArtifact() {
		
	    if (artifactsL.isEmpty()) {
	        System.out.println("To Update an Artifact you will have to create one first, Please Try Again.");
	        return;
	    }

	    printAllArtifacts();
	    
	    
	    System.out.print("Enter Artifact ID to update: ");
        String userIDNum = input.nextLine();
        
        boolean artifactID = false; 


	    for (Artifact a : artifactsL) {
	    	if (String.valueOf(a.getId()).equals(userIDNum)) {
	    		artifactID = true;
	    		try {
		    		System.out.println("Current details: " + a);
		    		
		    		
		    	    System.out.print("Enter New Name (Press enter to keep current): ");
		    	    String newName = input.nextLine();
		    	    
		    	    if (newName != null && !newName.isEmpty()) {
		    	        a.setName(newName);
		    	    }
		    	    
		    	    System.out.print("Enter a New Type from the list below (Press enter to keep current):");
		    	    for (String list : Resources.listTypes) {
		    	        System.out.print(list + ", ");
		    	    }
		    	    System.out.println();
		    	    
		    	    String newType = input.nextLine();
		    	    if (newType != null && !newType.isEmpty()) {
		    	        try {
		    	            a.setType(ArtifactType.valueOf(newType.toUpperCase()));
		    	        } catch (IllegalArgumentException e) {
		    	            System.out.println("Invalid type! Type not updated.");
		    	        }
		    	    }
		    	    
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
		    	        } catch (NumberFormatException e) {
		    	            System.out.println("Invalid input. Engagement time not updated.");
		    	        }
		    	    }
	    		}catch(Exception ex) {
	    			System.out.println("Error updating Artifact: " + ex.getMessage());
	    		}
	    	    
	    	    System.out.println("Artifact updated successfully!");
	    	    break;
	    	    
	    	}
	    }
	    
	    if(!artifactID) {
	    	System.out.println("Could not find artifact with this ID.");
	    }

	}
	
	public void searchArtifacts() {
	    System.out.println("Search by: 1. ID, 2. Name, 3. Part-Name, 4. Type");

	    try {
	        int choice = Integer.parseInt(input.nextLine().trim());

	        switch (choice) {
	            case 1:
	                searchById();
	                break;
	            case 2:
	                searchByName();
	                break;
	            case 3:
	                searchByPartName();
	                break;
	            case 4:
	                searchByType();
	                break;
	            default:
	                System.out.println("Invalid search option. Please choose between 1 and 4.");
	        }
	    } catch (NumberFormatException e) {
	        System.out.println("Invalid input. Please enter a number between 1 and 4.");
	    }
	}

	private void searchById() {
	    System.out.println("Enter Artifact ID:");
	    String userId = input.nextLine().trim();

	    boolean found = false;
	    for (Artifact a : artifactsL) {
	        if (String.valueOf(a.getId()).equals(userId)) {
	            System.out.println(a);
	            found = true;
	            break;
	        }
	    }

	    if (!found) {
	        System.out.println("No artifact found with the given ID.");
	    }
	}

	private void searchByName() {
	    System.out.println("Enter Full Name:");
	    String name = input.nextLine().trim();

	    boolean found = false;
	    for (Artifact artifact : artifactsL) {
	        if (artifact.getName().equals(name)) {
	            System.out.println(artifact);
	            found = true;
	        }
	    }

	    if (!found) {
	        System.out.println("No artifacts found with the given Name.");
	    }
	}

	private void searchByPartName() {
	    System.out.println("Enter Part Name:");
	    String partName = input.nextLine().trim();

	    boolean found = false;
	    for (Artifact artifact : artifactsL) {
	        if (artifact.getName().contains(partName)) {
	            System.out.println(artifact);
	            found = true;
	        }
	    }

	    if (!found) {
	        System.out.println("No artifacts found containing the given Part Name.");
	    }
	}

	private void searchByType() {
	    System.out.println("Enter Type:");
	    String type = input.nextLine().trim();
	    
	    //ArtifactType.valueOf(newType.toUpperCase())

	    boolean found = false;
	    for (Artifact a : artifactsL) {
	        if (a.getType().equals(ArtifactType.valueOf(type.toUpperCase()))) {
	            System.out.println(a);
	            found = true;
	        }
	    }

	    if (!found) {
	        System.out.println("No artifacts found with the given Type.");
	    }
	}


    protected void printAllArtifacts() {
        for(Artifact artifacts: artifactsL) {
        	System.out.println(artifacts);
        }
    }
    
	
	
	
	
	
}