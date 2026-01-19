package com.UserManagement.Service;

import java.sql.SQLException;
import com.UserManagement.DB.LoginRegisterDB;
import com.UserManagement.bean.UserLoginData;
import com.UserManagement.Service.CommonsLogger;

public class LoginRegisterService {
	final String secretKey = "iTechWorkshoppvtlmt";
	LoginRegisterDB objLoginRegisterDB = null;

	//This method is used for login validation.
	public int userLoginValidation(UserLoginData pUserLoginData) {
		int bValidate = -1;
		objLoginRegisterDB = new LoginRegisterDB();
		try {
			boolean connect = objLoginRegisterDB.connectDB();
			CommonsLogger.printInfo("connection for login validation " + connect);
			if (connect) {
				String lpassword = objLoginRegisterDB.loginValidation(pUserLoginData);
				if (lpassword.equals(" ")) {
					bValidate = -1;
					CommonsLogger.printInfo("login failed ");
				} else {
					String decryptedPassword = ENCRYPT_DECRYPT.decrypt(lpassword, secretKey);
					// System.out.println("decryptedPassword----" + decryptedPassword);
					if (decryptedPassword.equals(pUserLoginData.getPswd())) {
						bValidate = 0;
						CommonsLogger.printInfo("login successfull ");
					} else {
						bValidate = -1;
						CommonsLogger.printInfo("login failed ");
					}
				}
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in login service method", e);
		} finally {
			if (objLoginRegisterDB != null) {
				objLoginRegisterDB.disConnectDB();
				objLoginRegisterDB = null;
			}
		}
		return bValidate;
	}

	//This method is used for register validation.
	public int userRegisterValidation(UserLoginData objUserRegisterData) {
		int result = -1;
		objLoginRegisterDB = new LoginRegisterDB();
		String encryptedPassword = ENCRYPT_DECRYPT.encrypt(objUserRegisterData.getPswd(), secretKey);
		// System.out.println(encryptedPassword);
		objUserRegisterData.setPswd(encryptedPassword);
		try {
			boolean connect = objLoginRegisterDB.connectDB();
			CommonsLogger.printInfo("connection for admin registeration " + connect);
			if (connect) {
				result = objLoginRegisterDB.RegisterValidation(objUserRegisterData);
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in register service method", e);
		} finally {
			if (objLoginRegisterDB != null) {
				objLoginRegisterDB.disConnectDB();
				objLoginRegisterDB = null;
			}
		}
		return result;
	}

	//This method is used to change admin password.
	public int changePassword(UserLoginData objUserRegisterData) {
		int result = -1;
		try {
			objLoginRegisterDB = new LoginRegisterDB();
			boolean connect = objLoginRegisterDB.connectDB();
			CommonsLogger.printInfo("connection for change password " + connect);
			if (connect) {
				result = objLoginRegisterDB.changePassword(objUserRegisterData);
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in change password service method", e);
		} finally {
			if (objLoginRegisterDB != null) {
				objLoginRegisterDB.disConnectDB();
				objLoginRegisterDB = null;
			}
		}
		return result;
	}

	//This method is used to get full name of logged admin to set in session.
	public String getname(UserLoginData objUserRegisterData) {
		String result = "";
		try {
			objLoginRegisterDB = new LoginRegisterDB();
			boolean connect = objLoginRegisterDB.connectDB();
			CommonsLogger.printInfo("connection for getting name " + connect);
			if (connect) {
				result = objLoginRegisterDB.getName(objUserRegisterData);
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in get name service method", e);
		} finally {
			if (objLoginRegisterDB != null) {
				objLoginRegisterDB.disConnectDB();
				objLoginRegisterDB = null;
			}
		}
		return result;
	}

	//This method is used to edit admin profile.
	public int editProfile(UserLoginData objUserEditData) {
		int result =-1;
		objLoginRegisterDB = new LoginRegisterDB();
		try {
			boolean connect = objLoginRegisterDB.connectDB();
			CommonsLogger.printInfo("connection for editing profile details " + connect);
			if (connect) {
				result = objLoginRegisterDB.editProfile(objUserEditData);
			}
		} catch (Exception e) {
			CommonsLogger.printError("Error in edit profile service method", e);
		} finally {
			if (objLoginRegisterDB != null) {
				objLoginRegisterDB.disConnectDB();
				objLoginRegisterDB = null;
			}
		}
		return result;
	}

}
