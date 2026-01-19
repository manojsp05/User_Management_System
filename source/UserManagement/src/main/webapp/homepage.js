/**
 * 
 */
        //sweet Alert
	   	const Toast1 = Swal.mixin({
          toast: true,
          showConfirmButton: false,
          timer: 2000,
        })	

       //eye function for password fields in change password modal
       
        const togglePassword = document.querySelector("#togglePassword");
        const password = document.querySelector("#opswd");
        togglePassword.addEventListener("click", function () {
        const type = password.getAttribute("type") === "password" ? "text" : "password";
        password.setAttribute("type", type);
        this.classList.toggle("bi-eye");
        }); 
        
        const togglePassword1 = document.querySelector("#togglePassword1");
        const password1 = document.querySelector("#npswd");
        togglePassword1.addEventListener("click", function () {
        const type = password1.getAttribute("type") === "password" ? "text" : "password";
        password1.setAttribute("type", type);
        this.classList.toggle("bi-eye");
        });
        
        const togglePassword2 = document.querySelector("#togglePassword2");
        const password2 = document.querySelector("#cpswd");
        togglePassword2.addEventListener("click", function () {
        const type = password2.getAttribute("type") === "password" ? "text" : "password";
        password2.setAttribute("type", type);
        this.classList.toggle("bi-eye");
        });


//validation plugin for change password modal.
var passwordValidator=$("#changePassword").validate({
     highlight: function(element, errorClass) {
        $(element).css("border", "1px solid red");
      }, 
     unhighlight: function(element, errorClass) {
      $(element).css("border-color","");
       },
     rules: {
       opswd: {
         required: {
           depends:function(){
             $(this).val($.trim($(this).val()));
             return true;
        }
      },
     },
     npswd:{
	   required: {
         depends:function(){
           $(this).val($.trim($(this).val()));
           return true;
        }
       },
     },
     cpswd:{
	   required: {
         depends:function(){
           $(this).val($.trim($(this).val()));
           return true;
        }
       },
	  equalTo:"#npswd",
    },
   },
   messages: {
     opswd: {
         required: "Fill old password",
            },
     npswd: {
         required: "Fill new password ",
            },
     cpswd:{
	     required: "confirm new password",
	     equalTo:"password mismatch"
           },
   }, submitHandler: function(form) { 
         $.ajax({
			url: "LoginRegisterController",
			data: $(form).serialize()+"&action=changePassword",
			success: function(result){
				if(result == 0){
				$('#myModal1').modal('toggle');
	                Toast.fire({
                    icon: 'success',
                    title: 'password changed successfully'
   	                        }).then(function (result) {
	                    if (result.dismiss === swal.DismissReason.timer) {
	              				vallogout();
	                        }
	                });
		           			 }
				else if(result == 1){
					$("#invalidPass").css('display','block');
					$("#samePass").css('display','none');
					$("#opswd").css("border", "1px solid red");
					$("#npswd").css("border-color","");	
				}
				else if(result == 2){
					$("#samePass").css('display','block');
					$("#invalidPass").css('display','none');
					$("#npswd").css("border", "1px solid red");
					$("#opswd").css("border-color","");	
				}
    		}
    		});
    }
});


//validation plugin for add new user modal.
 jQuery.validator.addMethod("phoneval", function(value, element) {
  return this.optional( element ) || /^[6-9]{1}[0-9]{9}$/.test( value );
}, 'phone number should contain 10digits only'); 


