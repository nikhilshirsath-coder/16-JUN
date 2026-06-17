package com.tka.service;

import java.util.List;

import com.tka.dao.IPLDao;
import com.tka.dao_array.IPLDaoArray;
import com.tka.entity.Player;

public class IPLService {
	
	private List<Player> ipl_db=null;
	private IPLDao ipldao=null;
	
	public List<Player> getAllPlayer() {
		
		ipldao=new IPLDao();
		ipl_db=ipldao.getAllPlayer();
		
		return ipl_db;
	}
	
	
	private Player[] ipl_db_arr=null;
	private IPLDaoArray ipldaoarray=null;
	
	public Player[] getAllPlayerArray() {
		
		ipldaoarray=new IPLDaoArray();
		ipl_db_arr=new Player[11];
		ipl_db_arr=ipldaoarray.getAllPlayerArray();
		
		return ipl_db_arr;
	}
}
