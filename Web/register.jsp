<html>
  <style>
     .panel {
      border: 1px solid #ccc;
      border-radius: 8px;
      padding: 20px;              
      background-color:  #285ba9;
      color: #0000;
      font-family: Arial, sans-serif;
    }
  </style>
<h1 align="center">Action Item Tracker</h1>

<div class="panel">
<h3><center>Please Register</center></h3>

<form action="register.jsp" method="get">
  <label>Username</label>
  <input type="text" name="username" required>

  <label>Password</label>
  <input type="password" name="password" required>

  <label>Re-Enter Password</label>
  <input type="password2" name="password2" required>

  <button type="submit">Register</button>
</form>

</div>
<script>
  function checkDetails(){
      var username = document.getElementById("username").value;
      var password = document.getElementById("password").value;
      var password2 = document.getElementById("password2").value;

  if(!password.isEqual(password2)){
    print("ERROR! Your passwords do not match please try again.");
    return false;
  }else{
    return true;
  }

}
</script>

<p align="center">
  Already have an account?
  <a href="login.jsp">Login</a>
</p>
</html>