var validator=$("#addUser").validate({
     highlight: function(element, errorClass) {
        $(element).css("border", "1px solid red");
      }, 
     unhighlight: function(element, errorClass) {
      $(element).css("border-color","");
      },
   rules: {
     addUserid: {
       required: {
         depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
                           }
                 },
               },
     addfname: {
       required: {
         depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
                           }
                 },
               },
     addpnum: {
       required: {
         depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
                           }
                  },
         phoneval:true,
              },
     inlineRadioOptions:{
	  required:true,
     },
     addmail:{
	   required: {
         depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
                           }
                  },
	   email:true
              },
  },
   messages: {
     addUserid: {
         required: "userID cannot be empty",
         },
     addfname: {
         required: "FirstName cannot be empty ",
         },
     addpnum:{
	     required: "PhoneNumber cannot be empty ",
         },
     addmail:{
	     required: "mailID cannot be empty ",
             },
     inlineRadioOptions:{
	     required:"Please choose one.",
   },
   }, submitHandler: function(form) { 
    var Gender=$('input[name="inlineRadioOptions"]:checked').val();
    $.ajax({
      url: "crudController",
   	  type: 'POST',
	  data: $(form).serialize()+"&action=add&gender="+Gender,
	  success: function(result){
					if(result == 0){
					 $('#myModal3').modal('toggle');
				    	$(function() {
	                       Toast1.fire({
                              icon: 'success',
                              title: 'user added successfully'
	                        }).then(function (result) {
	             if (result.dismiss === swal.DismissReason.timer) {
	                           //  window.location.href = "/UserManagement/homepage.jsp";
							   location.reload();
	                        }
	                });
		            });
				}else if(result==1){
					$("#uexists").css('display','block');
					$("#pexists").css('display','none');
				    $("#addUserid").css("border", "1px solid red");
				    $("#addpnum").css("border-color","");	
				}else if(result==2){
					$("#pexists").css('display','block');
					$("#uexists").css('display','none');
				    $("#addpnum").css("border", "1px solid red");
	                $("#addUserid").css("border-color","");
				}
				else if(result==3){
					$("#uexists").css('display','block');
					$("#pexists").css('display','block');
					$("#addUserid").css("border", "1px solid red");
				    $("#addpnum").css("border", "1px solid red");
				}
    		}
			});
    }
});

//function to open add user modal.
function addUser(){
   $("#myModal3").modal('show');
    validator.resetForm();
    $('input[name="inlineRadioOptions"]').prop('checked', false);
    $("#uexists").css('display','none');
    $("#pexists").css('display','none');
    $(".form-control").val('');
}

//function to clear add user modal.
$("#userformClear").click(function() {
    validator.resetForm();
    $('input[name="inlineRadioOptions"]').prop('checked', false);
    $("#uexists").css('display','none');
    $("#pexists").css('display','none');
    $(".form-control").val('');
}); 

//function to close add user modal.
$("#userformClose").click(function() {
    validator.resetForm();
    $('input[name="inlineRadioOptions"]').prop('checked', false);
    $("#uexists").css('display','none');
    $("#pexists").css('display','none');
    $(".form-control").val('');
    $('#myModal3').modal('toggle');
}); 

//function to open change Password modal.
function changePassword(){
      $("#myModal1").modal('show');
      passwordValidator.resetForm();
      $("#invalidPass").css('display','none');
      $("#samePass").css('display','none');
      $(".form-control").val('');
}

//function to clear change Password modal.
$("#passwordformClear").click(function() {
      passwordValidator.resetForm();
      $("#invalidPass").css('display','none');
      $("#samePass").css('display','none');
      $(".form-control").val('');
}); 

//function to close change Password modal.
$("#passwordformClose").click(function() {
      passwordValidator.resetForm();
      $("#invalidPass").css('display','none');
      $("#samePass").css('display','none');
      $(".form-control").val('');
      $('#myModal1').modal('toggle');
}); 



$("#editformClear").click(function() {
    eprofvalidator.resetForm();
    $("#edpemsg").css('display','none');
    $("#updfname").val('');
    $("#updlname").val('');
    $("#updpnum").val('');
    $("#updmail").val('');
}); 


$("#editformClose").click(function() {
    eprofvalidator.resetForm();
    $("#edpemsg").css('display','none');
    $('#myModal2').modal('toggle');
});

$("#updateformClear").click(function() {
    evalidator.resetForm();
    $('input[name="editRadioOptions"]').prop('checked', false);
    $("#epexists").css('display','none');
    $("#editfname").val('');
    $("#editlname").val('');
    $("#editpnum").val('');
    $("#editmail").val('');
}); 

$("#updateformClose").click(function() {
    evalidator.resetForm();
    $("#epexists").css('display','none');
    $('#updateUser').modal('toggle');
});

//function to delete existing user.
function deleteUser(e){
               Swal.fire({
                         title: 'Are you sure?',
                         text: "You won't be able to revert this!",
                         showCancelButton: true,
                         confirmButtonColor: '#3085d6',
                         cancelButtonColor: '#d33',
                         confirmButtonText: 'Yes, delete it!'
                         }).then((result) => {
                      if (result.isConfirmed) {
                         var delUserid=e.value;
			             $.ajax({
			                    url: "crudController",
			                    data:{
				                     duserid:delUserid,
				                     action:"delete"
			                         },
			                    success: function(result){
				                if(result == 1){
                                    location.reload();
				                               }
    		                                             }
    		                    });
                           }        
                           })
}


