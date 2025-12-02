
public class SafeHouse extends NormalLog {

	public SafeHouse(Player player) {
		super(player, "Güveli Ev");
		
	}

	public boolean getLocation() {
		player.setHealthy(player.getrHealthy());
		System.out.println("İyileştiniz ...");
		System.out.println("Şu anda Güvenli Evdesiniz ");
	
		return true;
	}
}
