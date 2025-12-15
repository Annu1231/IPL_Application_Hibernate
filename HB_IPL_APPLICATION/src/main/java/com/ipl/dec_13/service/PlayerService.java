package com.ipl.dec_13.service;

import java.util.ArrayList;
import java.util.List;

import com.ipl.dec_13.dao.PlayerDao;
import com.ipl.dec_13.models.Player;

public class PlayerService {

	PlayerDao playerDao;
	
	public PlayerService() {
		playerDao = new PlayerDao();
	}

	public void addPlayer(Player p) {
		
		playerDao.insertPlayer(p);
		
	}

	public void update(Player p) {
	
		playerDao.updatePlayer(p);
		
	}

	public void deletePlayer(int id) {
		playerDao.deletePlayer(id);
		
	}

	public List<Player> getPlayerById(int id) {
		
		List<Player> pList = playerDao.getAllPlayers();
		List<Player> playerList = new ArrayList<Player>();
		
		for (Player player : pList) {
			if(player.getId()==id)
			{
				playerList.add(player);
			}
			
		}
		return playerList;  
	}

	public List<Player> getAllPlayers() {
		List<Player> pList = playerDao.getAllPlayers();
		return pList;
	}

	public List<Player> getPlayersByName(String name) {
		List<Player> playerList = playerDao.getAllPlayers();
		List<Player> playerListByName = new ArrayList<Player>();
		for (Player player : playerList) {
			if(player.getName().equalsIgnoreCase(name))
			{
				playerListByName.add(player);
			}
			
		}
		return playerListByName;
	}

	public List<Player> getPlayersByNamePattern(String pattern) {
		List<Player> playerList = playerDao.getPlayersByNamePattern(pattern);
		return playerList;
	}

	public List<Player> getAllPlayerByScoreGreater(int score) {
		List<Player> playerList = playerDao.getAllPlayerByScoreGreater(score);
		return playerList;
	}

	public List<Player> getAllPlayerByWicketsRange(int low, int high) {
		List<Player> playerList = playerDao.getAllPlayerByWicketsRange(low, high);
		return playerList;
	}

	public List<Player> getPlayerMaxNoOfCatches() {
		List<Player> playerList = playerDao.getPlayerMaxNoOfCatches();
		return playerList;
	}

	public List<Player> getPlayerListSortedByScore() {
		List<Player> playerList = playerDao.getPlayerListSortedByScore();
		return playerList;
	}

	public List<Player> getPlayerListSortedByWickets() {
		List<Player> playerList = playerDao.getPlayerListSortedByWickets();
		return playerList;
	}

	public List<Player> getPlayerListSortedByInningPlayed() {
		List<Player> playerList = playerDao.getPlayerListSortedByInningPlayed();
		return playerList;
	}

}
