package com.ipl.dec_13;

import java.util.Scanner;

import com.ipl.dec_13.controller.PlayerController;

public class IPL_Main {

	public static void main(String[] args) throws InterruptedException {
		
		Scanner sc = new Scanner(System.in);
		PlayerController pc = new PlayerController();
		System.out.println("---------------------- Welcome to IPL ---------------\n");
		while(true)
		{
			System.out.println("-----------Main Menu-------------");
			System.out.println("1.  Add Player: ");
			System.out.println("2.  Update Player: ");
			System.out.println("3.  Delete Player: ");
			System.out.println("4.  Get Player By Id: ");
			System.out.println("5.  Get All Players: ");
			System.out.println("6.  Get All Players By Name: ");
			System.out.println("7.  Get All Player By Name Pattern ");
			System.out.println("8.  Get All Player By Score Greater ");
			System.out.println("9.  Get All Player By Wickeys Range ");
			System.out.println("10. Get Player Max Number Of Catches ");
			System.out.println("11. Get All Player Only Column Names ");
			System.out.println("12. Get All Player Sorted By Score ");
			System.out.println("13. Get All Player Sorted By Wickets ");
			System.out.println("14. Get All Player Sorted By Inning Played ");
			System.out.println("15. Exit ");
			
			int choice = sc.nextInt();
			
			
			switch (choice) {
			
			case 1: pc.addPlayer();
				    Thread.sleep(2000);
				    System.out.println();
				break;
			case 2: pc.updatePlayer();
					Thread.sleep(2000);
					System.out.println();
				break;
				
			case 3: pc.deletePlayer();
					Thread.sleep(2000);
					System.out.println();
				break;
				
			case 4: pc.getPlayerById();
					Thread.sleep(2000);
					System.out.println();
				break;
				
			case 5: pc.getAllPlayers();
					Thread.sleep(2000);
					System.out.println();
				break;
				
			case 6: pc.getPlayersByName();
					Thread.sleep(2000);
					System.out.println();
				break;
				
			case 7: pc.getPlayersByNamePattern();
					Thread.sleep(2000);
					System.out.println();
				break;
			case 8: pc.getAllPlayerByScoreGreater();
					Thread.sleep(2000);
					System.out.println();
				break;
				
			case 9: pc.getAllPlayerByWicketsRange();
					Thread.sleep(2000);
					System.out.println();
				break;
				
			case 10: pc.getPlayerMaxNoOfCatches();
					Thread.sleep(2000);
					System.out.println();
			    break;
			    
		    case 11:// pc.getAllPlayerByCounmNames();
		    		Thread.sleep(2000);
		    		System.out.println();
		    	break;
		    	
		    case 12: pc.getPlayerListSortedByScore();
		    		Thread.sleep(2000);
		    		System.out.println();
		   		break;
		   		
		    case 13: pc.getPlayerListSortedByWickets();
		    		Thread.sleep(2000);
		    		System.out.println();
			    break;
			    
		    case 14: pc.getPlayerListSortedByInningPlayed();
		    		Thread.sleep(2000);
		    		System.out.println();
		        break;

		    case 15: System.out.println("Exit.....");
		    	     System.exit(0);
    			break;
    			
			default:System.out.println("Invalid Choice....");
				break;
			}
		}
	}
}
