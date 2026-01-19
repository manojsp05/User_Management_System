package com.UserManagement.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.UserManagement.Service.CommonsLogger;
import com.UserManagement.Service.ENCRYPT_DECRYPT;
import com.UserManagement.bean.UserLoginData;

public class LoginRegisterDB {
	Connection con = null;
	PreparedStatement stmt;
	final String secretKey = "iTechWorkshoppvtlmt";

	DbMasterConnection objDbMasterConnection = new DbMasterConnection();

	public boolean connectDB() {
		boolean bConnect = false;
		try {
			con = objDbMasterConnection.getDbMasterConnection();
			CommonsLogger.printInfo("Connection Created : " + con);
			if (con != null) {
				bConnect = true;
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in ConnectDB", e);
		}
		return bConnect;
	}

	public void disConnectDB() {
		try {
			if (con != null) {
				CommonsLogger.printInfo("Connection Destroyed : " + con);
				con.close();
				con = null;
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in disConnectDB", e);
		}
	}

//	public LoginRegisterDB() {
//		try {
//			Class.forName("org.postgresql.Driver");
//			con = DriverManager.getConnection("jdbc:postgresql://localhost:5433/UserManagement", "postgres",
//					"postgres");
//		} catch (ClassNotFoundException | SQLException e) {
//			e.printStackTrace();
//		}
//	}

	//This method is used for login validation.
	public String loginValidation(UserLoginData pUserLoginData) {

		CommonsLogger.printInfo(" in loginDB ");
		ResultSet rs = null;

		String b = " ";
		try {
			stmt = con.prepareStatement("select * from userdetails where userid=?");
			stmt.setString(1, pUserLoginData.getUserid());
			// stmt.setString(2, pUserLoginData.getPswd());
			rs = stmt.executeQuery();
			if (rs.next()) {
				b = rs.getString("password");
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in loginDB", e);
		}
		return b;
	}

	//This method is used to get full name of logged admin to set in session.
	public String getName(UserLoginData pUserLoginData) {

		CommonsLogger.printInfo(" in getNameDB ");
		ResultSet rs = null;
		String name = "";
		try {
			stmt = con.prepareStatement("select * from userdetails where userid=?");
			stmt.setString(1, pUserLoginData.getUserid());
			// stmt.setString(2, pUserLoginData.getPswd());
			rs = stmt.executeQuery();
			if (rs.next()) {
				name = rs.getString("fname") + " " + rs.getString("lname");
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in getNameDB", e);
		}
		return name;
	}

	//This method is used to change admin password.
	public int changePassword(UserLoginData objUserRegisterData) {

		CommonsLogger.printInfo(" in changePasswordDB ");
		//1:-invalid old password, 2:-new password can't be same as old password, 0:-success, -1:-failed
		int result = -1;
		try {
			stmt = con.prepareStatement("select * from userdetails where userid=? ");
			stmt.setString(1, objUserRegisterData.getUserid());
			ResultSet rs = stmt.executeQuery();
			String oldpassword = "";
			String opassword = "";
			if(rs.next()) {
				opassword = rs.getString("password");
				// System.out.println("oldpass---" + opassword);
				oldpassword = ENCRYPT_DECRYPT.decrypt(opassword, secretKey);
				// System.out.println("decrypt oldpass---" + oldpassword);
				if (!(oldpassword.equals(objUserRegisterData.getPswd()))) {
					result =1;
				} else if (oldpassword.equals(objUserRegisterData.getNpswd())) {
					result = 2;
				}
			}
			if (result==-1) {
				String encryptedNewPassword = ENCRYPT_DECRYPT.encrypt(objUserRegisterData.getNpswd(), secretKey);
				// System.out.println("encryptedNewPassword---" + encryptedNewPassword);
				stmt = con.prepareStatement("update userdetails set password=? where userid=? ");
				stmt.setString(1, encryptedNewPassword);
				stmt.setString(2, objUserRegisterData.getUserid());
				int x = stmt.executeUpdate();
				if (x > 0) {
					result = 0;
				} else {
					result = -1;
				}
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in changePasswordDB", e);
		}
		return result;
	}

	//This method is used for register validation.
	public int RegisterValidation(UserLoginData objUserRegisterData) {
	
		CommonsLogger.printInfo(" in RegisterValidationDB ");
		// 1:-useridExist,2:-phonenumExist, 3:-userid&phonenumExist ,0:-Insertion success,-1:-Insertion failed
		int result = -1;
		try {
			stmt = con.prepareStatement(
					"with phone as(\r\n" + "	select count(*) as phonenumber from userdetails where phonenum=?\r\n"
							+ ") ,userid as(\r\n" + "	select count(*) as userid from userdetails where userid=?\r\n"
							+ ") " + " select * from phone, userid");
			stmt.setString(1, objUserRegisterData.getPnum());
			stmt.setString(2, objUserRegisterData.getUserid());
			ResultSet rs = stmt.executeQuery();
			int num = 0;
			int id = 0;
			if (rs.next()) {
				num = rs.getInt(1);
				id = rs.getInt(2);
				if (num > 0 && id > 0) {
					result = 3;
				} else if (id > 0) {
					result = 1;
				} else if (num > 0) {
					result = 2;
				}
			}
			if (result == -1) {
				stmt = con.prepareStatement("insert into userdetails values(?,?,?,?,?,?) ");
				stmt.setString(1, objUserRegisterData.getUserid());
				stmt.setString(2, objUserRegisterData.getFname());
				stmt.setString(3, objUserRegisterData.getLname());
				stmt.setString(4, objUserRegisterData.getPnum());
				stmt.setString(5, objUserRegisterData.getMail());
				stmt.setString(6, objUserRegisterData.getPswd());
				int x = stmt.executeUpdate();
				if (x > 0) {
					result = 0;
				} else {
					result = -1;
				}
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in RegisterValidationDB", e);
		}
		return result;
	}

	//This method is used to edit admin profile.
	public int editProfile(UserLoginData objUserEditData) {
		//-1:-failed,0:-success,1:-duplicate phone number
		int result = -1;
		CommonsLogger.printInfo(" in editProfileDB ");
		try {
			stmt = con.prepareStatement(
					"select count(*) as phonenumber from userdetails where phonenum=? AND userid <> ?");
			stmt.setString(1, objUserEditData.getPnum());
			stmt.setString(2, objUserEditData.getUserid());

			ResultSet rs = stmt.executeQuery();
			int num = 0;
			if(rs.next()) {
				num = rs.getInt(1);
				if (num > 0) {
					result = 1;
				}
			}
			if (result==-1) {
				stmt = con.prepareStatement("update userdetails set fname=?,lname=?,phonenum=?,email=? where userid=?");
				stmt.setString(1, objUserEditData.getFname());
				stmt.setString(2, objUserEditData.getLname());
				stmt.setString(3, objUserEditData.getPnum());
				stmt.setString(4, objUserEditData.getMail());
				stmt.setString(5, objUserEditData.getUserid());
				int x = stmt.executeUpdate();
				if (x > 0) {
					result = 0;
				} else {
					result = -1;
				}
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in editProfileDB", e);
		}
		return result;
	}

}
