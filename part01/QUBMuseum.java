package part01;

import java.util.Scanner;

public class QUBMuseum {
	

	public static void main(String[] args) {
		Menu mainMenu = new Menu("QUB Museum", Resources.mainOptions);
		int choice = 0;
		boolean quit = false;
		do {
			choice = mainMenu.getUserChoice();
			quit = processChoice(choice);
		} while (!quit);

		System.out.println("All done - Goodbye!");
	}

	private static boolean processChoice(int choice) {
		boolean quit = false;
		switch (choice) {
		case 1:
			manageArtifacts();
			break;
		case 2:
			manageExhibits();
			break;
		case 3:
			manageAnnualSchedule();
			break;
		case 4:
			quit = true;
		}
		return quit;
	}

	private static void manageArtifacts() {
		System.out.println("Manage Artifacts");
		System.out.println("");
		ArtifactManager Artmain = new ArtifactManager();
		int choice = 0;
		boolean quit = false;
		do {
			switch (choice) {
			case 1:
				Artmain.addArtifact();
				break;
			case 2:
				Artmain.deleteArtifact();
				break;
			case 3:
				Artmain.updateArtifact();
				break;
			case 4:
				Artmain.searchArtifacts();
				break;
			case 5:
				quit = true;
				break;
			}
		} while (!quit);

		System.out.println("All done - Goodbye!");
	}
	

	private static void manageExhibits() {
		System.out.println("Manage Exhibits");
		System.out.println("");
		ExhibitManager exmain = new ExhibitManager();
		int choice = 0;
		boolean quit = false;
		do {
			switch (choice) {
			case 1:
				exmain.addExhibit();
				break;
			case 2:
				exmain.deleteExhibit();
				break;
			case 3:
				exmain.updateExhibit();
				break;
			case 4:
				exmain.searchExhibit();
				break;
			case 5:
				quit = true;
				break;
			}
		} while (!quit);

		System.out.println("All done - Goodbye!");
	}

	private static void manageAnnualSchedule() {
		Scanner input = new Scanner(System.in);
		System.out.println("Manage Annual Schedule");
		System.out.println("");
		AnnualPlan apmain = new AnnualPlan("2024");
		int choice = 0;
		boolean quit = false;
		do {
			switch (choice) {
			case 1:
				System.out.println("Enter month: ");
				apmain.addExhibit(choice, choice, null);
				break;
			case 2:
				apmain.displayPlan();
				break;
			case 3:
				apmain.updateExhibit(choice, choice, null);
				break;
			case 4:
				quit = true;
				break;
			}
		} while (!quit);

		System.out.println("All done - Goodbye!");
	}
}

