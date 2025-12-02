
public abstract class NormalLog extends Location{

	public NormalLog(Player player, String name) {
		super(player);
		this.name=name;
		
	}
	
	public boolean getLocation() {
		return true;
	}

}
