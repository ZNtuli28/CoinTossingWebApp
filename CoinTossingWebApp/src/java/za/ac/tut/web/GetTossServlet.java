
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.model.bl.CoinManagementSBLocal;

public class GetTossServlet extends HttpServlet {

    @EJB
    private CoinManagementSBLocal cl;
    
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //keep session alive
        HttpSession session =  request.getSession();
        
        //write code to generate toss, update session and get to a specific JSP
        String toss = cl.getToss();
        
        //update the session
        updateSession(session, toss);
        
        //go to a JSP 
        RequestDispatcher disp = request.getRequestDispatcher("guess_toss.jsp");
        disp.forward(request, response);
        
        
        
        
    }
    
    private void updateSession(HttpSession session, String toss){
        //store the toss in the session
        session.setAttribute("tosses", toss);
    
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    
    
}
