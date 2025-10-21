/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.*;
import javax.servlet.http.HttpServletResponse;
import metier.ClientService;

/**
 *
 * @author PC
 */
public class Inscription extends HttpServlet {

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
        boolean bool=true;
        System.out.println("FETY BE FOANAA");
        String mes="";
        try{
            ClientService.Insert(request.getParameter("email"),request.getParameter("mdp"),request.getParameter("nom"), request.getParameter("prenom"), request.getParameter("age"), request.getParameter("adresse"),request.getParameter("sexe"));
            bool=false;
        }
        catch(Exception az){
            mes=az.getMessage();
            System.out.println(az.getMessage());
        }
        try{
            if(bool==false){
                RequestDispatcher dispat = request.getRequestDispatcher("inscription.jsp?mot=<h5>Inscription Reussit!</h5>");
                dispat.forward(request,response);
            }
            else{
                RequestDispatcher dispat = request.getRequestDispatcher("inscription.jsp?mot=<h6>Inscription Echec!</h6>");
                dispat.forward(request,response);            
            }
        }
        catch(Exception az){
            System.out.println(az.getMessage());
        }
    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    }
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
