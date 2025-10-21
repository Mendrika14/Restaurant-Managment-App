/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.*;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.*;
import metier.*;
import model.*;
import model.Produit;

/**
 *
 * @author MON PC
 */
public class Validecommande extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    public void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        PrintWriter res=null;
        ServletContext context=this.getServletContext();
        try{
            res=response.getWriter();
            HttpSession session = request.getSession();
            AchatService.commander(session.getAttribute("id").toString()); 
            context.setAttribute("bou","<br><br><h1 style=\"margin:auto;\">Votre commande sera livrer bientot</h1><br>");
            response.sendRedirect("LoadFact");
        }
        catch(Exception a){
            context.setAttribute("bou", a.getMessage());            
            try{
                response.sendRedirect("LoadFact");
            }
            catch(Exception aa){

            }
        }
    }
}
