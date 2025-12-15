package com.ipl.dec_13.models;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table (name="player")
public class Player {

	@Id
	private int id;
	private String name;
	private String teamName;
	private int innningPlayed;
	private int catches;
	private int score;
	private int wickets;
	
	public Player() {
	
	}
	public Player(int id, String name,String teamName, int innningPlayed, int catches, int score, int wickets) {
		super();
		this.id = id;
		this.name = name;
		this.teamName= teamName;
		this.innningPlayed = innningPlayed;
		this.catches = catches;
		this.score = score;
		this.wickets = wickets;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTeamName() {
		return teamName;
	}
	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}
	public int getInnningPlayed() {
		return innningPlayed;
	}
	public void setInnningPlayed(int innningPlayed) {
		this.innningPlayed = innningPlayed;
	}
	public int getCatches() {
		return catches;
	}
	public void setCatches(int catches) {
		this.catches = catches;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public int getWickets() {
		return wickets;
	}
	public void setWickets(int wickets) {
		this.wickets = wickets;
	}
	@Override
	public String toString() {
		return "Player [id=" + id + ", name=" + name + ", teamName=" + teamName + ", innningPlayed=" + innningPlayed
				+ ", catches=" + catches + ", score=" + score + ", wickets=" + wickets + "]";
	}

	
}
