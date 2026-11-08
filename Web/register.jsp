<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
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

<s:form action="register" method="post">
	<s:textfield name="username" label="Username" />	
	<s:textfield name="password1" label="Password" />
	<s:textfield name="password2" label="Confirm Password" />
 <s:submit value="Register"/>
</s:form>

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
  <a href="login.html">Login</a>
</p>
</html>