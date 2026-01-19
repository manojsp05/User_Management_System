/*********************************************
File Header : DbMasterConnection.java
Description : To initiate connection pool and get connection object.
Author : Manoj
Created On : Oct 20,2022
Maintenance History : 
Copyright : iTech Workshop Private Limited 2021-2022
All rights reserved.
**********************************************/

package com.UserManagement.DB;

import java.sql.Connection;
import javax.naming.*;
import javax.sql.DataSource;

import com.UserManagement.Service.CommonsLogger;

public class DbMasterConnection {

	public DbMasterConnection() {

	}

	public Connection getDbMasterConnection() {
		Connection connM = null;
		CommonsLogger.printDebug("Inside DbMasterConnection...");
		CommonsLogger.printWarn("Inside DbMasterConnection...");
		try {
			String sJndiName = "java:jboss/PostgresXADS";
			Context initContext = new InitialContext();
			DataSource dseCP = (DataSource) initContext.lookup(sJndiName);
			connM = dseCP.getConnection();
		} catch (Exception e) {
			CommonsLogger.printError("Error in getDbMasterConnection", e);
			connM = null;
		} finally {
			// Nothing to implement here
		}
		return connM;
	}
}