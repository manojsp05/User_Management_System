-- function: Adv search user function (used to get search records using a 6 different search text and sorting order along with dropdown selected values)


CREATE OR REPLACE FUNCTION public.getallusers(
	start integer,
	total integer,
	idopt character varying,
	idtext character varying,
	fnameopt character varying,
	fnametext character varying,
	lnameopt character varying,
	lnametext character varying,
	genopt character varying,
	phoneopt character varying,
	phonetext character varying,
	emailopt character varying,
	emailtext character varying,
	sortby character varying,
	sortbyfield character varying)
    RETURNS TABLE(userid character varying, fname character varying, lname character varying, gender character varying, phonenum character varying, email character varying) 
    LANGUAGE 'plpgsql'
    COST 100
    VOLATILE PARALLEL UNSAFE
    ROWS 1000

AS $BODY$
  
DECLARE 						
query1 varchar;
BEGIN  
    query1 := 'select * from UserInfo WHERE 1=1 ';
	    
        IF(not genOpt LIKE 'All') THEN
				query1 := query1 ||' AND gender like  '|| quote_literal(genOpt);
		
		END IF;
						
		IF(idText IS NOT NULL AND idText<>'') THEN
	        query1 := query1 ||' AND UPPER(userid) LIKE ';
	     
	    	IF(idOpt like 'startsWith') THEN
	    		query1 := query1 || quote_literal(UPPER(idText)||'%');
				  
			ELSIF(idOpt like 'equals') THEN
	    		query1 := query1 || quote_literal(UPPER(idText));
	    	
	    	ELSIF(idOpt like 'contains') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(idText)||'%');
	    		 
	    	  
	    	ELSIF(idOpt like 'endsWith') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(idText));
	    		 	    	  
	    	ELSE 
	    		query1 := query1 || quote_literal(UPPER(idText)||'%');
	    	  
	        END IF;
	    END IF;
		
		IF(fnameText IS NOT NULL AND fnameText<>'') THEN
	        query1 := query1 ||' AND UPPER(fname) LIKE ';
	     
	    	IF(fnameOpt like 'startsWith') THEN
	    		query1 := query1 || quote_literal(UPPER(fnameText)||'%');
				  
			ELSIF(fnameOpt like 'equals') THEN
	    		query1 := query1 || quote_literal(UPPER(fnameText));
	    	
	    	ELSIF(fnameOpt like 'contains') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(fnameText)||'%');
	    		 
	    	  
	    	ELSIF(fnameOpt like 'endsWith') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(fnameText));
	    		 	    	  
	    	ELSE 
	    		query1 := query1 || quote_literal(UPPER(fnameText)||'%');
	    	  
	        END IF;
	    END IF;
		
	    IF(lnameText IS NOT NULL AND lnameText<>'') THEN
	        query1 := query1 ||' AND UPPER(lname) LIKE ';
	     
	    	IF(lnameOpt like 'startsWith') THEN
	    		query1 := query1 || quote_literal(UPPER(lnameText)||'%');
				  
			ELSIF(lnameOpt like 'equals') THEN
	    		query1 := query1 || quote_literal(UPPER(lnameText));
	    	
	    	ELSIF(lnameOpt like 'contains') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(lnameText)||'%');
	    		 
	    	  
	    	ELSIF(lnameOpt like 'endsWith') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(lnameText));
	    		 	    	  
	    	ELSE 
	    		query1 := query1 || quote_literal(UPPER(lnameText)||'%');
	    	  
	        END IF;
	    END IF;
    	
		
        IF(phoneText IS NOT NULL AND phoneText<>'') THEN
	        query1 := query1 ||' AND phonenum LIKE ';
	     
	    	IF(phoneOpt like 'startsWith') THEN
	    		query1 := query1 || quote_literal((phoneText)||'%');
				  
			ELSIF(phoneOpt like 'equals') THEN
	    		query1 := query1 || quote_literal(phoneText);
	    	
	    	ELSIF(phoneOpt like 'contains') THEN
	    		query1 := query1 || quote_literal('%'||phoneText||'%');
	    		 
	    	  
	    	ELSIF(phoneOpt like 'endsWith') THEN
	    		query1 := query1 || quote_literal('%'||phoneText);
	    		 	    	  
	    	ELSE 
	    		query1 := query1 || quote_literal((phoneText)||'%');
	    	  
	        END IF;
	    END IF;
		
	
		IF(emailText IS NOT NULL AND emailText<>'') THEN
	        query1 := query1 ||' AND UPPER(email) LIKE ';
	     
	    	IF(emailOpt like 'startsWith') THEN
	    		query1 := query1 || quote_literal(UPPER(emailText)||'%');
				  
			ELSIF(emailOpt like 'equals') THEN
	    		query1 := query1 || quote_literal(UPPER(emailText));
	    	
	    	ELSIF(emailOpt like 'contains') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(emailText)||'%');
	    		 
	    	  
	    	ELSIF(emailOpt like 'endsWith') THEN
	    		query1 := query1 || quote_literal('%'||UPPER(emailText));
	    		 	    	  
	    	ELSE 
	    		query1 := query1 || quote_literal(UPPER(emailText)||'%');
	    	  
	        END IF;
	    END IF;  
		  	    	  
	      
	       		  
	    query1 := query1 || ' ORDER BY ';
		
		IF(sortByField like 'suserId') THEN
 	    	query1 := query1 ||'userid' ;
 	    
		ELSIF(sortByField like 'sfName') THEN
 	    	 query1 := query1 ||'fname' ;
 	    
 	    ELSIF(sortByField like 'slName') THEN
 	    	 query1 := query1 ||'lname' ;
 	    
		ELSIF(sortByField like 'sgEnder') THEN
 	    	 query1 := query1 ||'gender' ;
 	    
		ELSIF(sortByField like 'sphoneNum') THEN
 	    	 query1 := query1 ||'phonenum' ;
 	    
        ELSIF(sortByField like 'seMail') THEN
 	    	query1 := query1 ||'email' ;
 	    
		ELSE
		    query1 := query1 ||'userid' ;
 	    	  
 	    END IF;	 
 	    	
		
		              
	    	  
	     
        IF(sortBy like 'asc') THEN
  	        query1 := query1 ||' ASC ' ;
  	    	  
        ELSIF(sortBy like 'desc') THEN
   	    	query1 := query1 ||' DESC ';
   	    	  
        ELSE 
            query1 := query1 ||' ASC ' ;
        END IF;
	
			
	    query1 := query1 ||' limit '||total||' OFFSET '||(start-1);	  
		raise notice'query1 %',query1;
RETURN query Execute(query1);	    		
 END  
$BODY$;

---------------------------------------------------------------------------------------------------------------------------------------------------------------