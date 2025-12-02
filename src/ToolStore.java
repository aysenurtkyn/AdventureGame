import java.util.Scanner;

public class ToolStore extends NormalLog {

	public ToolStore(Player player) {
		super(player, "Mağaza");
	
	}
	
	Scanner scan=new Scanner(System.in);
	
	public boolean getLocation() {
		
	System.out.println("Para :" + player.getMoney());	
	System.out.println("1- Silahlar ");
	System.out.println("2- Zırhlar ");
	System.out.println("3- Çıkış ");
	int selTool=scan.nextInt();
	int selItemId;
	switch (selTool) {
	case 1: 
		selItemId=weaponMenu();
		buyWeapon(selItemId);
		
	break;
	
	case 2: 
		selItemId=armorMenu();
		buyArmor(selItemId);
	break;
	case 3: 
		System.out.println("Çıkış Yapılıyor! ");
	break;
		
	default:
		System.out.println("Geçersiz İşlem !");
	break;
	}
	

	return true;
	}
	
	public int armorMenu() {
		System.out.println("1-Hafif < Para : 15 - Hasar : 1 > ");
		System.out.println("2-Orta < Para : 25 - Hasar : 3 > ");
		System.out.println("3-Ağır < Para : 40 - Hasar : 5 > ");
		System.out.println("4-Çıkış ");
		System.out.println("Zırh Seçiniz : ");
		int selArmorId=scan.nextInt();
		
		while(selArmorId < 1 || selArmorId > 4 ) {
			System.out.println("Lütfen geçerli bir seçim yapınız !");
			selArmorId=scan.nextInt();
		}
		
		return selArmorId;
	
	}
	
	public void buyArmor(int ItemId) {
		int avoid=0, price=0;
		String aName=null;
		
		switch (ItemId) {
		case 1: 
			aName="Hafif Zırh";
			avoid=1;
			price=15;
			
		break;
			
        case 2: 
        	aName="Orta Zırh";
			avoid=3;
			price=25;
			
        break;
        case 3: 
        	aName="Ağır Zırh";
			avoid=5;
			price=40;
			
		break;
        case 4: 
        	System.out.println("Çıkış Yapıldı ");
			
		break;
			
		default:
		System.out.println("Geçersiz işlem !");
		break;
		
		}
		
		if(price > 0) {
			if(player.getMoney() >= price) {
				player.getInv().setArmor(avoid);
				player.getInv().setaName(aName);
				player.setMoney(player.getMoney() - price);
				
				System.out.println(aName + " satın aldınız , Engellenen hasar = " + player.getInv().getArmor());
				
				System.out.println("Kalan para = " + player.getMoney());
			}else {
				System.out.println("Paranız Yetersiz !");
			}
		}
		
	}
	
	public void buyWeapon(int ItemId) {
		int damage = 0,price = 0;
		String wName=null;
		
		switch (ItemId) {
		case 1: {
			wName="Tabanca";
			damage=2;
			price=25;
			
		break;
			
		}
        case 2: {
        	wName="Kılıç";
			damage=3;
			price=6;
			
        break;
			
		}
        case 3: {
        	wName="Tüfek";
			damage=7;
			price=45;
			
		break;
			
		} case 4: 
        	System.out.println("Çıkış Yapıldı ");
			
		break;
		
		default:
		System.out.println("Geçersiz işlem !");
		break;
		
		}
		
		if(price > 0) {
			if(player.getMoney() > price) {
				player.getInv().setDamage(damage);
				player.getInv().setwName(wName);
				player.setMoney(player.getMoney() - price);
				
				System.out.println(wName + " satın aldınız , Önceki hasar = " + player.getDamage() + " Yeni hasar = " + 
				player.getTotalDamage());
				
				System.out.println("Kalan para = " + player.getMoney());
			}else {
				System.out.println("Paranız Yetersiz !");
			}
		}
		
		
		
	}
	
	public int weaponMenu() {
		System.out.println("1-Tabanca < Para : 25 - Hasar : 2 > ");
		System.out.println("2-Kılıç < Para : 6 - Hasar : 3 > ");
		System.out.println("3-Tüfek < Para : 45 - Hasar : 7 > ");
		System.out.println("4-Çıkış ");
		System.out.println("Silah Seçiniz : ");
		int selWeaponId=scan.nextInt();
		
		while(selWeaponId < 1 || selWeaponId > 4 ) {
			System.out.println("Lütfen geçerli bir seçim yapınız !");
			selWeaponId=scan.nextInt();
		}
		
		return selWeaponId;
		
	}
	

}
