package com.actiontracker;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Login{

	@PostMapping("/login")
	public String login(
	@RequestParam("username") String username,
	@RequestParam("password") String password){
	
		
		try (Connection conn = DriverManager.getConnection(
			"jdbc:mysql://localhost:3306/AIT",
			"root",
			"rootroot1")){
			 String sql = "SELECT * FROM users WHERE username =? AND password_hash =?";
		
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1,  username);
		ps.setString(2,  password);
		
		try(ResultSet rs = ps.executeQuery()){
		if (rs.next()) {
			return "redirect:/home.html";
				}
	
			}
									
		} catch (Exception e){
			e.printStackTrace();
			return "redirect:/login.html";
		}
		return "redirect:/login.html";
	}
}	
