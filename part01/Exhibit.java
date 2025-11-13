package part01;


import java.util.ArrayList;

public class Exhibit {
	
	private static int nextIdExhibit = 1;
	
	private String name;
	private int id;
	private ArrayList<Artifact> exhibitArtifacts;
	
	public Exhibit(String name, ArrayList<Artifact> exhibitArtifacts) throws Exception{
		
		
		if (!setName(name) || !setExhibitArtifacts(exhibitArtifacts) ) {
			throw new Exception("Your values were deemed invalid. Name must not be empty and you should be inputting 5 artifacts (No more, no less).");
		}
		
		this.id = nextIdExhibit;
		nextIdExhibit++;
		
		
	}
	
	public String getName() {
		return this.name;
	}
	
	public ArrayList<Artifact> getExhibitArtifacts(){
		return this.exhibitArtifacts;
	}
	
	public int getId() {
		return this.id;
	}
	
	public boolean setName(String name) {
		if (checkString(name)) {
			this.name = name;
			return true;
		}
		return false;
	}
	
	public boolean setExhibitArtifacts(ArrayList<Artifact> ea) {
		
		if(ea != null && ea.size() == 5 ) {
			this.exhibitArtifacts = new ArrayList<>(ea);
			return true;
		}
		return false;
		
	}
	
	@Override 
	public String toString() {
		return ("ID: " + getId() + " \nName: " + getName());
	}
	
	private boolean checkString(String str) {
		// will only accept non-null/non-empty strings
		if (str != null) {
			// trim() results in a String with leading/trailing 'white-space' chars removed
			str = str.trim();
			if (str.length() != 0) {
				return true;
			}
		}
		return false;
	}

	public String getType() {
		// TODO Auto-generated method stub
		return null;
	}
	
	

	
	

}
