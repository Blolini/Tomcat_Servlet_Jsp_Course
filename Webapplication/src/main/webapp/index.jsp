<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script>
function clearfun(){
	document.getElementById("username").value=" ";
	document.getElementById("password").value="";
}


</script>
</head>
<body>

<form  action="Login" method=post>

  Username: <input type="text" id="username" name="Username1");" /><br/>
 Password: <input type="password" id="password" name="password1" /><br/>
        <input type="submit" value="Login" />
         <input type="button" onclick="clearfun()"value="clear" />
</form>

</body>
</html>