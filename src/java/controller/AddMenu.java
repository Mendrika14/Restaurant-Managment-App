/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.*;
import metier.ProduitService;
import model.Produit;

/**
 *
 * @author MON PC
 */
public class AddMenu extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    {
        PrintWriter res=null;
        try{
            res=response.getWriter();
            ProduitService.insert_menu(request.getParameter("id"),Integer.parseInt(request.getParameter("qt")));            
            response.sendRedirect("Login");
        }
        catch(Exception a){
            try{
                ServletContext context=this.getServletContext();
                context.setAttribute("boutton", a.getMessage());
                context.setAttribute("id",request.getParameter("id"));

               response.sendRedirect("Login");

            }
            catch(Exception ao){
           }
        }
    }

}
