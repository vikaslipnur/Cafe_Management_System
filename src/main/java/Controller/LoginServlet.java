package Controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Impl.LoginDaoImpl;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	HttpSession session=null;
	boolean flag;
	LoginDaoImpl limpl=new LoginDaoImpl();
	String login,msg,errmsg;
	RequestDispatcher rd=null;
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		session=request.getSession();
		
		session.invalidate();
		String msg="You have logged out Successfully";
		session.setAttribute("msg", msg);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username=request.getParameter("username");
		String password=request.getParameter("password");
		
		session=request.getSession();
		flag=limpl.userLogin(username, password);
		
		if(flag)
		{
			login="customer";
			msg="Login Successful by Customer";
//			PrintWriter out= response.getWriter();
//			out.print(msg);
			session.setAttribute("login", login);
			session.setAttribute("msg", msg);
			session.setAttribute("username", username);
			
			rd=request.getRequestDispatcher("Myindex.jsp");
			rd.forward(request, response);
		}
		
		else
		{
			flag=limpl.adminLogin(username, password);
			if(flag)
			{
				login="admin";
				msg="Login Successful by Admin";
//				PrintWriter out= response.getWriter();
//				out.print(msg);
				session.setAttribute("login", login);
				session.setAttribute("msg",msg);
				session.setAttribute("username",username);
				
				rd=request.getRequestDispatcher("Myindex.jsp");
				rd.forward(request, response);
			}
			else
			{
				login=null;
				errmsg="couldn't login pls check username and password given!!!";
//				PrintWriter out= response.getWriter();
//				out.print(msg);
				session.setAttribute("errmsg", errmsg);
				session.setAttribute("login",login);
				
				rd=request.getRequestDispatcher("login.jsp");
				rd.forward(request, response);
			}
		}
		doGet(request, response);
	}

}