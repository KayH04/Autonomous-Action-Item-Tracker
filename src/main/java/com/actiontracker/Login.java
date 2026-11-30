package com.actiontracker;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class Login{

	@PostMapping("/login")
	public String login(
	@RequestParam("username") String username,
	@RequestParam("password") String password,
	HttpServletRequest request){
	
		System.out.println("Username received: " + username);
		
		try (Connection conn = DriverManager.getConnection(
			"jdbc:mysql://localhost:3306/AIT",
			"root",
			"rootroot1")){
			 String sql = "SELECT * FROM users WHERE username =? AND password_hash =?";
		
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1,  username);
		ps.setString(2,  password);
		
		
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
				HttpSession session = request.getSession();
                session.setAttribute("currentUser", username);
				System.out.println(session.getAttribute("currentUser"));
				System.out.println("Login successful");
                return "redirect:/home.html";
            } else {
                System.out.println("Invalid credentials");
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
        return "redirect:/login-new.html";
    }

    return "redirect:/login-new.html";
    }
}


