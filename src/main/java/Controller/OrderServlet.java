package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.OrderDaoImpl;
import POJO.OrderFood;

/**
 * Servlet implementation class OrderServlet
 */
@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
		HttpSession session;
		OrderFood o;
		boolean flag;
		OrderDaoImpl oimpl=new OrderDaoImpl();
		RequestDispatcher rd;
		List<OrderFood> olist=new ArrayList<>();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public OrderServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String process=request.getParameter("process");
		session=request.getSession();
		
		if(process!=null && process.equals("myOrders")) {
			String emailId=(String)session.getAttribute("username");
			
			olist= oimpl.showMyOrderHistory(emailId);
			
			if(olist==null || olist.isEmpty()) {
				
				session.setAttribute("errmsg", "You have not ordered anything");
				
				response.sendRedirect("Myindex.jsp");
				
			}
			else
			{
				session.setAttribute("olist", "olist");
				
				response.sendRedirect("OrderList.jsp");				
				
			}
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		PrintWriter out=response.getWriter();
		String process=request.getParameter("process");
		session=request.getSession();
		
		if(process!=null && process.equals("placeOrder")) 
		{
			String emaidId=(String) session.getAttribute("username");
			String orderStatus="order Confirmed";
			
			o=new OrderFood();
			o.setEmailId(emaidId);
			o.setOrderStatus(orderStatus);
			
			flag=oimpl.placeOrder(o);
			
			if(flag)
			{
				session.setAttribute("msg", "Your order has been placed successsfully!!");
				
				response.sendRedirect("Myindex.jsp");
//				out.print("Order has been placed");
			}
			else
			{
				session.setAttribute("errmsg", "Error while placing order");
				
				response.sendRedirect("Myindex.jsp");
//				out.print("Order not been placed....!!!!!");
			}
		}
	}

}
