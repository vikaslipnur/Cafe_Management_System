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
<form action="FoodServlet" method="post">
<input type="hidden" name="process" value="editFood">
<table class="table table-success">

<tr>
<td>foodId:</td>
<td><input type="text" class="form-control-sm" name="foodId" value="${foodObj.foodId}" readonly="readonly"></td>
</tr>

<tr>
<td>foodName:</td>
<td><input type="text" class="form-control-sm" name="foodName" value="${foodObj.foodName}"></td>
</tr>

<tr>
<td>foodType:</td>
<td><input type="text" class="form-control-sm" name="foodType" value="${foodObj.foodType}"></td>
</tr>

<tr> 
<td>foodCategory:</td>
<td><input type="text" class="form-control-sm" name="foodCategory" value="${foodObj.foodCategory}"></td>
</tr>

<tr>
<td>foodDes:</td>
<td><input type="text" class="form-control-sm" name="foodDes" value="${foodObj.foodDes}"></td>
</tr>

<tr>
<td>foodPrice:</td>
<td><input type="text" class="form-control-sm" name="foodPrice" value="${foodObj.foodPrice}"></td>
</tr>

<tr>
<td>image:</td>
<td><input type="text" class="form-control-sm" name="image" value="${foodObj.image}"></td>
</tr>


<tr>
<td><input class="btn btn-outline-danger" type="reset" value="Clear" ></td>
<td><input class="btn btn-outline-warning" type="submit" value="Update" ></td>
</tr>

</table>
</form>
<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>