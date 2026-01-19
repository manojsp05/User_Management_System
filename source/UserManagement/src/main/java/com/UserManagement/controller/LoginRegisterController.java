package com.UserManagement.controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import com.UserManagement.Service.LoginRegisterService;
import com.UserManagement.bean.UserLoginData;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.UserManagement.Service.CommonsLogger;

/**
 * Servlet implementation class LoginRegisterController
 */

@WebServlet("/LoginRegisterController")
public class LoginRegisterController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	public LoginRegisterController() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String action = req.getParameter("action");
		action = action != null ? action : "";
		// System.out.println("action >>> "+action);
		if (action.equals("login")) {
			login(req, resp);
		} else if (action.equals("register")) {
			Register(req, resp);
		} else if (action.equals("logout")) {
			logout(req, resp);
		} else if (action.equals("changePassword")) {
			changePassword(req, resp);
		} else if (action.equals("editProfile")) {
			editProfile(req, resp);
		}
	}

	//This method is used to edit admin profile.
	private void editProfile(HttpServletRequest request, HttpServletResponse response) {
		CommonsLogger.printInfo("edit admin profile ");
		String userid = request.getParameter("upduserid");
		userid = userid != null ? userid : "";
		String fname = request.getParameter("updfname");
		fname = fname != null ? fname : "";
		String lname = request.getParameter("updlname");
		lname = lname != null ? lname : "";
		String pnum = request.getParameter("updpnum");
		pnum = pnum != null ? pnum : "";
		String mail = request.getParameter("updmail");
		mail = mail != null ? mail : "";

		PrintWriter out = null;

		HttpSession session = request.getSession(false);
		session.setAttribute("name", fname + " " + lname);
		int result = -1;
		try {
			UserLoginData objUserEditData = new UserLoginData();
			objUserEditData.setUserid(userid);
			objUserEditData.setFname(fname);
			objUserEditData.setLname(lname);
			objUserEditData.setPnum(pnum);
			objUserEditData.setMail(mail);
			LoginRegisterService objRegisterService = new LoginRegisterService();
			result = objRegisterService.editProfile(objUserEditData);

			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);
		} catch (Exception e) {
			CommonsLogger.printError("Error in edit admin profile", e);
		}
	}

	//This method is used to change admin password.
	private void changePassword(HttpServletRequest request, HttpServletResponse response) {
		CommonsLogger.printInfo(" admin change password ");
		String userid = request.getParameter("userid");
		userid = userid != null ? userid : "";
		String opswd = request.getParameter("opswd");
		opswd = opswd != null ? opswd : "";
		String npswd = request.getParameter("npswd");
		npswd = npswd != null ? npswd : "";
		String cpswd = request.getParameter("cpswd");
		cpswd = cpswd != null ? cpswd : "";

		PrintWriter out = null;
		int result =-1;
		try {
			UserLoginData objUserRegisterData = new UserLoginData();
			objUserRegisterData.setPswd(opswd);
			objUserRegisterData.setNpswd(npswd);
			objUserRegisterData.setUserid(userid);

			LoginRegisterService objRegisterService = new LoginRegisterService();
			result = objRegisterService.changePassword(objUserRegisterData);

			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);
		} catch (Exception e) {
			CommonsLogger.printError("Error in  admin change password", e);
		}
	}

	//Logout method.
	private void logout(HttpServletRequest request, HttpServletResponse response) {
		CommonsLogger.printInfo("invalidate session ");
		PrintWriter out = null;
		// 1:-session active,0:- inactive
		int result = 1;
		try {
			HttpSession session = request.getSession(false);
			session.invalidate();
			result = 0;
			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);
		} catch (IOException e) {
			CommonsLogger.printError("Error in invalidate session", e);
		}
	}

	//This method is used to register new admin.
	private void Register(HttpServletRequest request, HttpServletResponse response) {

		CommonsLogger.printInfo("admin registration ");
		String userid = request.getParameter("userid");
		userid = userid != null ? userid : "";
		String fname = request.getParameter("fname");
		fname = fname != null ? fname : "";
		String lname = request.getParameter("lname");
		lname = lname != null ? lname : "";
		String pnum = request.getParameter("pnum");
		pnum = pnum != null ? pnum : "";
		String mail = request.getParameter("mail");
		mail = mail != null ? mail : "";
		String pswd = request.getParameter("pswd");
		pswd = pswd != null ? pswd : "";
		String cpswd = request.getParameter("cpswd");
		cpswd = cpswd != null ? cpswd : "";

		PrintWriter out = null;
		// 1:-useridExist,2:-phonenumExist, 3:-userid&phonenumExist ,0:-Insertion success,-1:-Insertion failed
		int result = -1;
		try {
			UserLoginData objUserRegisterData = new UserLoginData();
			objUserRegisterData.setUserid(userid);
			objUserRegisterData.setFname(fname);
			objUserRegisterData.setLname(lname);
			objUserRegisterData.setPnum(pnum);
			objUserRegisterData.setMail(mail);
			objUserRegisterData.setPswd(pswd);

			LoginRegisterService objRegisterService = new LoginRegisterService();
			result = objRegisterService.userRegisterValidation(objUserRegisterData);

			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);
		} catch (Exception e) {
			CommonsLogger.printError("Error in admin registration", e);
		}
	}

	//This method is used for admin login operation.
	private void login(HttpServletRequest request, HttpServletResponse response) {

		CommonsLogger.printInfo("admin login ");
		PrintWriter out = null;
		String luserid = request.getParameter("luserid");
		luserid = luserid != null ? luserid : "";
		String lpswd = request.getParameter("lpswd");
		lpswd = lpswd != null ? lpswd : "";
		int fcount = 0;
		int result = -1;// 0:-valid login credentials, -1:- invalid login credentials

		try {
			HttpSession session = request.getSession(true);
			UserLoginData objUserLoginData = new UserLoginData();
			objUserLoginData.setUserid(luserid);
			objUserLoginData.setPswd(lpswd);

			LoginRegisterService objLoginService = new LoginRegisterService();
			int bValidate = objLoginService.userLoginValidation(objUserLoginData);
			String name = objLoginService.getname(objUserLoginData);
			name = name != null ? name : "";

			if (bValidate == 0) {
				CommonsLogger.printInfo("login successfull ");
				result = 0;
				session.setAttribute("userid", luserid);
				session.setAttribute("name", name);
				session.setAttribute("fcount", fcount);
			} else {
				result = -1;
				CommonsLogger.printInfo("login failed ");
			}
			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);

		} catch (Exception e) {
			CommonsLogger.printError("Error in admin login", e);
		}

	}

}
