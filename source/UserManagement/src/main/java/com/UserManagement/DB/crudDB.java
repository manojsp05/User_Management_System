package com.UserManagement.DB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import com.UserManagement.Service.CommonsLogger;
import com.UserManagement.bean.UserLoginData;
import com.UserManagement.bean.userInfo;

public class crudDB {
	Connection con = null;
	PreparedStatement stmt;

//	public crudDB() {
//		try {
//			Class.forName("org.postgresql.Driver");
//			con = DriverManager.getConnection("jdbc:postgresql://localhost:5433/UserManagement", "postgres",
//					"postgres");
//		} catch (ClassNotFoundException | SQLException e) {
//			e.printStackTrace();
//		}
//	}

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

	// This method is used for validating user while adding new user for duplicate id and phone number.
	public int userValidation(userInfo userAddData) {
		int result = -1;
		// 1:-useridExist,2:-phonenumExist, 3:-userid&phonenumExist ,0:-Insertion success,-1:-Insertion failed
		CommonsLogger.printInfo(" in userValidationDB ");
		try {
			stmt = con.prepareStatement(
					"with phone as(\r\n" + "	select count(*) as phonenumber from userInfo where phonenum=?\r\n"
							+ ") ,userid as(\r\n" + "	select count(*) as userid from userInfo where userid=?\r\n"
							+ ") " + " select * from phone, userid");
			stmt.setString(1, userAddData.getPnum());
			stmt.setString(2, userAddData.getUserid());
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
				stmt = con.prepareStatement("insert into userInfo values(?,?,?,?,?,?) ");
				stmt.setString(1, userAddData.getUserid());
				stmt.setString(2, userAddData.getFname());
				stmt.setString(3, userAddData.getLname());
				stmt.setString(4, userAddData.getGender());
				stmt.setString(5, userAddData.getPnum());
				stmt.setString(6, userAddData.getMail());

				int x = stmt.executeUpdate();
				if (x > 0) {
					result = 0;
				} else {
					result = -1;
				}
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in userValidationDB", e);
		}
		return result;
	}

	// This method is used to get user details to pre-fill the modal.
	public userInfo getUserInfo(String userid) {
		CommonsLogger.printInfo(" in getUserInfo ");
		userInfo u = null;
		try {
			stmt = con.prepareStatement("select * from UserInfo where userid=?");
			stmt.setString(1, userid);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				u = new userInfo();
				u.setUserid(rs.getString("userid"));
				u.setFname(rs.getString("fname"));
				u.setLname(rs.getString("lname"));
				u.setGender(rs.getString("gender"));
				u.setPnum(rs.getString("phonenum"));
				u.setMail(rs.getString("email"));
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in getUserInfoDB", e);
		}
		return u;
	}

