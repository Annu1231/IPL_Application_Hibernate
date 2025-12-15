package com.ipl.dec_13.dao;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import com.ipl.dec_13.dto.HBConnector;
import com.ipl.dec_13.models.Player;


public class PlayerDao {

	public void insertPlayer(Player p) {
		
		Session ssn = HBConnector.getSessionFactory().openSession();
		ssn.save(p);
		ssn.beginTransaction().commit();
		System.out.println("Player Added Successfully......");
		ssn.close();
		
	}

	public void updatePlayer(Player p) {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		Player player = ssn.get(Player.class, p.getId());
		
		if(player.getId()==p.getId())
		{
			ssn.clear();
			ssn.update(p);
			ssn.beginTransaction().commit();
			System.out.println("Player Updated Successfully...");
		}
		else
		{
			System.out.println("Player Does Not Exist....");
		}
		
		
	}

	public void deletePlayer(int id) {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		Player player = ssn.get(Player.class, id);
		
		if(player.getId()==id)
		{
			ssn.delete(player);
			ssn.beginTransaction().commit();
			System.out.println("Delete Player Successfully....");
		}
		else
		{
			System.out.println("Player Not Exist...");
		}
	}

	public List<Player> getAllPlayers() {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		 List<Player> playerList = ssn.createQuery("From Player").list();
		 
		return playerList;
	}

	public List<Player> getPlayersByNamePattern(String pattern) {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		String hql = "From Player Where name like :pattern";
		List<Player> playerList = ssn.createQuery(hql , Player.class).setParameter("pattern", pattern+"%").list();
		
		return playerList;
	}

	public List<Player> getAllPlayerByScoreGreater(int score) {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		String hql = "From Player Where score > :score";
		List<Player> playerList = ssn.createQuery(hql , Player.class).setParameter("score", score).list();
		return playerList;
	}

	public List<Player> getAllPlayerByWicketsRange(int low, int high) {
		
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		List<Player> playerList = ssn
		        .createQuery("FROM Player WHERE wickets BETWEEN :low AND :high", Player.class)
		        .setParameter("low", low)
		        .setParameter("high", high)
		        .list();

		
		return playerList;
	}

	public List<Player> getPlayerMaxNoOfCatches() {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		String hql = "From Player Order By catches DESC";
		List<Player> playerList = ssn.createQuery(hql , Player.class).setMaxResults(1).list();
		return playerList;
	}

	public List<Player> getPlayerListSortedByScore() {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		String hql = "From Player Order By score ASC";
		List<Player> playerList = ssn.createQuery(hql , Player.class).list();
		return playerList;
	}

	public List<Player> getPlayerListSortedByWickets() {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		String hql = "From Player Order By wickets ASC";
		List<Player> playerList = ssn.createQuery(hql , Player.class).list();
		return playerList;
	}

	public List<Player> getPlayerListSortedByInningPlayed() {
		Session ssn = HBConnector.getSessionFactory().openSession();
		
		String hql = "From Player Order By innningPlayed ASC";
		List<Player> playerList = ssn.createQuery(hql , Player.class).list();
		return playerList;
	}

}
