

public class world {
	public static room buildWorld() {
		room adventurerCenter = new room("adventurercenter", false);
		room wizardTower = new room("wizardtower", false);
		room cafe = new room("cafe", false);
		room theAcademy = new room("theacademy", false);
		room goldStorage = new room("goldstorage", false);
		room forest = new room("Forrest", false);
		room cityCenterNorth = new room("citycenternorth", false);
		room cityCenterSouth = new room("citycentersouth", false);
		item woodenWand = new item("woodenwand", false);
		item amulet = new item("amulet", false);
		item beer = new item("beer", false);
		item goldcoin = new goldCoin();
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
