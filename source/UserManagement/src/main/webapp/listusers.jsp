<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@page import="com.UserManagement.DB.*,com.UserManagement.bean.*,java.util.*,com.UserManagement.Service.CommonsLogger"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" href="listusers.css">
</head>

<body>
	<%
	String pageNum = request.getParameter("pageNum");
	pageNum=pageNum!= null ? pageNum : "1";
	int pageid = Integer.parseInt(pageNum);

	String idOpt = request.getParameter("idOpt");
	idOpt=idOpt!= null ? idOpt : "";
	String idText = request.getParameter("idText");
	idText=idText!= null ? idText : "";

	String fnameOpt = request.getParameter("fnameOpt");
	fnameOpt=fnameOpt!= null ? fnameOpt : "";
	String fnameText = request.getParameter("fnameText");
	fnameText=fnameText!= null ? fnameText : "";

	String lnameOpt = request.getParameter("lnameOpt");
	lnameOpt=lnameOpt!= null ? lnameOpt : "";
	String lnameText = request.getParameter("lnameText");
	lnameText=lnameText!= null ? lnameText : "";

	String genOpt = request.getParameter("genOpt");
	genOpt=genOpt!= null ? genOpt : "";

	String phoneOpt = request.getParameter("phoneOpt");
	phoneOpt=phoneOpt!= null ? phoneOpt : "";
	String phoneText = request.getParameter("phoneText");
	phoneText=phoneText!= null ? phoneText : "";

	String emailOpt = request.getParameter("emailOpt");
	emailOpt=emailOpt!= null ? emailOpt : "";
	String emailText = request.getParameter("emailText");
	emailText=emailText!= null ? emailText : "";

	String sortBy = request.getParameter("sortBy");
	sortBy=sortBy!= null ? sortBy : "";
	String sortByField = request.getParameter("sortByField");
	sortByField=sortByField!= null ? sortByField : "";

	//System.out.println("pageid---"+pageid);
	//Restricting 5 records per page
	int total = 5;
	if (pageid == 1) {
		//nothing to implement
	} else {
		pageid = pageid - 1;
		pageid = pageid * total + 1;
	}
	crudDB crud = null;
	List<userInfo> list = null;
	int no_of_pages = 0 ;
	double total_records = 0.0;
	try{
		crud = new crudDB();
	    boolean connect = crud.connectDB();
	    if(connect) {
	    	//Retrieving users from db to display on home page
	          list = crud.getAllUsers(pageid, total, idOpt, idText, fnameOpt, fnameText, lnameOpt, lnameText, genOpt,
			                          phoneOpt, phoneText, emailOpt, emailText, sortBy, sortByField);
	              //System.out.println("all users---"+list.size());
	          total_records = crud.getCount(idOpt, idText, fnameOpt, fnameText, lnameOpt, lnameText, genOpt, phoneOpt,
			                                phoneText, emailOpt, emailText);
  		      no_of_pages = (int) Math.ceil(total_records / 5);
	}
	}catch (Exception e) {
		CommonsLogger.printError("Error in  getting admin details", e);
	} finally {
		if (crud != null) {
			crud.disConnectDB();
			crud = null;
		}
	}
	//System.out.println("num of pages---"+no_of_pages);
	if (list.size() == 0) {
	%><br>
	<h3 style="color:red;"><center>No records found</center></h3>
	<%
	} else {
	%>

	<div id="retrieveUsers">
		<table class="table table-bordered">
			<thead class="table-primary">
				<tr>
					<th style="width: 145px;">User Id</th>
					<th style="width: 190px;">First Name</th>
					<th style="width: 190px;">Last Name</th>
					<th style="width: 10px;">Gender</th>
					<th style="width: 20px;">Phone Number</th>
					<th style="width: 200px;">Email</th>
					<th style="width: 0px;"></th>
					<th style="width: 0px;"></th>
				</tr>
			</thead>
			<tbody>
				<%
				for (userInfo u : list) {
					//System.out.println("---"+u);
				%>
				<tr>
					<td><%=u.getUserid()%></td>
					<td><%=u.getFname()%></td>
					<td><%=u.getLname()%></td>
					<td><%=u.getGender()%></td>
					<td><%=u.getPnum()%></td>
					<td><%=u.getMail()%></td>
					<td><button value="<%=u.getUserid()%>" id="updUserid" onclick="updateUser(this)">
							<i class='fas fa-edit' style='font-size: 17px'></i>
						</button></td>
					<td><button value="<%=u.getUserid()%>" id="delUserid" onclick="deleteUser(this)">
							<i class="fa fa-trash" style='font-size: 17px'></i>
						</button></td>
				</tr>
				<%
				}
				}
				%>
			</tbody>
		</table>
</body>
<div id="pageNo">
	<ul class="pagination justify-content-center">
		<%
		if (no_of_pages == 0) {
		%>

		<%
		} else {
		%>

		<%
		for (int j = 1; j <= no_of_pages; j++) {
		%>

		<li class="page-item"><button class="page-link" value="<%=j%>" id="" onclick="searchRecords(this.value)"><%=j%></button></li>
		<%
		}
		%>

		<%
		}
		%>
	</ul>
</div>
</div>
</html>