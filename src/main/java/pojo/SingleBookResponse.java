package pojo;
import com.google.gson.annotations.SerializedName;

public class SingleBookResponse {
	@SerializedName("current-stock")
	private int currentstock;
	private int id;
	private boolean available;
	private String name;
	private float price;
	private String author;

	public int getCurrentstock() {
		return currentstock;
	}
	public void setCurrentstock(int currentstock) {
		this.currentstock = currentstock;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	
}
