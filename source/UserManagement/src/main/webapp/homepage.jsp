<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="java.sql.*"%>
<%@ page import="java.io.*"%>
<%@page import="com.UserManagement.DB.*,com.UserManagement.bean.*,java.util.*"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="ISO-8859-1">
<title>HomePage</title>
<script src="links/jquery.min.js"></script>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
<script src='https://kit.fontawesome.com/a076d05399.js' crossorigin='anonymous'></script>

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.13.0/css/all.min.css">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css" />

<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery-validate/1.19.5/jquery.validate.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery-validate/1.19.5/additional-methods.min.js"></script>

<link rel="stylesheet" href="homepage.css">

</head>

<body>

	<%
	response.setHeader("Cache-Control", "no-cache,no-store,must-revalidate");
	if (session.getAttribute("userid") == null) {
		response.sendRedirect("/UserManagement/login.html");
	}
	session = request.getSession();
	int fcount = session.getAttribute("fcount") != null ? (int) session.getAttribute("fcount") : 0;
	%>
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@9"></script>
	<script type="text/javascript">
	      //sweet alert for successfull login
	      const Toast = Swal.mixin({
          toast: true,
          position: 'top-end',
          showConfirmButton: false,
          timer: 2000,
               })
          <%if (fcount == 0) {%>
               Toast.fire({
                    icon: 'success',
                    title: 'Logged in successfully'
                    <%session.setAttribute("fcount", 1);%>
                });
          <%}%>
	
	</script>

	<nav class="navbar navbar-expand-lg navbar-light bg-light">
		<div class="container-fluid">
			<a class="navbar-brand" href="/UserManagement/homepage.jsp"><h4 style="color: Blue;">UMS</h4></a>
			<div class="collapse navbar-collapse" id="collapsibleNavbar">
				<ul class="navbar-nav">
					<li class="nav-item dropdown"><a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown"> 
					<% 
					String name=(String)session.getAttribute("name");
					name=name!=null?name:"";
					out.print(name);%>
					</a>
						<ul class="dropdown-menu">
							<li><a class="dropdown-item" onclick="changePassword()">Change Password</a></li>
							<li><a class="dropdown-item" onclick="editProfile()">Edit Profile</a></li>
							<li><a class="dropdown-item" href="#" id="logout" role="button" onclick="vallogout()">Logout</a></li>
						</ul>
					</li>
				</ul>
			</div>
		</div>
	</nav>




<% String userid=(String)session.getAttribute("userid");
   userid=userid!=null?userid:"";%>
<!-- Modal for admin change password -->
	<div class="modal" id="myModal1">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-body">
					<center>
						<h3>Change Password</h3>
					</center>

					<form id="changePassword">
						<input type="hidden" id="userid" name="userid" value="<%out.print(userid);%>">

						<div class="mb-4">
							<label for="opswd" class="form-label">Old Password: 
							<span style="color: red">*</span></label>
							<div class="pwd">
								<input type="password" class="form-control" id="opswd" placeholder="Specify old password" name="opswd" >
								<div class="pswd">
									<span><i class="bi bi-eye-slash" id="togglePassword"></i></span>
								</div>
							</div>
							<div style="height: 1px">
								<span id="invalidPass" style="display: none; color: red">Invalid old password</span>
							</div>
						</div>

						<div class="mb-4">
							<label for="npswd" class="form-label">New Password: 
							<span style="color: red">*</span></label>
							<div class="pwd1">
								<input type="password" class="form-control" id="npswd" placeholder="Specify new password" name="npswd" >
								<div class="pswd1">
									<span><i class="bi bi-eye-slash" id="togglePassword1"></i></span>
								</div>
							</div>
							<div style="height: 1px">
								<span id="samePass" class="" style="display: none; color: red">New password can't be same as old password</span>
							</div>
						</div>

						<div class="mb-4">
							<label for="cpswd" class="form-label">Confirm New Password: <span style="color: red">*</span>
							</label>
							<div class="pwd2">
								<input type="password" class="form-control" id="cpswd" placeholder="Confirm new password" name="cpswd" >
								<div class="pswd2">
									<span><i class="bi bi-eye-slash" id="togglePassword2"></i></span>
								</div>
							</div>
						</div>

						<div class=" mb-3">
							<input type="submit" value="change" class="btn btn-success btn-sm"> 
							<input type="button" value="clear" class="btn btn-warning btn-sm" id="passwordformClear"> 
							<input type="button" value="close" class="btn btn-danger btn-sm" id="passwordformClose">
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>

