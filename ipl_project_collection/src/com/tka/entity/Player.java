package com.tka.entity;

public class Player {
	
	private String name;
	private String team;
	private int age;
	private int jerseyNo;
	private String role;
	private String country;
	private int matchPlayed;
	private int runs;
	private int wickets;

	public Player() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Player(String name, String team, int age, int jerseyNo, String role, String country, int matchPlayed,
			int runs, int wickets) {
		super();
		this.name = name;
		this.team = team;
		this.age = age;
		this.jerseyNo = jerseyNo;
		this.role = role;
		this.country = country;
		this.matchPlayed = matchPlayed;
		this.runs = runs;
		this.wickets = wickets;
	}

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getTeam() {
		return team;
	}


	public void setTeam(String team) {
		this.team = team;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public int getJerseyNo() {
		return jerseyNo;
	}


	public void setJerseyNo(int jerseyNo) {
		this.jerseyNo = jerseyNo;
	}


	public String getRole() {
		return role;
	}


	public void setRole(String role) {
		this.role = role;
	}


	public String getCountry() {
		return country;
	}


	public void setCountry(String country) {
		this.country = country;
	}


	public int getMatchPlayed() {
		return matchPlayed;
	}


	public void setMatchPlayed(int matchPlayed) {
		this.matchPlayed = matchPlayed;
	}


	public int getRuns() {
		return runs;
	}


	public void setRuns(int runs) {
		this.runs = runs;
	}


	public int getWickets() {
		return wickets;
	}


	public void setWickets(int wickets) {
		this.wickets = wickets;
	}


	@Override
	public String toString() {
		return "Player [name=" + name + ", team=" + team + ", jerseyNo=" + jerseyNo + "]";
	}
	
	
	
	
}
