package com.tka.dao;

import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;

public class IPLDao {
	
	private List<Player> ipl_db;
	
	public List<Player> getAllPlayer() {
		
		ipl_db=new ArrayList<>();
		
		ipl_db.add(new Player("Virat Kohli", "RCB", 37, 18, "Batsman", "England", 560, 27000, 8));

		ipl_db.add(new Player("Phil Salt", "RCB", 29, 61, "Wicketkeeper-Batsman", "England", 210, 6500, 0));

		ipl_db.add(new Player("Devdutt Padikkal", "RCB", 26, 19, "Batsman", "India", 110, 3200, 0));

		ipl_db.add(new Player("Rajat Patidar", "RCB", 33, 97, "Batsman", "India", 140, 4700, 5));

		ipl_db.add(new Player("Jitesh Sharma", "RCB", 32, 99, "Wicketkeeper-Batsman", "India", 120, 2500, 0));

		ipl_db.add(new Player("Tim David", "RCB", 30, 85, "All-Rounder", "Australia", 180, 3800, 25));

		ipl_db.add(new Player("Krunal Pandya", "RCB", 35, 24, "All-Rounder", "India", 260, 3800, 210));

		ipl_db.add(new Player("Bhuvneshwar Kumar", "RCB", 36, 15, "Bowler", "India", 340, 450, 420));

		ipl_db.add(new Player("Josh Hazlewood", "RCB", 35, 38, "Bowler", "Australia", 240, 250, 350));

		ipl_db.add(new Player("Yash Dayal", "RCB", 28, 133, "Bowler", "India", 85, 120, 105));

		ipl_db.add(new Player("Suyash Sharma", "RCB", 23, 33, "Bowler", "India", 45, 35, 55));
		
		return ipl_db;
	}
}