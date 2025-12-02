import java.util.Scanner;

import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.UpperCase;


public abstract class BattleLoc extends Location {

	protected Obstacle obstacle;

	Scanner scan=new Scanner(System.in);
	
	
	public BattleLoc(Player player, String name , Obstacle obstacle,String award) {
		super(player);
		this.name=name;
		this.obstacle=obstacle;
		this.award =award;
		
				
		
	}
	
	public boolean getLocation() {
	int obsCount= obstacle.ObstacleCount();
	System.out.println("Şu an " + this.getName() + " dasınız ");
	System.out.println("Dikkatli Ol! Burda " + obsCount + " tane " + obstacle.getName() + " var !");
	if( obsCount > 0) {
		
		System.out.println("<S>avaş yada <K>aç");
	    String selCase=scan.next();	
	    selCase=selCase.toUpperCase();
	    
	    if(selCase.equals("S")) {
	    	if(combat(obsCount)) {
	    		System.out.println(this.getName() + " bölgesindeki tüm " + obstacle.getName() + "ler temizlendi !");
	    		if(this.award.equals("Food") && player.getInv().isFood() == false ) {
	    			System.out.println( "Tebrikler " +  this.award + " Kazandınız ! ");
	    			player.getInv().setFood(true);
	    		}
	    		else if(this.award.equals("Water") && player.getInv().isWater() == false ) {
	    			System.out.println( "Tebrikler " +  this.award + " Kazandınız ! ");
	    			player.getInv().setWater(true);
	    		}
	    		else if(this.award.equals("FireWood") && player.getInv().isFireWood() == false ) {
	    			System.out.println( "Tebrikler " +  this.award + " Kazandınız ! ");
	    			player.getInv().setFireWood(true);
	    		}
	    		return true;
	    	}
	    	else {
	    		if(player.getHealthy() < 0) {
	    			System.out.println("Öldünüz !");
		    		return false;
	    		}
	    		
	    	}
	    	
	    }else {
	    	return true;
	    	
	    }
	}

	
	
	  return true;
	}

	
	public boolean combat(int obsCount) {
		while(obsCount > 0){
			int defObsHealth=obstacle.getHealth();
			playerState();
			enemyState();
			while( player.getHealthy() > 0 && obstacle.getHealth() > 0 && obsCount > 0) {
				System.out.println("<V>ur yada <K>aç");
				String selCase=scan.next();
				selCase=selCase.toUpperCase();
				
			  if(selCase.equals("V")) {
				  System.out.println(obstacle.getName() + " 'e vurdunuz ! ");
				  obstacle.setHealth(obstacle.getHealth() - player.getTotalDamage());
				  afterHit();
				  
				  if(obstacle.getHealth() > 0 ) {
					  System.out.println(obstacle.getName() + " size vurdu ! ");
					  player.setHealthy(player.getHealthy() - (obstacle.getDamage()-( player.getInv().getArmor())));
					  afterHit();
				  }
				  
			  }
			  else {
			  return false;
			 
			  }
			  
			  if(obstacle.getHealth() <= 0 && player.getHealthy() > 0 ) {
				  obsCount--;
				  System.out.println(this.getName() + " bölgesindeki " + obstacle.getName() + " öldürüldü !");
				  System.out.println(obsCount + " "+ obstacle.getName() +  " kaldı !");
				  player.setMoney(player.getMoney() + obstacle.getAward());
				  System.out.println("Güncel paranız = " + player.getMoney());
				  obstacle.setHealth(defObsHealth);
			  }
			  
			  
			}
			
			
		}
		
		return true;
	}
	
	public void afterHit() {
		System.out.println("Sizin canınız = " + player.getHealthy());
		 System.out.println(obstacle.getName() + " 'ın canı = " + obstacle.getHealth() );	
	}
	
	public void playerState() {
		System.out.println("Oyuncu değerleri \n**********************");
		System.out.println("Can = " + player.getHealthy());
		System.out.println("Hasar = " + player.getTotalDamage());
		System.out.println("Para = " + player.getMoney());
		
		if(player.getInv().getDamage() > 0) {
			System.out.println("Silah = " + player.getInv().getwName());
		}
		if(player.getInv().getArmor() > 0) {
			System.out.println("Silah = " + player.getInv().getaName());
		}
	}
	
	public void enemyState() {
		System.out.println(obstacle.getName() + " değerleri \n****************************");
		System.out.println("Can = " + obstacle.getHealth());
		System.out.println("Hasar = " + obstacle.getDamage());
		System.out.println("Ödül = " + obstacle.getAward());
	}
	
	
	
	
	


}
