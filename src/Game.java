import java.util.Scanner;

public class Game {
 Player player;
 Location location;
 
Scanner scan =new Scanner(System.in);
 
 public void login() {
	 System.out.println("Macera oyununa hoşgeldiniz!");
	 System.out.println("Lütfen adınız giriniz :");

	// String playerName=scan.nextLine();
	 this.player=new Player( "a");
	 player.SelectCha();
	 
	 
	  }

 
 public void start() {
	 
	 while(true) {
		 
		 System.out.println(" ");
		 System.out.println("*******************************************");
		 System.out.println("Oyuna başlamak için bir yer seçiniz ");
		 System.out.println("1-Güvenli Ev --> Size ait güvenli mekan , düşman yok .");
		 System.out.println("2-Mağara --> Karşınıza belki zombi çıkabilir !");
		 System.out.println("3-Orman -->  Karşınıza belki vampir çıkabilir !");
		 System.out.println("4-Nehir -->  Karşınıza belki ayı çıkabilir !");
		 System.out.println("5-Mağaza --> Silah veya zırh alabilirsiniz !");
		 System.out.println("Gitmek istediğiniz yer : ");
		 int selectLog=scan.nextInt();
		 
		 while(selectLog < 1 || selectLog > 5) {
			 System.out.println("Lütfen geçerli bir yer seçiniz !");
			 selectLog=scan.nextInt();
			 
		 }
		 
		 switch(selectLog) {
		 case 1:
			location=new SafeHouse(player);
			 break;
		 case 2:
			 location = new Cave(player);
			 break;
		 case 3:
			 location = new Forest(player);
			 break;
		 case 4:
			 location = new River(player);
			 break;
			 
		 case 5:
				location=new ToolStore(player);
				 break; 
			 
		 default:
			 location=new SafeHouse(player);
			 break;
		 
		 }
		 if(location.getClass().getName().equals("SafeHouse")) {
			 if(player.getInv().isFireWood() && player.getInv().isFood() && player.getInv().isWater()) {
				 System.out.println("TEBRİKLER ! OYUNU KAZANDINIZ :)");
			 break;
			 }
		 }
		 
		 if( ! location.getLocation()) {
			 System.out.println("Oyun Bitti !");
			 break;
		 }
		
			 
		 
	 }
	
	 
	 
 
 }
 
 
 
 

}
