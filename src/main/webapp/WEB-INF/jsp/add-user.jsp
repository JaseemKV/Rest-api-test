<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add User</title>
</head>
<body>

<h2>Add New User</h2>

<form action="/users/save" method="post">
    Name: <input type="text" name="name" required/><br/><br/>
    Email: <input type="email" name="email" required/><br/><br/>
    <input type="submit" value="Save"/>
</form>

<br/>
<a href="/users">Back to User List</a>

</body>
</html>