<!-- Modal for editing admin profile -->
	<div class="modal" id="myModal2">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-body">
					<center>
						<h3>Edit Profile</h3>
					</center>

					<form id="editProf">

						<div class="mb-3">
							<label for="upduserid" class="form-label">User Id: 
							<span style="color: red">*</span></label> 
							<input type="text" class="form-control" id="upduserid" name="upduserid" readonly>
						</div>
						<div class="mb-3">
							<label for="updfname" class="form-label">First Name: 
							<span style="color: red">*</span></label> 
							<input type="text" class="form-control" id="updfname" placeholder="Specify First Name" name="updfname">
						</div>
						<div class="mb-3">
							<label for="updlname" class="form-label">Last Name:</label> 
							<input type="text" class="form-control" id="updlname" placeholder="Specify Last Name" name="updlname">
						</div>
						<div class="mb-3">
							<label for="updpnum" class="form-label">Phone Number: 
							<span style="color: red">*</span></label> 
							<input type="text" class="form-control" id="updpnum" placeholder="Specify Phone Number" name="updpnum" maxlength="10">
							<div style="height: 1px">
								<span id="edpemsg" style="display: none; color: red">phone number already exists</span>
							</div>
						</div>
						<div class="mb-3">
							<label for="updmail" class="form-label">Email: 
							<span style="color: red">*</span></label> 
							<input type="email"	class="form-control" id="updmail" placeholder="Specify Email" name="updmail">
						</div>
						<div class=" mb-3">
							<input type="submit" value="SAVE"  class="btn btn-success btn-sm">
							<input type="button" value="clear" class="btn btn-warning btn-sm" id="editformClear"> 
							<input type="button" value="close" class="btn btn-danger btn-sm" id="editformClose">
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>

	<header>
		<center>
			<h4 class="title">User Management System</h4>
		</center>
	</header>

	<article>

	<button type="button" class="btn btn-primary" onclick="addUser()" style="font-size: 12px; padding: 5px 12px; margin-left: 15px;">
	ADD USER</button>

<!-- Modal to add new user -->
		<div class="modal" id="myModal3">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-body">
						<center>
							<h3>ADD USER</h3>
						</center>

						<form id="addUser">

							<div class="mb-3">
								<label for="addUserid" class="form-label">User Id: <span style="color: red">*</span></label> 
								<input type="text" class="form-control" id="addUserid" placeholder="Specify User Id" name="addUserid">
							</div>
							<span id="uexists" style="display: none; color: red">userID already exists</span>

							<div class="mb-3">
								<label for="addfname" class="form-label">First Name: <span style="color: red">*</span></label> 
								<input type="text" class="form-control" id="addfname" placeholder="Specify First Name" name="addfname">
							</div>
							<div class="mb-3">
								<label for="addlname" class="form-label">Last Name:</label> 
								<input type="text" class="form-control" id="addlname" placeholder="Specify Last Name" name="addlname">
							</div>
							<div class="mb-3">
								Gender:<span style="color: red">*</span>
								<div class="form-check form-check-inline">
									<input class="form-check-input" type="radio" name="inlineRadioOptions" id="inlineRadio1" value="Male">
									<label class="form-check-label" for="inlineRadio1">Male</label>
								</div>
								<div class="form-check form-check-inline">
									<input class="form-check-input" type="radio" name="inlineRadioOptions" id="inlineRadio2" value="Female">
									<label class="form-check-label" for="inlineRadio2">Female</label>
								</div>
								<div class="form-check form-check-inline">
									<input class="form-check-input" type="radio" name="inlineRadioOptions" id="inlineRadio3" value="Other">
									<label class="form-check-label" for="inlineRadio3">Other</label>
								</div>
								<br> <label for="inlineRadioOptions" class="error"
									style="display: none;">Please choose one.</label>
							</div>
							<div class="mb-3">
								<label for="addpnum" class="form-label">Phone Number: <span style="color: red">*</span></label> 
									<input type="text" class="form-control" id="addpnum" placeholder="Specify Phone Number" name="addpnum" maxlength="10">
							</div>
							<span id="pexists" style="display: none; color: red">phone number already exists</span>
							<div class="mb-3">
								<label for="addmail" class="form-label">Email: <span style="color: red">*</span></label> 
								<input type="email"	class="form-control" id="addmail" placeholder="Specify Email" name="addmail">
							</div>
							<div class=" mb-3">
								<input type="submit" value="ADD" class="btn btn-success btn-sm">
								<input type="button" value="clear" class="btn btn-warning btn-sm" id="userformClear"> 
								<input type="button" value="close" class="btn btn-danger btn-sm" id="userformClose">
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>

		<div class="search_table">
			<table class="searchbar table-bordered ">
				<tr>
					<td><label for="searchUserid">UserId:</label></td>
					<td><select name="searchUserid" id="searchUserid">
							<option value="startsWith">SW</option>
							<option value="equals">Eq</option>
							<option value="contains">Con</option>
							<option value="endsWith">EW</option>
					</select></td>
					<td><input type="text" id="searchUseridText"></td>
					<td><label for="searchFname">FirstName:</label></td>
					<td><select name="searchFname" id="searchFname">
							<option value="startsWith">SW</option>
							<option value="equals">Eq</option>
							<option value="contains">Con</option>
							<option value="endsWith">EW</option>
					</select></td>
					<td><input type="text" id="searchFnameText"></td>
					<td><label for="searchLname">LastName:</label></td>
					<td><select name="searchLname" id="searchLname">
							<option value="startsWith">SW</option>
							<option value="equals">Eq</option>
							<option value="contains">Con</option>
							<option value="endsWith">EW</option>
					</select></td>
					<td><input type="text" id="searchLnameText"></td>
					<td><label for="searchGender">Gender:</label></td>
					<td><select name="searchGender" id="searchGender">
							<option value="All">ALL</option>
							<option value="Male">Male</option>
							<option value="Female">Female</option>
							<option value="Other">Other</option>
					</select></td>
				</tr>

				<tr>
					<td><label for="searchPhone">PhoneNumber:</label></td>
					<td><select name="searchPhone" id="searchPhone">
							<option value="startsWith">SW</option>
							<option value="equals">Eq</option>
							<option value="contains">Con</option>
							<option value="endsWith">EW</option>
					</select></td>
					<td><input type="text" id="searchPhoneText"></td>
					<td><label for="searchEmail">Email:</label></td>
					<td><select name="searchEmail" id="searchEmail">
							<option value="startsWith">SW</option>
							<option value="equals">Eq</option>
							<option value="contains">Con</option>
							<option value="endsWith">EW</option>
					</select></td>
					<td><input type="text" id="searchEmailText"></td>
					<td><label for="sortBy">Sort By:</label></td>
					<td><select name="sortBy" id="sortBy">
							<option value="asc">ASC</option>
							<option value="desc">DESC</option>
					</select></td>
					<td><select name="sortByField" id="sortByField">
							<option value="suserId">UserID</option>
							<option value="sfName">FirstName</option>
							<option value="slName">LastName</option>
							<option value="sgEnder">Gender</option>
							<option value="sphoneNum">PhoneNumber</option>
							<option value="seMail">Email</option>
					</select></td>
					<td><input type="button" value="search" class="btn btn-success btn-sm" onclick="searchRecords(1)" id="sbtn"></td>
					<td><input type="submit" value="clear" class="btn btn-danger btn-sm" onclick="searchClear(1)" id="searchClear"></td>
				</tr>
			</table>

		</div>

		<div class="container mt-3 " id="listUsers"></div>

