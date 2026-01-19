package com.UserManagement.controller;

import java.io.IOException;
import java.io.PrintWriter;
import com.UserManagement.Service.LoginRegisterService;
import com.UserManagement.Service.crudService;
import com.UserManagement.bean.UserLoginData;
import com.UserManagement.bean.userInfo;
import com.google.gson.Gson;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.UserManagement.Service.CommonsLogger;

/**
 * Servlet implementation class crudController
 */
@WebServlet("/crudController")
public class crudController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Default constructor.
	 */
	public crudController() {
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");
		action = action != null ? action : "";
		// System.out.println("action >>> "+action);
		if (action.equals("add")) {
			add(request, response);
		} else if (action.equals("delete")) {
			delete(request, response);
		} else if (action.equals("update")) {
			update(request, response);
		} else if (action.equals("getUserInfo")) {
			getUser(request, response);
		} else if (action.equals("getProfileInfo")) {
			getProfile(request, response);
		}
	}

	//This method is used to get profile details to pre-fill the modal.
	void getProfile(HttpServletRequest request, HttpServletResponse response) {

		CommonsLogger.printInfo("in get  profile ");
		String udUserid = request.getParameter("udUserid");
		udUserid = udUserid != null ? udUserid : "";
		UserLoginData result = null;
		PrintWriter out = null;
		try {
			UserLoginData userProfData = new UserLoginData();
			userProfData.setUserid(udUserid);

			crudService objcrudService = new crudService();
			result = objcrudService.EditProf(userProfData);
		
			response.setContentType("application/json");
			out = response.getWriter();
			Gson gson = new Gson();
			String jsonStr = gson.toJson(result);
			out.print(jsonStr);
		} catch (IOException e) {
			CommonsLogger.printError("Error in get  profile", e);
		}
	}

	//This method is used to get user details to pre-fill the modal.
	void getUser(HttpServletRequest request, HttpServletResponse response) {

		CommonsLogger.printInfo("in get user profile ");
		String eduserid = request.getParameter("updUserid");
		eduserid = eduserid != null ? eduserid : "";
		userInfo result = null;
		PrintWriter out = null;
		try {
			userInfo userEditData = new userInfo();
			userEditData.setUserid(eduserid);

			crudService objcrudService = new crudService();
			result = objcrudService.EditUser(userEditData);
			response.setContentType("application/json");
			out = response.getWriter();
			Gson gson = new Gson();
			String jsonStr = gson.toJson(result);
			out.print(jsonStr);
		} catch (IOException e) {
			CommonsLogger.printError("Error in get user profile", e);
		}
	}

	//This method is used to update the existing user.
	void update(HttpServletRequest request, HttpServletResponse response) {

		CommonsLogger.printInfo("in update user profile ");
		String euserid = request.getParameter("editUserid");
		euserid = euserid != null ? euserid : "";
		String efname = request.getParameter("editfname");
		efname = efname != null ? efname : "";
		String elname = request.getParameter("editlname");
		elname = elname != null ? elname : "";
		String egender = request.getParameter("gender");
		egender = egender != null ? egender : "";
		String epnum = request.getParameter("editpnum");
		epnum = epnum != null ? epnum : "";
		String eemail = request.getParameter("editmail");
		eemail = eemail != null ? eemail : "";
		int result = -1;
		PrintWriter out = null;
		try {
			userInfo userUpdData = new userInfo();
			userUpdData.setUserid(euserid);
			userUpdData.setFname(efname);
			userUpdData.setLname(elname);
			userUpdData.setGender(egender);
			userUpdData.setPnum(epnum);
			userUpdData.setMail(eemail);

			crudService objcrudService = new crudService();
			result = objcrudService.updateUser(userUpdData);

			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);
		} catch (Exception e) {
			CommonsLogger.printError("Error in update user profile", e);
		}
	}

	//This method is used to delete the existing user.
	void delete(HttpServletRequest request, HttpServletResponse response) {

		CommonsLogger.printInfo("in delete user profile ");
		String deluserid = request.getParameter("duserid");
		deluserid = deluserid != null ? deluserid : "";
		int result = -1;
		PrintWriter out = null;
		try {
			userInfo userDelData = new userInfo();
			userDelData.setUserid(deluserid);

			crudService objcrudService = new crudService();
			result = objcrudService.deleteUser(userDelData);

			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);
		} catch (Exception e) {
			CommonsLogger.printError("Error in delete user profile", e);
		}
	}

	//This method is used to add user.
	void add(HttpServletRequest request, HttpServletResponse response) {

		CommonsLogger.printInfo("in add user ");
		String userid = request.getParameter("addUserid");
		userid = userid != null ? userid : "";
		String fname = request.getParameter("addfname");
		fname = fname != null ? fname : "";
		String lname = request.getParameter("addlname");
		lname = lname != null ? lname : "";
		String gender = request.getParameter("gender");
		gender = gender != null ? gender : "";
		String pnum = request.getParameter("addpnum");
		pnum = pnum != null ? pnum : "";
		String mail = request.getParameter("addmail");
		mail = mail != null ? mail : "";
		int result = -1;
		PrintWriter out = null;
		try {
			userInfo userAddData = new userInfo();
			userAddData.setUserid(userid);
			userAddData.setFname(fname);
			userAddData.setLname(lname);
			userAddData.setGender(gender);
			userAddData.setPnum(pnum);
			userAddData.setMail(mail);

			crudService objcrudService = new crudService();
			result = objcrudService.userValidation(userAddData);

			response.setContentType("text/html");
			out = response.getWriter();
			out.print(result);
		} catch (Exception e) {
			CommonsLogger.printError("Error in add user ", e);
		}

	}

}
