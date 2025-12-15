package com.ipl.dec_13.controller;

import java.util.List;
import java.util.Scanner;

import com.ipl.dec_13.models.Player;
import com.ipl.dec_13.service.PlayerService;

public class PlayerController {
	
	Scanner sc = new Scanner(System.in);
	
	PlayerService playerService;
	

	public PlayerController() {
		playerService = new PlayerService();
	}


	public void addPlayer() {
		System.out.println("Enter Player Id: ");
		int id = sc.nextInt();
		System.out.println("Enter Player Name: ");
		String name= sc.next();
		System.out.println("Enter Team Name: ");
		String teamName= sc.next();
		System.out.println("Enter Player Innings Played: ");
		int inning = sc.nextInt();
		System.out.println("Enter Player Catches: ");
		int catchs = sc.nextInt();
		System.out.println("Enter Player Score: ");
		int score = sc.nextInt();
		System.out.println("Enter Player Wickets: ");
		int wickets = sc.nextInt();
		Player p = new Player(id, name, teamName, inning, catchs, score, wickets);
		playerService.addPlayer(p);
	}


	public void updatePlayer() {
		System.out.println("Enter Player Id: ");
		int id = sc.nextInt();
		System.out.println("Enter Player Name: ");
		String name= sc.next();
		System.out.println("Enter New Team Name: ");
		String teamName= sc.next();
		System.out.println("Enter Player New Innings Played: ");
		int inning = sc.nextInt();
		System.out.println("Enter Player New Catches: ");
		int catchs = sc.nextInt();
		System.out.println("Enter Player New Score: ");
		int score = sc.nextInt();
		System.out.println("Enter Player New Wickets: ");
		int wickets = sc.nextInt();
		Player p = new Player(id, name, teamName, inning, catchs, score, wickets);
		playerService.update(p);
	}


	public void deletePlayer() {
		System.out.println("Enter Player Id: ");
		int id = sc.nextInt();
		
		playerService.deletePlayer(id);
	}


	public void getPlayerById() {
		System.out.println("Enter Player Id");
		int id = sc.nextInt();
		List<Player> pList = playerService.getPlayerById(id);
		pList.forEach(System.out::println);
	}


	public void getAllPlayers() {
		List<Player> playerList = playerService.getAllPlayers();
		playerList.forEach(System.out::println);
	}


	public void getPlayersByName() {
		System.out.println("Enter Player Name: ");
		String name = sc.next();
		List<Player> playerList = playerService.getPlayersByName(name);
		
	}


	public void getPlayersByNamePattern() {
		System.out.println("Enter Pattern: ");
		String pattern = sc.next();
		List<Player> playerList = playerService.getPlayersByNamePattern(pattern);
		playerList.forEach(System.out::println);
	}


	public void getAllPlayerByScoreGreater() {
		System.out.println("Enter a Score: ");
		int score = sc.nextInt();
		List<Player> playerList = playerService.getAllPlayerByScoreGreater(score);
		playerList.forEach(System.out::println);
	}


	public void getAllPlayerByWicketsRange() {
		
		System.out.println("Enter a Low Wickets: ");
		int low = sc.nextInt();
		System.out.println("Enter a High Wickets: ");
		int high = sc.nextInt();
		List<Player> playerList = playerService.getAllPlayerByWicketsRange(low , high);
		playerList.forEach(System.out::println);
		
	}


	public void getPlayerMaxNoOfCatches() {
		List<Player> playerList = playerService.getPlayerMaxNoOfCatches();
		playerList.forEach(System.out::println);
	}


	public void getPlayerListSortedByScore() {
		List<Player> playerList = playerService.getPlayerListSortedByScore();
		playerList.forEach(System.out::println);
		
	}


	public void getPlayerListSortedByWickets() {
		List<Player> playerList = playerService.getPlayerListSortedByWickets();
		playerList.forEach(System.out::println);
		
	}


	public void getPlayerListSortedByInningPlayed() {
		List<Player> playerList = playerService.getPlayerListSortedByInningPlayed();
		playerList.forEach(System.out::println);
		
	}


//	public void getAllPlayerByCounmNames() {
//		System.out.println("");
//		
//	}

}
