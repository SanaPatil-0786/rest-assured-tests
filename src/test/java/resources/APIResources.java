package resources;

public enum APIResources {
	getBookStatus("/status"),
	getListOfbooks("/books"),
	getSingleBook("/books"),
	postSubmitanOrder("/orders"),
	deleteanOrder("/orders");
	
	private String resources;
	
	APIResources(String resources){
		this.resources= resources;
	}
	
	public String getResources() {
		return resources;
	}
	
	

}
