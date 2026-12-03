

import java.util.HashMap;

import java.io.Serializable;

public class room {
	
	private room[] rooms;
	private String roomName;
	private HashMap<String, item> roomItems;
	private HashMap<String, NPC> roomNPCs;
	private boolean locked;

	public room(String n, boolean l) {
		roomName = n;
		rooms = new room[6];
		roomItems = new HashMap<>();
		roomNPCs = new HashMap<>();
		runGame.Rooms.add(this);
		locked = l;
	}

	public boolean getLocked() {
		return locked;
	}
	
	public void setLocked(boolean l) {
		locked = l;
	}
	
	public String getRoomName() {
		return roomName;
	}
	
	public String getDescription() {
		return runGame.roomDes.get(roomName);
	}
	
	public void setRoomName(String n) {
		roomName = n;
	}
	
	public void setDescription(String d) {
		runGame.roomDes.replace(roomName, d);
	}
	
	public void addExit(room r, int i) {
		rooms[i] = r;
	}
	
	public room getExit(int i) {
		return rooms[i];
	}
	
	public item getRoomItem(String n) {
		return roomItems.get(n);
	}
	
	public void setRoomItem(String n, item i) {
		roomItems.put(n, i);
	}
	
	public void removeItem(String n) {
		roomItems.remove(n);
	}
	
	public HashMap<String, item> getItems(){
		return roomItems;
	}
	
	public HashMap<String, NPC> getNPCs(){
		return roomNPCs;
	}
	
	public NPC getRoomNPC(String n) {
		return roomNPCs.get(n);
	}
	
	public void setRoomNPC(String n, NPC l) {
		roomNPCs.put(n, l);
	}
	public void removeRoomNPC(String n) {
		roomNPCs.remove(n);
	}
	
	public String toString() {
		String r = "Room Name: " + roomName;
		r += "\n" + "Description: " + runGame.roomDes.get(roomName);
		return r;
	}
	
	
	
}