//function to load details of existing user.
function updateUser(e){
    var updUserid= e.value;
    $("#updateUser").modal('show');
    evalidator.resetForm();
    $("#epexists").css('display','none');
	$.ajax({
			type : 'post',
			url: "crudController",
			data : {
				updUserid: updUserid,
				action:"getUserInfo"
			},
			success: function(userInfo){
			  $("#editUserid").val(userInfo.userid);
		      $("#editfname").val(userInfo.fname);
              $("#editlname").val(userInfo.lname);
              $("#editpnum").val(userInfo.pnum);
              $("#editmail").val(userInfo.mail);
		   if(userInfo.gender=='Male')	{
			 $('input:radio[name=editRadioOptions]').val(['Male']);
		   }
		   else if(userInfo.gender=='Female')	{
			 $('input:radio[name=editRadioOptions]').val(['Female']);
		   }
		   else if(userInfo.gender=='Other')	{
			 $('input:radio[name=editRadioOptions]').val(['Other']);
		   }		
    		}
    	});
}

//validation plugin for edit user modal.
jQuery.validator.addMethod("phoneval", function(value, element) {
  return this.optional( element ) || /^[6-9]{1}[0-9]{9}$/.test( value );
}, 'phone number should contain 10digits only'); 

var evalidator=$("#editUser").validate({
     highlight: function(element, errorClass) {
        $(element).css("border", "1px solid red");
      }, 
     unhighlight: function(element, errorClass) {
      $(element).css("border-color","");
      },
     rules: {
       editUserid: {
         required: {
          depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
           }
         },
       },
       editfname: {
         required: {
          depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
           }
          },
      },
      editpnum: {
         required: {
          depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
          }
         },
         phoneval:true,
      },
      editRadioOptions:{
	     required:true,
       },
      editmail:{
	    required: {
          depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
          }
        },
	    email:true
       },
     },
   messages: {
     editUserid: {
         required: "userID cannot be empty",
         },
     editfname: {
         required: "FirstName cannot be empty ",
         },
     editpnum:{
	     required: "PhoneNumber cannot be empty ",
        },
     editmail:{
	    required: "mailID cannot be empty ",
        },
     editRadioOptions:{
	    required:"Please choose one.",
      },
   }, submitHandler: function(form) { 
	var Gender=$('input[name="editRadioOptions"]:checked').val();
    $.ajax({
      url: "crudController",
   	  type: 'POST',
	  data: $(form).serialize()+"&action=update&gender="+Gender,
	  success: function(result){
				if(result == 0){
					 $("#updateUser").modal('toggle');
				     $(function() {
	                       Toast1.fire({
                                 icon: 'success',
                                 title: 'user updated successfully'
	                        }).then(function (result) {
	                    if (result.dismiss === swal.DismissReason.timer) {
	                              //  window.location.href = "/UserManagement/homepage.jsp";
									location.reload();
	                        }
	                });
		            });
				   }else if(result==1){
					  $("#epexists").css('display','block');
				      $("#editpnum").css("border", "1px solid red");
				}
    		   }
			});
    }
});

//function to load details of existing admin.
function editProfile(){
	 $("#myModal2").modal('show');
     var udUserid= $("#userid").val();
     eprofvalidator.resetForm();
     $("#edpemsg").css('display','none');
	 $.ajax({
			type : 'post',
			url: "crudController",
			data : {
				udUserid: udUserid,
				action:"getProfileInfo"
			},
			success: function(UserLoginData){
		       $("#upduserid").val(UserLoginData.userid);
		       $("#updfname").val(UserLoginData.fname);
               $("#updlname").val(UserLoginData.lname);
               $("#updpnum").val(UserLoginData.pnum);
               $("#updmail").val(UserLoginData.mail);
    		}
    		});
}



//validation plugin for editing admin profile modal.
 jQuery.validator.addMethod("phoneval", function(value, element) {
  return this.optional( element ) || /^[6-9]{1}[0-9]{9}$/.test( value );
}, 'phone number should contain 10digits only'); 


