package com.actiontracker;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Registration {

	@PostMapping("/register")
	public String register(
		@RequestParam("username") String username,
		@RequestParam("password") String password) throws Exception{

			String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";
			try (Connection conn = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/AIT",
				"root",
				"rootroot1")){

					try(PreparedStatement ps = conn.prepareStatement(sql)){
						ps.setString(1,  username);
						ps.setString(2,  password);

						ps.executeUpdate();

						

					}
									
		}
		return "redirect:/login-new.html";
	}	
}

