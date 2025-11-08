<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
<body>
<jsp:include page="Header.jsp"></jsp:include>
<form action="LoginServlet" method="post">
<table class="table table-success">
<tr>
<th>Your email id:</th>
<td><input class="form-control" type="email" name="username"></td>
</tr>

<tr>
<th>Password:</th>
<td><input class="form-control" type="password" name="password"></td>
</tr>

<tr>
<td><input class="btn btn-outline-danger" type="reset" value="clear"></td>
<td><input class="btn btn-outline-warning" type="submit" value="Login"></td>
</tr>

</table>
</form>



<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>