

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.function.Consumer;

import javax.swing.SwingUtilities;

public class runGame {
	
	
	private static room currentRoom = world.buildWorld();
	public static ArrayList<item> pInventory = new ArrayList<>();
	public static ArrayList<room> Rooms = new ArrayList<>();
	public static HashMap<String, String> roomDes = new HashMap<>();
	private static Consumer<String> guiOutput;
	
	public static void print(Object obj) {
	    if (guiOutput != null) {
	        guiOutput.accept(String.valueOf(obj));
	    } else {
	        System.out.println(obj);
	    }
	}
	public static boolean processCommand(String command) {
	    command = command.trim().toLowerCase();
	
	    if (command.isEmpty()) {
	        return true;
	    }
	
	    print("> " + command);
	
	    String[] parts = command.split("\\s+", 3);
	
	    switch (parts[0]) {
	        case "go":
	            if (parts.length < 2) {
	                print("Go where?");
	            } else {
	                move(parts[1]);
	            }
	            break;
	
	        case "take":
	            if (parts.length < 2) {
	                print("Take what?");
	            } else {
	                takeItem(parts[1]);
	            }
	            break;
	
	        case "i":
	        case "inventory":
	            print("Your inventory:");
	            for (item item : pInventory) {
	                print(item.toString());
	            }
	            break;
	
	        case "look":
	            print("Your current room is: " + currentRoom);
	            break;
	        
	        case "save":
	        	saveGame();
	        	print("Game was successfully saved!");
	        	break;
	        
	        case "load":
	        	loadGame();
	        	print("Game was successfully loaded!");
	        	break;
	        	
	        case "exit":
	            print("Farewell! Thanks for playing!");
	            return false;
	            
	        case "use":
	        	if (parts.length < 2) {
	        		print("Use what?");
	        		break;
	        	}
	        	for (item i : pInventory
	        			) {
	        		if (i.getName().equals(parts[1])) {
	        			i.use();
	        			break;
	        		}
	        	}
	        case "open":
	        	if (parts.length<2) {
	        		print("Open what?");
	        		break;
	        	}
	        	else {
	        		if (parts[1] == "safe" && getCurrentRoom().getRoomName() == "attic") {
	        			getCurrentRoom().getRoomItem("safe").open();
	        		}
	        		break;
	        	}
	        case "close":
	        	if (parts.length<2) {
	        		print("Close what?");
	        	}
	        	else {
	        		if (parts[1] == "safe" && getCurrentRoom().getRoomName() == "attic") {
	        			getCurrentRoom().getRoomItem("safe").close();
	        		}
	        		break;
	        	}
	        case "talk":
	        	if(parts.length<2) {
	        		print("Talk to who?");
	        		break;
	        	}
	        	else {
	        		if (getCurrentRoom().getNPCs().containsKey(parts[1])) {
	        			getCurrentRoom().getRoomNPC(parts[1]).talk();
	        		}
	        		break;
	        	}
	        case "give":
	        	if(parts.length<2) {
	        		print("Give to who and what?");
	        		break;
	        	}
	        	else if (parts.length<2) {
	        		print("Give "+parts[1]+" what?");
	        		break;
	        	}
	        	else {
	        		if (getCurrentRoom().getNPCs().containsKey(parts[1])) {
	        			NPC person = getCurrentRoom().getNPCs().get(parts[1]);
	        			for (item i : pInventory) {
	        				if (i.getName().equals(parts[2])) {
	        					person.give(i);
	        				}
	        			}
	        		}
	        		break;
	        	}
	        
	        default:
	            print("Unknown command. Try go north, take key, i, or exit.");
	            break;
	    }
	
	    print("");
	    print("Your current room is: " + currentRoom);
	    return true;
	}
	
