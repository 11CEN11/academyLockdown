

public class goldCoin extends item {
	
	private boolean exchangedCoin;
	
	public goldCoin() {
		super("tool", false);
		exchangedCoin = false;
	}
	
	
	@Override
	public void use() {
		if (runGame.getCurrentRoom().getRoomName().equals("goldstorage")) {
			if (exchangedCoin) {
				runGame.print("You already exchanged the gold coin!");
			} else {
				runGame.getCurrentRoom().getExit(0)
			}
		
		}
	}
	
}