var eprofvalidator=$("#editProf").validate({
     highlight: function(element, errorClass) {
        $(element).css("border", "1px solid red");
      }, 
     unhighlight: function(element, errorClass) {
        $(element).css("border-color","");
     },
     rules: {
     updfname: {
        required: {
          depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
          }
        },
      },
      updpnum: {
        required: {
          depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
        }
    },
         phoneval:true,
     },
     updmail:{
	   required: {
         depends:function(){
            $(this).val($.trim($(this).val()));
            return true;
        }
    },
	email:true
   },
  },
  messages: {
     updfname: {
         required: "FirstName cannot be empty ",
         },
     updpnum:{
	     required: "PhoneNumber cannot be empty ",
         },
     updmail:{
	     required: "mailID cannot be empty ",
       },
   }, submitHandler: function(form) { 
    $.ajax({
      url: "LoginRegisterController",
   	  type: 'POST',
			data: $(form).serialize()+"&action=editProfile",
			success: function(result){
					if(result == 0){
					$("#myModal2").modal('toggle');
				    	$(function() {
	                       Toast.fire({
                              icon: 'success',
                              title: 'profile updated successfully'
	                        }).then(function (result) {
	                    if (result.dismiss === swal.DismissReason.timer) {
	                              //  window.location.href = "/UserManagement/homepage.jsp";
									location.reload();
	                        }
	                });
		            });
				}else if(result==1){
					$("#edpemsg").css('display','block');
				    $("#updpnum").css("border", "1px solid red");
				}
    		}
			});
    }
});





//function to search records.
function searchRecords(pageNum){

	var idOpt=$('#searchUserid').val().trim();
	var idText=$("#searchUseridText").val().trim();

	var fnameOpt=$('#searchFname').val().trim();
	var fnameText=$("#searchFnameText").val().trim();
	
	var lnameOpt=$('#searchLname').val().trim();
	var lnameText=$("#searchLnameText").val().trim();
	
	var genOpt=$('#searchGender').val().trim();
	
	var phoneOpt=$('#searchPhone').val().trim();
	var phoneText=$("#searchPhoneText").val().trim();
	
	var emailOpt=$('#searchEmail').val().trim();
	var emailText=$("#searchEmailText").val().trim();
	
	var sortBy=$('#sortBy').val().trim();
	var sortByField=$("#sortByField").val().trim();
	
	$.ajax({
			url: "listusers.jsp",
			data : {
				pageNum: pageNum,
				idOpt: idOpt,
				idText: idText,
				fnameOpt:fnameOpt,
				fnameText:fnameText,
				lnameOpt:lnameOpt,
				lnameText:lnameText,
				genOpt:genOpt,
				phoneOpt:phoneOpt,
				phoneText:phoneText,
				emailOpt:emailOpt,
				emailText:emailText,
				sortBy:sortBy,
				sortByField:sortByField
			},
			success: function(data){
				$("#listUsers").html(data);
    		}
    		});
}

//function to clear search fields.
function searchClear(pageNum){
   $('#searchGender').prop('selectedIndex',0);

   $("#searchUseridText").val('');
   $('#searchUserid').prop('selectedIndex',0);

   $("#searchFnameText").val('');
   $('#searchFname').prop('selectedIndex',0);

   $("#searchLnameText").val('');
   $('#searchLname').prop('selectedIndex',0);

   $("#searchPhoneText").val('');
   $('#searchPhone').prop('selectedIndex',0);

   $("#searchEmailText").val('');
   $('#searchEmail').prop('selectedIndex',0);

   $('#sortBy').prop('selectedIndex',0);
   $('#sortByField').prop('selectedIndex',0);

    var idOpt=$('#searchUserid').val().trim();
	var idText=$("#searchUseridText").val().trim();

	var fnameOpt=$('#searchFname').val().trim();
	var fnameText=$("#searchFnameText").val().trim();
	
	var lnameOpt=$('#searchLname').val().trim();
	var lnameText=$("#searchLnameText").val().trim();
	
	var genOpt=$('#searchGender').val().trim();
	
	var phoneOpt=$('#searchPhone').val().trim();
	var phoneText=$("#searchPhoneText").val().trim();
	
	var emailOpt=$('#searchEmail').val().trim();
	var emailText=$("#searchEmailText").val().trim();
	
	var sortBy=$('#sortBy').val().trim();
	var sortByField=$("#sortByField").val().trim();

	$.ajax({
			url: "listusers.jsp",
				data : {
				pageNum: pageNum,
				idOpt: idOpt,
				idText: idText,
				fnameOpt:fnameOpt,
				fnameText:fnameText,
				lnameOpt:lnameOpt,
				lnameText:lnameText,
				genOpt:genOpt,
				phoneOpt:phoneOpt,
				phoneText:phoneText,
				emailOpt:emailOpt,
				emailText:emailText,
				sortBy:sortBy,
				sortByField:sortByField
			},
			success: function(data){
				$("#listUsers").html(data);
    		}
    		});
}