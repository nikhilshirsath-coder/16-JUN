package com.tka.dao_array;

import java.util.Scanner;

import com.tka.entity.Player;

public class IPLDaoArray {
	
	Scanner sc=new Scanner(System.in);
	private Player[] player=null;
	
	public Player[] getAllPlayerArray() {
		
		player=new Player[11];
		
		player[0] = new Player("Shubman Gill", "GT", 26, 77, "Batsman", "India", 180, 7200, 0);
		player[1] = new Player("Sai Sudharsan", "GT", 24, 66, "Batsman", "India", 90, 3100, 0);
		player[2] = new Player("Jos Buttler", "GT", 35, 63, "Wicketkeeper-Batsman", "England", 420, 13000, 0);
		player[3] = new Player("Shahrukh Khan", "GT", 30, 21, "All-Rounder", "India", 110, 2100, 12);
		player[4] = new Player("Rahul Tewatia", "GT", 33, 9, "All-Rounder", "India", 190, 3200, 70);
		player[5] = new Player("Washington Sundar", "GT", 27, 5, "All-Rounder", "India", 170, 1800, 170);
		player[6] = new Player("Rashid Khan", "GT", 27, 19, "Bowler", "Afghanistan", 350, 1700, 650);
		player[7] = new Player("Mohammed Siraj", "GT", 32, 73, "Bowler", "India", 240, 250, 380);
		player[8] = new Player("Prasidh Krishna", "GT", 30, 24, "Bowler", "India", 120, 100, 180);
		player[9] = new Player("Sai Kishore", "GT", 29, 44, "Bowler", "India", 80, 90, 110);
		player[10] = new Player("Gerald Coetzee", "GT", 26, 62, "Bowler", "South Africa", 70, 80, 120);
		
		return player;
	}
}