<!-- Modal to update existing user -->
		<div class="modal" id="updateUser">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-body">
						<center>
							<h3>Edit USER</h3>
						</center>

						<form id="editUser">

							<div class="mb-3">
								<label for="editUserid" class="form-label">User Id: <span style="color: red">*</span></label> 
								<input type="text" class="form-control" id="editUserid" placeholder="Specify UserId" name="editUserid" readonly>
							</div>
							<div class="mb-3">
								<label for="editfname" class="form-label">First Name: <span style="color: red">*</span></label> 
								<input type="text" class="form-control" id="editfname" placeholder="Specify FirstName" name="editfname">
							</div>
							<div class="mb-3">
								<label for="editlname" class="form-label">Last Name:</label> 
								<input type="text" class="form-control" id="editlname" placeholder="Specify LastName" name="editlname">
							</div>
							<div class="mb-3">
								Gender:<span style="color: red">*</span>
								<div class="form-check form-check-inline">
									<input class="form-check-input" type="radio" name="editRadioOptions" id="inlineRadio1" value="Male">
									<label class="form-check-label" for="inlineRadio1">Male</label>
								</div>
								<div class="form-check form-check-inline">
									<input class="form-check-input" type="radio" name="editRadioOptions" id="inlineRadio2" value="Female">
									<label class="form-check-label" for="inlineRadio2">Female</label>
								</div>
								<div class="form-check form-check-inline">
									<input class="form-check-input" type="radio" name="editRadioOptions" id="inlineRadio3" value="Other">
									<label class="form-check-label" for="inlineRadio3">Other</label>
								</div>
								<br> <label for="editRadioOptions" class="error"
									style="display: none;">Please choose one.</label>
							</div>
							<div class="mb-3">
								<label for="editpnum" class="form-label">Phone Number: <span style="color: red">*</span></label>
								<input type="text" class="form-control" id="editpnum" placeholder="Specify PhoneNumber" name="editpnum" maxlength="10">
							</div>
							<span id="epexists" style="display: none; color: red">phone number already exists</span>
							<div class="mb-3">
								<label for="editmail" class="form-label">Email: <span style="color: red">*</span></label>
								<input type="email" class="form-control" id="editmail" placeholder="Specify Email" name="editmail">
							</div>
							<div class=" mb-3">
								<input type="submit" value="EDIT" class="btn btn-success btn-sm">
								<input type="button" value="clear" class="btn btn-warning btn-sm" id="updateformClear"> 
								<input type="button" value="close" class="btn btn-danger btn-sm" id="updateformClose">
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
	</article>

	<footer>
		<div class="bg-primary text-white">Copyright © 2022. All rights reserved.</div>
	</footer>
	<script type="text/javascript" src="login.js"></script>
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@9"></script>
	<script type="text/javascript" src="homepage.js"></script>
    <script type="text/javascript">
      searchRecords(1);
    </script>
</body>
</html>