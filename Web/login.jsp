<html>
    <head>
    <style>
        .panel {
         border: 1px solid #285ba9;
         border-radius: 8px;
         padding: 20px;              
         background-color: #285ba9;
         color: #000000;
         font-family: Arial, sans-serif;
       }
       .body{
        font-family: Arial, sans-serif;
        color: #000000;
       }
     </style>
     </head>

<body>
   <h1 align="center">Action Item Tracker</h1>
   
   <div class="panel">
   <h3><center>Please Login</center></h3>
   
  <form action="login.jsp" method="get">
    <label>Username</label>
    <input type="text" name="username" required>

    <label>Password</label>
    <input type="password" name="password" required>

    <button type="submit">Login</button>
  </form>
  
   </div>
   <p align="center">
     Don't have an account?
     <a href="register.jsp">Register</a>
   </p>
   
   <script>
     function checkLogin(){
         var username = document.getElementById("username").value;
         var password = document.getElementById("password").value;
   
   
         if(username == "admin" && password == "1234"){
           window.location = "home.jsp";
           return false;
         }else {
           print("Invalid username or password");
           return false;
         }
   
     }
       
     
   </script>
</body>
</html>