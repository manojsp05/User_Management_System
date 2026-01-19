
--+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++--
-- Database : UserManagement                                           --
--+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++--

DROP DATABASE IF EXISTS "UserManagement";

CREATE DATABASE "UserManagement" 
     WITH
     TEMPLATE = template0 
     ENCODING = 'UTF8' 
     LOCALE = 'English_United States.1252';	
---------------------------------------------------------------------------------------------------------------------------------------------------------------

--+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++--
-- Table: 1 , userdetails table to store user id,first name,last name,phone number,email and password   --
--+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++--

DROP TABLE IF EXISTS public.userdetails;

CREATE TABLE public.userdetails (
    userid character varying(30),
    fname character varying(40),
    lname character varying(20),
    phonenum character varying(10),
    email character varying(30),
    password character varying(30)
);
---------------------------------------------------------------------------------------------------------------------------------------------------------------

--+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++--
-- Table: 2 , userinfo table to store user details            --
--+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++--

DROP TABLE IF EXISTS public.userinfo;

CREATE TABLE public.userinfo (
    userid character varying(30),
    fname character varying(40),
    lname character varying(20),
    gender character varying(10),
    phonenum character varying(10),
    email character varying(30)
);
---------------------------------------------------------------------------------------------------------------------------------------------------------------

