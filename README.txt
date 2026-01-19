***************************************************************************START***************************************************************************************

Introduction : 


		 Name of Project : UserManagement.

		 Version : 1.0
		
		 Description     : This project is build for users to perform CRUD operations.
				   The user is provided with a login page where he can register and then use 
                                   user id and password to login to homepage and perform Addition,
                                   Updation and Deletion like operations.                                                                                                                  


		 Date            : 13 DEC, 2022

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

Features : 

                1. Register         : This feature allows the user to register to application.

		2. Login            : This feature allows the user to login through the login page using user id and password.

		3. Update Profile   : This feature allows the logged in user to update his details.

		4. Change password  : This feature allows the logged in user to change his password.

                5. Add User         : This feature allows the user to add a new record.

		6. Update user      : This feature allows the user to update a record.

		7. Delete user	    : This feature allows the user to delete a record.

                8. List users       : This feature allows the user to List the records in table.

                9. Searching Record : This feature allows the user to search records using ID,first name, last name, gender,Phone number and email along with a dropdown for each field.	

                10.Sort Record      : This feature allows the user to sort records in ascending or descending order.

		11.Logout           : Allows the user to logout from the application.

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

System Requirements : 
		
		     WildFly 20
 		     JDK 8
		     Browser(Chrome,Mozilla).

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

Installation :
		1. Install eclipse.

		2. Install JDK 8 and set the path in Environment Variables given below.
			* Variable Name : JAVA_HOME
			* Variable Value : D:\Program Files\Java\jdk1.8.0_301
			
		3. Install wildfly 20 Server and set the path in Environment Variables.
			* Variable Name : JBOSS_HOME
			* Variable Value : D:\wildfly-20.0.1.Final
	
		4. Install PostgresSql and Set username and password.
			* Username : postgres
			* Password : postgres

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

Tools/Technologies used : 
			
			Eclipse IDE(Tool)
			JSP, HTML, CSS, JQuery/Ajax, Bootstrap, Java, Postgresql(10.15 port no 5432).

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------
			
Configurations : 

		1. Configure the standalone-full.xml file present in wildfly for generating individual  error, warn, debug and info files and for connection pooling.               
				

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

loading project in eclipse : 

				1. Deploying in eclipse - go to eclipse>>File>>import>>general>>Existing Projects into Workspace>>Browse the path where you have kept the project.  
				
				2. Export the war file to the deployment folder in wildfly.
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

Operation Procedure : 
                        1. Run UserManagement-v1.0-MasterScript.sql and SP_All to set up DB and run UserManagement-v1.0-InsertionScript.sql script to add login credentials into DB.

			2. Start you server by double clicking on standalone-full.bat file present in your wilfdly.

			3. Open in browser http://localhost:8080/UserManagement.

			4. You will be prompted with login page.Enter user id and password and click on login.
			   user id  : Test123
			   password : Test@123	

			5. Once you login,you'll be directed to home page where you can perform CRUD operations(Add user, update profile,change password,delete user, update user,search user).

			6. Once you are done with performing the operations click on the log out provided in the side menu which will take you back to login page.
			

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

Contact Information : 

		     1. manoj@itechws.com
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------
	
Copyright:
  		iTechWorksop Private Limited ,All rights are reserved.

***************************************************************************END******************************************************************************************





