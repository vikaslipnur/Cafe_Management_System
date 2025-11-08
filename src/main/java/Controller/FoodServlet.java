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

import Impl.FoodDaoImpl;
import POJO.Food;

/**
 * Servlet implementation class FoodServlet
 */
@WebServlet("/FoodServlet")
public class FoodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	FoodDaoImpl fdimpl=new FoodDaoImpl();
	boolean flag;
	String msg;
	String errmsg;
	HttpSession session;
	List<Food>flist=null;
	int foodID;
      
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FoodServlet() {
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
		
		if(process!=null && process.equals("allFood"))
		{
			flist=fdimpl.getAllFood();
			session.setAttribute("flist", flist);
			response.sendRedirect("FoodList.jsp");
		}
		else if(process!=null && process.equals("deletefood"))
		{
			foodID = Integer.parseInt(request.getParameter("foodid"));
			flag=fdimpl.deleteFood(foodID);
					
					if(flag)
					{
						
						session.setAttribute("msg", "<b>Successfully deleted........</b>");
						response.sendRedirect("FoodList.jsp");
					}
					else
					{
						session.setAttribute("errmsg", "<b>Failed to delete.....!!!!</b>");
						response.sendRedirect("FoodList.jsp");
					}
		}
		else if(process!=null && process.equals("updatefood"))
		{
			foodID = Integer.parseInt(request.getParameter("foodid"));
			Food f=fdimpl.searchFood(foodID);
			System.out.println(f);
			session.setAttribute("foodObj", f);
			
			response.sendRedirect("UpdateFood.jsp");
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		session=request.getSession();
		PrintWriter out=response.getWriter();
		String process=request.getParameter("process");
		if(process!=null && process.equals("addFood"))
		{
			String foodName=request.getParameter("foodName");
			String foodType=request.getParameter("foodType");
			String foodCategory=request.getParameter("foodCategory");
			String foodDes=request.getParameter("foodDes");
			double foodPrice=Double.parseDouble(request.getParameter("foodPrice"));
			String image=request.getParameter("image");
			
			Food f=new Food(foodName,foodType,foodCategory,foodDes,foodPrice,image);
			flag=fdimpl.addFood(f);
			if(flag)
			{
				msg="<b>Successfully inserted........</b>";
				session.setAttribute("msg", msg);
				response.sendRedirect("Myindex.jsp");
				
			}
			else
			{
				errmsg="<b>Failed to insert.....!!!!</b>";
				session.setAttribute("errmsg", errmsg);
				response.sendRedirect("AddFood.jsp");
			}
		}
		else if(process!=null && process.equals("editFood"))
		{
			String foodName=request.getParameter("foodName");
			String foodType=request.getParameter("foodType");
			String foodCategory=request.getParameter("foodCategory");
			String foodDes=request.getParameter("foodDes");
			Double foodPrice=Double.parseDouble(request.getParameter("foodPrice"));
			int foodId=Integer.parseInt(request.getParameter("foodId"));
			String image=request.getParameter("image");
			
			Food f=new Food(foodId,foodName,foodType,foodCategory,foodDes,foodPrice, image);
			flag=fdimpl.updateFood(f);
			
			if(flag)
			{
				msg="<b>Food Updated...</b>";
				session.setAttribute("msg", msg);
				
				flist=fdimpl.getAllFood();
				session.setAttribute("flist", flist);
				
				response.sendRedirect("FoodList.jsp");
			}
			else
			{
				errmsg="<b>Error while updating food details. Please try Again!!</b>";
				session.setAttribute("errmsg", errmsg);
				
				flist=fdimpl.getAllFood();
				session.setAttribute("flist", flist);
				
				response.sendRedirect("Myindex.jsp");
			}
			
		}
	}

}
