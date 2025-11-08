package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.CartDaoImpl;
import Impl.FoodDaoImpl;
import POJO.Cart;
import POJO.Food;

/**
 * Servlet implementation class CartServlet
 */
@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Cart c;
	List<Cart> clist;
	CartDaoImpl cimpl=new CartDaoImpl();
	FoodDaoImpl fdimpl=new FoodDaoImpl();
	List<Food>flist;
	int foodID;
	int quantity;
	
	HttpSession session;
	RequestDispatcher rd;
	Boolean flag;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CartServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out=response.getWriter();
		String process=request.getParameter("process");
		session=request.getSession();
		
		if(process!=null && process.equals("addToCart"))
		{
			 foodID = Integer.parseInt(request.getParameter("foodid"));
			 quantity=1;
			 
			 Cart c=new Cart();
			 c.setFoodid(foodID);
			 c.setFquantity(quantity);
			 String cEmail=(String)session.getAttribute("username");
			 c.setcEmail(cEmail);
			 
			 flag=cimpl.addToCart(c);
			 if(flag)
			 {
				 session.setAttribute("msg", "item added to cart");
				 response.sendRedirect("FoodList.jsp");
			 }
			 else
			 {
				 session.setAttribute("errmsg", "Unsuccessfull");
				 response.sendRedirect("FoodList.jsp");
			 }
		}
			 
			 else if(process!=null && process.equals("showMyCart"))
					 {
				 	String cEmail=(String)session.getAttribute("username");
				 	
				 	clist=cimpl.searchCartByEmailId(cEmail);
				 	
				 	if(clist==null || clist.isEmpty())
				 	{
				 		request.setAttribute("errmsg", "Your Cart is empty...");
				 		flist=new FoodDaoImpl().getAllFood();
				 		session.setAttribute("flist", flist);
				 		
				 		rd=request.getRequestDispatcher("FoodList.jsp");
				 		rd.forward(request, response);
				 		
				 	}
				 	else
				 	{
				 		System.out.println(clist);
				 		session.setAttribute("clist", clist);
				 		response.sendRedirect("CartList.jsp");
				 	}
					}
		
			 else if(process!=null && process.equals("clearCart")) {	
				 
				 String cEmail=(String)session.getAttribute("username");
				 flag=cimpl.deleteCartByEmail(cEmail);
				 
				 if(flag)
				 {
					 session.setAttribute("msg", "Your cart is not empty!!");
					 flist=new FoodDaoImpl().getAllFood();
					 session.setAttribute("flist", flist);
					 
					response.sendRedirect("FoodList.jsp");
					 
				 }
				 else
				 {
					 session.setAttribute("msg", "Your cart is empty!!");
					 clist=cimpl.searchCartByEmailId(cEmail);
					 session.setAttribute("clist", clist);
					 
					 response.sendRedirect("CartList.jsp");
					 
				 }
			 }
		
			 else if(process!=null && process.equals("deleteCartItem")) {
				 
				int cartid=Integer.parseInt(request.getParameter("cartid"));
				
				flag=cimpl.deleteCartById(cartid);
				
				if(flag)
				{
					session.setAttribute("msg", "Item deleted from cart");
					response.sendRedirect("CartList.jsp");
				}
				else
				{
					session.setAttribute("errmsg", "Item not deleted");
					response.sendRedirect("FoodList.jsp");
				}
				
				clist=cimpl.searchCartByEmailId("cEmail");
				
				if(clist==null || clist.isEmpty()) {
					
					session.setAttribute("errmsg", "Your cart is empty");
					flist=new FoodDaoImpl().getAllFood();
					session.setAttribute("flist", flist);
					response.sendRedirect("FoodList.jsp");
					}
				else
				{
					session.setAttribute("msg", "Item not deleted");
					session.setAttribute("clist", clist);
					response.sendRedirect("CartList.jsp");
				}
			 }
				else if(process!=null && process.equals("clearCart")) {
					String email=(String)session.getAttribute("username");
					
					flag=cimpl.deleteCartByEmail(email);
					
					if(flag)
					{
						session.setAttribute("msg", "msg");
						flist=fdimpl.getAllFood();
						session.setAttribute("flist", "flist");
						response.sendRedirect("FoodList.jsp");
					}
					else
					{
						session.setAttribute("errmsg", "errmsg");
						clist=cimpl.searchCartByEmailId(email);
						session.setAttribute("clist", "clist");
						response.sendRedirect("CartList.jsp");
					}
				}
			 }
		
	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		String process=request.getParameter("process");
		session=request.getSession();
		
		PrintWriter out=response.getWriter();
		if(process!=null && process.equals("updateCartQuantity")) {
		int 	cartid=Integer.parseInt(request.getParameter("cartid"));
			quantity=Integer.parseInt(request.getParameter("quantity"));
			
			flag=cimpl.updateCart(cartid, quantity);
			if(flag) {
				c=cimpl.searchCartById(cartid);
				double totalPrice=c.getTotalPrice();
				out.print(totalPrice);
				
			}
		}
			
		}
		
		
	}


