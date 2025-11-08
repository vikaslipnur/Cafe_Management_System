<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</head>
<body>
<jsp:include page="Header.jsp"></jsp:include>
<jsp:include page="Message.jsp"></jsp:include>
<form action="FoodServlet" method="post">
<input type="hidden" name="process" value="addFood">
<table class="table table-success">
<tr>
<td>foodName:</td>
<td><input type="text" name="foodName" class="form-control"></td>
</tr>

<tr>
<td>foodType:</td>
<td><input type="text" name="foodType" class="form-control"></td>
</tr>

<tr> 
<td>foodCategory:</td>
<td><input type="text" name="foodCategory" class="form-control"></td>
</tr>

<tr>
<td>foodDes:</td>
<td><input type="text" name="foodDes" class="form-control"></td>
</tr>

<tr>
<td>foodPrice:</td>
<td><input type="text" name="foodPrice" class="form-control"></td>
</tr>

<tr>
<td>image:</td>
<td><input type="text" name="image" class="form-control"></td>
</tr>

<tr>
<td><input type="submit" value="Add" class="btn btn-success"></td>
<td><input type="reset" value="clear" class="btn btn-danger"></td>
</tr>

</table>
</form>
<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>