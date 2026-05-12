<%-- 
    Document   : start_session
    Created on : 02 Mar 2026, 11:01:58
    Author     : Student
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Start Session Page</title>
    </head>
    <body>
        <h1>Start session</h1>
        
        <p>
            Please enter your name below.
        </p>
        
        <form action="StartSessionServlet.do" method="POST">
            <table>
                <tr>
                    <td>Name :</td>
                    <td><input type="text" name="name" /> </td>
                    
                </tr>
                
                <tr>
                    <td></td>
                    <td><input type="submit" name="SUBMIT" /> </td>
                    
                </tr>
                
                
            </table>
            
        </form>
    </body>
</html>
