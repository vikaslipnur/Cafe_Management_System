<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cart Page</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
	integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
	crossorigin="anonymous"></script>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<script type="text/javascript">
function calculateTotal() {
    let total = 0;
    $(".totalPrice").each(function() {
        total += parseInt($(this).val()) || 0;
    });
    $("#totalBill").val(total);
}

$(document).ready(function() {
    calculateTotal();
});

function updateQuantity(element) {
    const row = $(element).closest("tr");
    const cartid = row.find(".cartId").val();
    let quantity = parseInt($(element).val()) || 1;

    if (quantity < 1) {
        quantity = 1;
        $(element).val(quantity);
    }

    $.post("CartServlet", {
        cartid: cartid,
        quantity: quantity,
        process: "updateCartQuantity"
    }, function(data) {
        row.find(".totalPrice").val(data);
        calculateTotal();
    });
}
</script>
</head>
<body>
<jsp:include page="Header.jsp"></jsp:include>

<form action="OrderServlet" method="post">
    <input type="hidden" name="process" value="placeOrder">

    <table class="table table-success text-center">
        <thead>
            <tr>
                <th>Cart Id</th>
                <th>Food Name</th>
                <th>Quantity & Subtotal</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="cart" items="${clist}">
                <tr>
                    <td>
                        <input type="text" readonly="readonly" class="cartId" value="${cart.cartid}" name="cartid">
                    </td>
                    <td>
                        <input type="text" readonly="readonly" value="${cart.fname}" name="fname">
                    </td>
                    <td>
                        <input type="number" value="${cart.fquantity}" name="fquantity" class="quantity" onchange="updateQuantity(this)">
                        <input type="text" readonly="readonly" value="${cart.totalPrice}" class="totalPrice" name="totalPrice">
                    </td>
                    <td>
                        <a class="btn btn-outline-danger" href="CartServlet?process=deleteCartItem&cartid=${cart.cartid}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
            <tr>
                <td colspan="4" class="text-end">
                    Total Bill: <input id="totalBill" type="text" readonly="readonly" name="totalBill">
                </td>
            </tr>
            <tr>
                <td colspan="2" class="text-end">
                    <a class="btn btn-outline-danger" href="CartServlet?process=clearCart">Clear</a>
                </td>
                <td colspan="2" class="text-end">
                    <input class="btn btn-outline-warning" type="submit" value="Order">
                </td>
            </tr>
        </tbody>
    </table>
</form>

<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>
