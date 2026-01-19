package com.UserManagement.Service;

import java.sql.SQLException;
import com.UserManagement.DB.LoginRegisterDB;
import com.UserManagement.DB.crudDB;
import com.UserManagement.bean.UserLoginData;
import com.UserManagement.bean.userInfo;

public class crudService {
	crudDB crudDB = null;

	//This method is used for validating user while adding new user for duplicate id and phone number.
	public int userValidation(userInfo userAddData) {
		int result = -1;
		crudDB = new crudDB();
		try {
			boolean connect = crudDB.connectDB();
			CommonsLogger.printInfo("connection for user validation " + connect);
			if (connect) {
				result = crudDB.userValidation(userAddData);
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in user add service method", e);
		} finally {
			if (crudDB != null) {
				crudDB.disConnectDB();
				crudDB = null;
			}
		}
		return result;
	}

	//This method is used to delete the existing user.
	public int deleteUser(userInfo userDelData) {
		int result = -1;
		crudDB = new crudDB();
		try {
			boolean connect = crudDB.connectDB();
			CommonsLogger.printInfo("connection for deleting user  " + connect);
			if (connect) {
				result = crudDB.deleteUser(userDelData);
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in  deleting user service method", e);
		} finally {
			if (crudDB != null) {
				crudDB.disConnectDB();
				crudDB = null;
			}
		}
		return result;
	}

	//This method is used to update the existing user.
	public int updateUser(userInfo userUpdData) {
		int result = -1;
		crudDB = new crudDB();
		boolean connect = crudDB.connectDB();
		CommonsLogger.printInfo("connection for updating user  " + connect);
		if (connect) {
			try {
				result = crudDB.updateUser(userUpdData);
			} catch (Exception e) {
				CommonsLogger.printError("Error in  updating user service method", e);
			} finally {
				if (crudDB != null) {
					crudDB.disConnectDB();
					crudDB = null;
				}
			}
		}
		return result;
	}

	//This method is used to get user details to pre-fill the modal.
	public userInfo EditUser(userInfo userEditData) {
		userInfo result = null;
		crudDB = new crudDB();
		try {
			boolean connect = crudDB.connectDB();
			CommonsLogger.printInfo("connection for getting user details " + connect);
			if (connect) {
				result = crudDB.getUserInfo(userEditData.getUserid());
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in  getting user details", e);
		} finally {
			if (crudDB != null) {
				crudDB.disConnectDB();
				crudDB = null;
			}
		}
		return result;
	}
	
	//This method is used to get profile details to pre-fill the modal.
	public UserLoginData EditProf(UserLoginData userProfData) {
		UserLoginData result = null;
		crudDB = new crudDB();
		try {
			boolean connect = crudDB.connectDB();
			CommonsLogger.printInfo("connection for getting admin details " + connect);
			if (connect) {
				result = crudDB.getProfInfo(userProfData.getUserid());
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in  getting admin details", e);
		} finally {
			if (crudDB != null) {
				crudDB.disConnectDB();
				crudDB = null;
			}
		}
		return result;
	}

}