	// Retrieving users from db to display on home page
	public List<userInfo> getAllUsers(int start, int total, String idOpt, String idText, String fnameOpt,
			String fnameText, String lnameOpt, String lnameText, String genOpt, String phoneOpt, String phoneText,
			String emailOpt, String emailText, String sortBy, String sortByField) {

		CommonsLogger.printInfo(" listing users ");
		List<userInfo> list = new ArrayList<userInfo>();

		try {
			//SP call to retrieve users from db.
			CallableStatement cstmt = con.prepareCall("{call getAllUsers(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			cstmt.setInt(1, start);
			cstmt.setInt(2, total);
			cstmt.setString(3, idOpt);
			cstmt.setString(4, idText);
			cstmt.setString(5, fnameOpt);
			cstmt.setString(6, fnameText);
			cstmt.setString(7, lnameOpt);
			cstmt.setString(8, lnameText);
			cstmt.setString(9, genOpt);
			cstmt.setString(10, phoneOpt);
			cstmt.setString(11, phoneText);
			cstmt.setString(12, emailOpt);
			cstmt.setString(13, emailText);
			cstmt.setString(14, sortBy);
			cstmt.setString(15, sortByField);
			ResultSet rs = cstmt.executeQuery();
			while (rs.next()) {
				userInfo u = new userInfo();
				u.setUserid(rs.getString("userid"));
				u.setFname(rs.getString("fname"));
				u.setLname(rs.getString("lname"));
				u.setGender(rs.getString("gender"));
				u.setPnum(rs.getString("phonenum"));
				u.setMail(rs.getString("email"));
				list.add(u);
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in listing users", e);
		}
		return list;
	}

	// Retrieving number of users from db for pagination.
	public int getCount(String idOpt, String idText, String fnameOpt, String fnameText, String lnameOpt,
			String lnameText, String genOpt, String phoneOpt, String phoneText, String emailOpt, String emailText) {

		CommonsLogger.printInfo(" getting count of  users ");
		int num_of_users = 0;
		String query = "select count(*) from UserInfo ";
		query = query + " WHERE 1=1 ";
		query = query + "AND gender";

		if (genOpt.equals("Male")) {
			query = query + " = 'Male'";
		} else if (genOpt.equals("Female")) {
			query = query + " = 'Female'";
		} else if (genOpt.equals("Other")) {
			query = query + " = 'Other'";
		} else {
			query = query + " IN('Male','Female','Other')";
		}

		if (!idText.equals("")) {
			    query = query + " AND userid ILIKE ";
			if (idOpt.equals("startsWith")) {
				query = query + "'" + idText + "%' ";
			} else if (idOpt.equals("equals")) {
				query = query + "'" + idText + "' ";
			} else if (idOpt.equals("contains")) {
				query = query + "'%" + idText + "%' ";
			} else if (idOpt.equals("endsWith")) {
				query = query + "'%" + idText + "' ";
			} else {
				query = query + "'" + idText + "%' ";
			}
		}
		
		if (!fnameText.equals("")) {
			    query = query + " AND fname ILIKE ";
			if (fnameOpt.equals("startsWith")) {
				query = query + "'" + fnameText + "%' ";
			} else if (fnameOpt.equals("equals")) {
				query = query + "'" + fnameText + "' ";
			} else if (fnameOpt.equals("contains")) {
				query = query + "'%" + fnameText + "%' ";
			} else if (fnameOpt.equals("endsWith")) {
				query = query + "'%" + fnameText + "' ";
			} else {
				query = query + "'" + fnameText + "%' ";
			}
		}
		
		if (!lnameText.equals("")) {
			    query = query + " AND lname ILIKE ";
			if (lnameOpt.equals("startsWith")) {
				query = query + "'" + lnameText + "%' ";
			} else if (lnameOpt.equals("equals")) {
				query = query + "'" + lnameText + "' ";
			} else if (lnameOpt.equals("contains")) {
				query = query + "'%" + lnameText + "%' ";
			} else if (lnameOpt.equals("endsWith")) {
				query = query + "'%" + lnameText + "' ";
			} else {
				query = query + "'" + lnameText + "%' ";
			}
		}

		if (!phoneText.equals("")) {
			query = query + " AND phonenum ILIKE ";
			if (phoneOpt.equals("startsWith")) {
				query = query + "'" + phoneText + "%' ";
			} else if (phoneOpt.equals("equals")) {
				query = query + "'" + phoneText + "' ";
			} else if (phoneOpt.equals("contains")) {
				query = query + "'%" + phoneText + "%' ";
			} else if (phoneOpt.equals("endsWith")) {
				query = query + "'%" + phoneText + "' ";
			} else {
				query = query + "'" + phoneText + "%' ";
			}
		}

		if (!emailText.equals("")) {
			query = query + " AND email ILIKE ";
			if (emailOpt.equals("startsWith")) {
				query = query + "'" + emailText + "%' ";
			} else if (emailOpt.equals("equals")) {
				query = query + "'" + emailText + "' ";
			} else if (emailOpt.equals("contains")) {
				query = query + "'%" + emailText + "%' ";
			} else if (emailOpt.equals("endsWith")) {
				query = query + "'%" + emailText + "' ";
			} else {
				query = query + "'" + emailText + "%' ";
			}
		}

		try {
			stmt = con.prepareStatement(query);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				num_of_users = rs.getInt(1);
				// System.out.println("num_of_users"+num_of_users);
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in getting count of  users", e);
		}
		return num_of_users;
	}

	//This method is used to delete the existing user.
	public int deleteUser(userInfo userDelData) {
		CommonsLogger.printInfo(" in deleteUserDB ");
		int result = -1;
		try {
			CallableStatement proc = con.prepareCall("{ ? = call deleteUser(?) }");
			proc.registerOutParameter(1, Types.INTEGER);
			proc.setString(2, userDelData.getUserid());
			proc.execute();
			result = proc.getInt(1);
		} catch (SQLException e) {
			CommonsLogger.printError("Error in deleteUserDB", e);
		}
		return result;
	}

	//This method is used to update the existing user.
	public int updateUser(userInfo userUpdData) {
		CommonsLogger.printInfo(" in updateUserrDB ");
		// 1:-phonenumExist,0:-success,-1:-failed
		int result = -1;
		try {
			stmt = con.prepareStatement("select count(*) as phonenumber from userInfo where phonenum=? AND userid <> ?");
			stmt.setString(1, userUpdData.getPnum());
			stmt.setString(2, userUpdData.getUserid());
			ResultSet rs = stmt.executeQuery();
			int num = 0;
			if (rs.next()) {
				num = rs.getInt(1);
				if (num > 0) {
					result = 1;
				}
			}
			if (result == -1) {
				stmt = con.prepareStatement("update userInfo set fname=?,lname=?,gender=?,phonenum=?,email=? where userid=?");
				stmt.setString(1, userUpdData.getFname());
				stmt.setString(2, userUpdData.getLname());
				stmt.setString(3, userUpdData.getGender());
				stmt.setString(4, userUpdData.getPnum());
				stmt.setString(5, userUpdData.getMail());
				stmt.setString(6, userUpdData.getUserid());
				int x = stmt.executeUpdate();
				if (x > 0) {
					result = 0;
				} else {
					result = -1;
				}
			}
		} catch (SQLException e) {
			CommonsLogger.printError("Error in updateUserDB", e);
		}
		return result;
	}

	// This method is used to get profile details to pre-fill the modal.
	public UserLoginData getProfInfo(String userid) {
		CommonsLogger.printInfo(" in getProfInfo ");
		UserLoginData u = null;
		try {
			stmt = con.prepareStatement("select * from userdetails where userid=?");
			stmt.setString(1, userid);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				u = new UserLoginData();
				u.setUserid(rs.getString("userid"));
				u.setFname(rs.getString("fname"));
				u.setLname(rs.getString("lname"));
				u.setPnum(rs.getString("phonenum"));
				u.setMail(rs.getString("email"));
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in getProfInfo", e);
		}
		return u;
	}
}
