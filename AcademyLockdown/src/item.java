

import java.io.Serializable;

public class item implements Serializable {
	private String itemName;
	private boolean isHeavy;
	
	public item(String n) {
		this(n, false);
	}
	
	public item(String n, boolean heavy) {
		itemName = n;
		isHeavy = heavy;
	}
	
	public String getName() {
		return itemName;
	}
	
	public void setName(String n) {
		itemName = n;
	}
	
	public String toString() {
		return itemName;
	}
	
	public void setHeavy(boolean y) {
		isHeavy = y;
	}
	
	public boolean getheavy() {
		return isHeavy;
	}
	
	public void use() {
		runGame.print("You cannot use this item here.");
	}
	
	public void open() {
		runGame.print("You cannot open anything with this item here.");
	}
	
	public void close() {
		runGame.print("You cannot close anything with this item here.");
	}
	
	public void read() {
		runGame.print("You cannot read anything with this item here");
	}
	
}
