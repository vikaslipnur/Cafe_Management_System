<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</head>
<body>

<%
String login=(String)session.getAttribute("login");
if(login==null)
{
	request.setAttribute("errmsg", "Please login to have a better experience");
}
%>
<jsp:include page="Header.jsp"></jsp:include>
<jsp:include page="Message.jsp"></jsp:include>

<table class="table table-success" style="text-align:center;">


<tr>
<th>Id</th>
<th>Name</th>
<th>Type</th>
<th>Category</th>
<th>Description</th>
<th>Price</th>
<th>Image</th>

<%if(login!=null){ %>
<th colspan="3">Action</th>
<%} %>

</tr>


<c:forEach var="f" items="${flist}">

<tr>
<td>${f.foodId }</td>
<td>${f.foodName }</td>
<td>${f.foodType }</td>
<td>${f.foodCategory }</td>
<td>${f.foodDes }</td>
<td>${f.foodPrice }</td>
<td><img | src="${f.image }" height="100px" width="100px"></td>

<%
if(login!=null && login.equals("admin")){
%>


<td><a class="btn btn-warning" style="color:white;" href="FoodServlet?process=updatefood&foodid=${f.foodId }">Update</a></td>
<td><a class="btn btn-danger" style="color:white;"  href="FoodServlet?process=deletefood&foodid=${f.foodId }">Delete</a></td>

<%} else if(login!=null && login.equals("customer")){ %>

<td><a class="btn btn-warning" style="color:white;" href="CartServlet?process=addToCart&foodid=${f.foodId }">Add To Cart</a></td>
<%} %>

</tr>
</c:forEach>
</table>

<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>