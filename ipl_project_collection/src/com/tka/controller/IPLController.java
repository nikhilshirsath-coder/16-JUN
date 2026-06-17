package com.tka.controller;

import java.util.List;

import com.tka.entity.Player;
import com.tka.service.IPLService;

public class IPLController {
	public static void main(String[] args) {
		
		IPLService iplservice=new IPLService();
		List<Player> allPlayer = iplservice.getAllPlayer();
		
		allPlayer.forEach(p-> System.out.println(p.getName()));
		System.out.println();
		
		Player[] player=iplservice.getAllPlayerArray();
		
		for(Player p : player) {
			
			System.out.println(p.getName());
		}
	}
}