	public static void move(String d) {
		int direction = 0;
		switch(d.toLowerCase()) {
		case "east":
			direction = 0;
			if (currentRoom.getExit(direction) == null) {
				print("You cannot go that way.");
			}
			else if (currentRoom.getExit(direction).getLocked() == true) {
				print("This room is locked. You have to find an item to get in!");
			}
			else {
				currentRoom = currentRoom.getExit(direction);
			}
			break;
		case "west":
			direction = 1;
			if (currentRoom.getExit(direction) == null) {
				print("You cannot go that way.");
			}
			else if (currentRoom.getExit(direction).getLocked() == true) {
				print("This room is locked. You have to find an item to get in!");
			}
			else {
				currentRoom = currentRoom.getExit(direction);
			}
			break;
		case "north":
			direction = 2;
			if (currentRoom.getExit(direction) == null) {
				print("You cannot go that way.");
			}	
			else if (currentRoom.getExit(direction).getLocked() == true) {
				print("This room is locked. You have to find an item to get in!");
			}
			else {
				currentRoom = currentRoom.getExit(direction);
			}
			break;
		case "south":
			direction = 3;
			if (currentRoom.getExit(direction) == null) {
				print("You cannot go that way.");
			}
			else if (currentRoom.getExit(direction).getLocked() == true) {
				print("This room is locked. You have to find an item to get in!");
			}
			else {
				currentRoom = currentRoom.getExit(direction);
			}
			break;
		case "up":
			direction = 4;
			if (currentRoom.getExit(direction) == null) {
				print("You cannot go that way.");
			}
			else if (currentRoom.getExit(direction).getLocked() == true) {
				print("This room is locked. You have to find an item to get in!");
			}
			else {
				currentRoom = currentRoom.getExit(direction);
			}
			break;
		case "down":
			direction = 5;
			if (currentRoom.getExit(direction) == null) {
				print("You cannot go that way.");
			}
			else if (currentRoom.getExit(direction).getLocked() == true) {
				print("This room is locked. You have to find an item to get in!");
			}
			else {
				currentRoom = currentRoom.getExit(direction);
			}
			break;
		default:
			print("ERROR. NOT A VALID DIRECTION!");
			break;
		}
	}
	
	public static void takeItem(String n) {
		item i = currentRoom.getRoomItem(n);
		if ((i != null && i.getName().equals(n)) && i.getheavy() == false) {
			pInventory.add(currentRoom.getRoomItem(n));
			print("You take the "+currentRoom.getRoomItem(n).getName()+" and carry it with you!");
			currentRoom.setRoomItem(n, null);
		}		
		else if ((i != null && i.getName().equals(n)) && i.getheavy() == true) {
			print("The "+n+" is too heavy to carry!");
		}
		else if (n.equals(null)){
			print("Take what?");
		}
		else if (i == null) {
			print("There is no "+n+" here.");
		}
	}
	
	public static void loadDesHash() {
		try {
			Scanner fileScan = new Scanner(new File("Room_Descriptions.txt"));
			while (fileScan.hasNextLine()) {
				String roomName = fileScan.nextLine();
				String roomDesc = "";
				String look = fileScan.nextLine();
				while (!look.equals("#")) {
					roomDesc += look;
					look = fileScan.nextLine();
				}
			roomDes.put(roomName, roomDesc);
			}
			fileScan.close();
		} catch(Exception ex) {
			ex.printStackTrace();
		}	
	}

	public static void setGuiOutput(Consumer<String> output) {
	    guiOutput = output;
	}
	
	public static room getCurrentRoom() {
	    return currentRoom;
	}
	
	public static void saveGame() {
		File saveFile = new File("save1.sav"); // name the file yourself
		try {
			saveFile.createNewFile();
			ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream(saveFile));
			outStream.writeObject(currentRoom);
			outStream.writeObject(Rooms);
			outStream.writeObject(pInventory);
			outStream.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // creates a new file	
	}
	
	public static void loadGame() {
		File saveFile = new File("save1.sav"); // name of save file
		try {
			ObjectInputStream inStream = new ObjectInputStream(new FileInputStream(saveFile));
			currentRoom = (room) inStream.readObject();
			Rooms = (ArrayList<room>) inStream.readObject();
			pInventory = (ArrayList<item>) inStream.readObject();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public static void addInventoryItem(item o) {
		pInventory.add(o);
	}
	
	
	public static void main(String[] args) {
	    loadDesHash();

	    SwingUtilities.invokeLater(() -> {
	        GUI game = new GUI();
	        game.setVisible(true);
	    });
	}

} // end of runExampleGame class
