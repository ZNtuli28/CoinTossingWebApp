<%-- 
    Document   : start_game
    Created on : 02 Mar 2026, 11:20:16
    Author     : Student
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Start Game Page</title>
    </head>
    <body>
        <h1>Start game</h1>
        
        <%
            //read the computer name from the Deployment Descriptor file
            String compName = pageContext.getServletContext().getInitParameter("comp_name");
            
            //get the user name from the session
            String name = (String)session.getAttribute("name");
            
            %>
            
            
            <p>
                Hello <b> <%=name%> </b. My name is  <b> <%=compName%></b>, your playing companion.
                
                Click <a href="GetTossServlet.do">here</a> to start.
            </p>
    </body>
</html>
