/**
 *
 */
 
 //eye function for password field of login form
const tPassword = document.querySelector("#Password");
const lpassword = document.querySelector("#lpswd");

tPassword.addEventListener("click", function () {
       const type = lpassword.getAttribute("type") === "password" ? "text" : "password";
       lpassword.setAttribute("type", type);
       this.classList.toggle("bi-eye");
});  

 
//logout function
function vallogout(){
	  $.ajax({
			url: "LoginRegisterController",
			data:{
				action:"logout"
			},
			success: function(result){
				if(result == 0){
					window.location.href = "/UserManagement/login.html";
				}
    		}
    		});
}

//login function  
function valLog(){
	
	   	var userID= $("#luserid").val().trim();
	    var password= $("#lpswd").val().trim();
	
		$('#luserid').tooltip({
        title: "Specify UserID",
        trigger:"manual"
        });

        $('#lpswd').tooltip({
        title: "Specify password",
        trigger:"manual"
        });

        $("#luserid").click(function(e) {
        $("#luserid").tooltip("hide");
        $("#luserid").css("border-color",""); 
        });

        $("#lpswd").click(function(e) {
        $("#lpswd").tooltip("hide");
        $("#lpswd").css("border-color",""); 
        });
        //validation for empty fields of login form
        if(!userID && !password)
        {
         $('#luserid').tooltip("show"); 
         $("#luserid").css("border", "2px solid red"); 
         $('#lpswd').tooltip("show"); 
         $("#lpswd").css("border", "2px solid red"); 
        }
        else if(!userID)
        {
         $('#luserid').tooltip("show"); 
         $("#luserid").css("border", "2px solid red"); 
        }
        else if(!password)
        {
         $('#lpswd').tooltip("show"); 
         $("#lpswd").css("border", "2px solid red"); 
        }
        else {
             $.ajax({
			       url: "LoginRegisterController",
			       type : "POST",
			       data:{
			      	    luserid:userID,
				        lpswd:password,
				        action:"login"
			       },
			       success: function(result){
				                    if(result == 0){
				                         window.location.href = "/UserManagement/homepage.jsp";
				                                   }
				                    else{ 
					                     $("#msg").css('display','block');
					                     $("#luserid").val('');
                                         $("#lpswd").val('');
				                        }
    		       },
    	          });
             }
}

//sign up function 
function valSignUp(){

    var userID= $("#userid").val().trim();
	var Fname= $("#fname").val().trim();
	var Lname= $("#lname").val().trim();
	var Pnum= $("#pnum").val().trim();
	var Mail= $("#mail").val().trim();
	var Pswd= $("#pswd").val().trim();
	var Cpswd= $("#cpswd").val().trim();
    //phone number validation
    var vpnum=/[6-9]{1}[0-9]{9}$/.test(Pnum)
    //email validation
    var vmail=/^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9]+(?:\.[a-zA-Z0-9]+)*$/.test(Mail)
    
    var i=0;
    
    if(userID.length==0){
       document.getElementById("imsg").innerHTML="userid cannot be empty";
       document.getElementById("userid").style.border="1px solid red";
       ++i
                        }
    if(Fname.length==0){
       document.getElementById("nmsg").innerHTML="Firstname cannot be empty";
       document.getElementById("fname").style.border="1px solid red";
       ++i
                       }
     
    if(vpnum==false){
	   document.getElementById("pmsg").innerHTML="invalid phone number";
	   document.getElementById("pnum").style.border="1px solid red";
       ++i
                    }
       
    if(vmail==false){
	   document.getElementById("emsg").innerHTML="invalid mailId";
	   document.getElementById("mail").style.border="1px solid red";
      ++i
                    }	
 
    if(Pswd.length==0){
       document.getElementById("pdmsg").innerHTML="fill the password";
       document.getElementById("pswd").style.border="1px solid red";
       ++i
                      }
    if(Cpswd.length==0){
       document.getElementById("cpdmsg").innerHTML="fill the password";
       document.getElementById("cpswd").style.border="1px solid red";
       ++i
                       }  
    if(Pswd!=Cpswd){
       document.getElementById("cpdmsg").innerHTML="password mismatch";
       document.getElementById("cpswd").style.border="1px solid red";
       ++i
                    }
    if(i>0){
       return false
   }
   else{
	//console.log("----------------");
     $.ajax({
			url: "LoginRegisterController",
			type : "POST",
			crossDomain: true,
			data:{
				userid:userID,
				fname:Fname,
				lname:Lname,
				pnum:Pnum,
				mail:Mail,
				pswd:Pswd,
				cpswd:Cpswd,
				action:"register"
				
			},
			success: function(result){
				if(result == 0){
				    $('#myModal').modal('toggle');
				    	$(function() {
	                          swal.fire({
	                          title: 'Success!',
	                          text: "Successfully Registered",
	                          icon: "success",
	                          showConfirmButton: false,
	                          timer: 2000
	                        }).then(function (result) {
	                    if (result.dismiss === swal.DismissReason.timer) {
	                                window.location.href = "/UserManagement/login.html";
	                        }
	                });
		            });
				}else if(result==1){
					 $("#umsg").text('userid exist');
				     $("#pemsg").text('');
				     $(".error").text('');
				     $("#userid").css("border", "1px solid red");
				     $("#pnum").css("border-color","");
				     	 
				}else if(result==2){
					 $("#pemsg").text('phonenum exist');
				     $(".error").text('');
			         $("#umsg").text('');
			         $("#pnum").css("border", "1px solid red");
			         $("#userid").css("border-color","");
			       
				}
				else if(result==3){
					 $("#umsg").text('userid exist');
					 $("#pemsg").text('phonenum exist');
					 $(".error").text('');
					 $("#userid").css("border", "1px solid red");
					 $("#pnum").css("border", "1px solid red");
					 $("#fname").css("border-color","");
					 $("#mail").css("border-color","");
					 $("#pswd").css("border-color","");
					 $("#cpswd").css("border-color","");
					
				}
    		}
    		
			 });
}
}

//clear function for login form
function lclear(){
   $("#luserid").val('');
   $("#lpswd").val('');
   $("#msg").css('display','none');
   $("#luserid").tooltip("hide");
   $("#luserid").css("border-color","");
   $("#lpswd").tooltip("hide");
   $("#lpswd").css("border-color","");
}

//clear function for sign up form
function sclear(){
   $(".form-control").val('');
   $(".error").text('');
   $("#umsg").text('');
   $("#pemsg").text('');
   $(".form-control").css("border-color","");
}

//function to close signup modal
function sclose(){
   $(".form-control").val('');
   $(".error").text('');
   $("#umsg").text('');
   $("#pemsg").text('');
   $(".form-control").css("border-color","");
   $('#myModal').modal('toggle');
}

//function to open signup modal
function openModal(){
   $(".form-control").val('');
   $(".error").text('');
   $("#umsg").text('');
   $("#pemsg").text('');
   $(".form-control").css("border-color","");
   $('#myModal').modal('show');
}