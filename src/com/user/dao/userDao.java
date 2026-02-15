package com.user.dao;
import java.sql.Connection;

import com.user.dao.entity.User;
import com.user.util.Util;
import java.sql.Statement;

public class userDao {
	Connection con= Util.createConnection();

	public void saveUser(User user) {
		try {
	
		Statement st=con.createStatement();
		
		st.execute(" intser into employee values(?,?,?)");
	}catch(Exception a) {
		a.getStackTrace();
		
		
	}
	}
}
