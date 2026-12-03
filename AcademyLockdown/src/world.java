

public class world {
	public static room buildWorld() {
		room adventurerCenter = new room("Adventurer Center", false);
		room wizardTower = new room("Wizard Tower", false);
		room cafe = new room("Cafe", false);
		room theAcademy = new room("The Academy", false);
		room goldStorage = new room("Gold Storage", false);
		room forest = new room("Forrest", false);
		room cityCenterNorth = new room("City Center North", "A large center in the north courtyard in the kingdom acting as the convergence of many different shops and sites.");
		room cityCenterSouth = new room("City Center South", "A large center in the south courtyard in the kingdom acting as the convergence of many different shops and sites.");
		item woodenWand = new item("Wooden Wand", false);
		item amulet = new item("Amulet", false);
		item beer = new item("Beer", false);
		item goldcoin = new item("Gold Coin", false);
		item hotbread = new hotbread();
		item dragonscale = new dragonscale();
		
		cityCenterSouth.addExit(wizardTower, 1);
		cityCenterSouth.addExit(cafe, 0);
		cityCenterSouth.addExit(theAcademy, 3);
		cityCenterSouth.addExit(cityCenterNorth, 2);
		cityCenterSouth.setRoomItem("goldcoin", goldcoin);
		
		cityCenterNorth.addExit(goldStorage, 0);
		cityCenterNorth.addExit(forest, 1);
		cityCenterNorth.addExit(adventurerCenter, 2);
		cityCenterNorth.addExit(cityCenterSouth, 3);
		
		adventurerCenter.addExit(cityCenterNorth, 3);
		adventurerCenter.setRoomItem("beer", beer);
		
		forest.addExit(cityCenterNorth, 0);
		
		goldStorage.addExit(cityCenterNorth, 1);
		
		cafe.addExit(cityCenterSouth, 1);
		cafe.setRoomItem("amulet", amulet);
		
		wizardTower.addExit(cityCenterSouth, 0);
		wizardTower.setRoomItem("woodenwand", woodenWand);
		
		theAcademy.addExit(cityCenterSouth, 2);
		
		return adventurerCenter;
	}
	
}
