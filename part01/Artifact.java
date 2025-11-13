package part01;

public class Artifact {
	
	private static int nextIdArtifact = 1;
	
	private String name;
	private int id;
	private ArtifactType type;
	private int engagementTime;
	private static final int MIN_ENGAGEMENT_TIME = 0;
	private static final int MAX_ENGAGEMENT_TIME = 1440;
	
	
	public Artifact(String name, ArtifactType type, int engagementTime) throws Exception{
		
		if (!setName(name)){
			throw new Exception("Please enter a valid name (must not be empty): ");
		}
						
				
		if (!setType(type)) { 
			throw new Exception("Please enter a valid type from the list (must not be empty):");
		}
			
		if(!setEngagementTime(engagementTime)) {
			throw new Exception("Please enter a valid number (must not be empty, and be between 0-1440):");
		}
			
		
		this.id = nextIdArtifact;
		nextIdArtifact++;
		
		
	}
	
	//Getters
	
	public String getName() {
		return this.name;
	}
	
	public int getId() {
		return this.id;
	}
	
	public ArtifactType getType() {
		return this.type;
	}
	
	public int getEngagementTime() {
		return this.engagementTime;
	}
	

	
	
	
	//Setters
	
	public boolean setName(String name) {
		if (checkString(name)) {
			this.name = name;
			return true;
		}
		return false;
	}
	
	public boolean setType(ArtifactType t) {
	    if (t == null) {
	        return false;
	    }

	    String a = String.valueOf(t);
	    System.out.println("Input type as string: " + a);
	    
	    for(String item: Resources.listTypes) {
	    	
	    	if (a.equals(item)) {
	    		this.type = t;
	    		return true;
	    	}
	    }
	
	    System.out.println("Type not found in listTypes.");
	    return false;
	}
	
	
	public boolean setEngagementTime(int et) {
		if (et >= MIN_ENGAGEMENT_TIME && et <= MAX_ENGAGEMENT_TIME) {
			this.engagementTime = et;
			return true;
		}
		return false;
	}
	
	
	
	@Override 
	public String toString() {
		return ("ID: " + getId() + " \nName: " + getName() + "\nType: " + getType() + "\nEngagement Time: " + getEngagementTime() + " minutes");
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
	

}
