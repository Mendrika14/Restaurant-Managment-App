/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import connection.Postgres;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import javax.servlet.*;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.*;
import metier.AchatService;
import metier.ProduitService;
import model.Produit;

/**
 *
 * @author MON PC
 */
public class AchatProduit extends HttpServlet {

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
        HttpSession session = request.getSession();
        try{
            res=response.getWriter();
            AchatService.save(session.getAttribute("id").toString(),request.getParameter("id"),request.getParameter("qt"),response);  
            ServletContext context=this.getServletContext();
            System.out.println( AchatService.find_achat(session.getAttribute("id").toString()).size()+"     edejdbedbe akpd ");
            if( AchatService.find_achat(session.getAttribute("id").toString()).size()!=0){
                context.setAttribute("isa", AchatService.find_achat(session.getAttribute("id").toString()).size());
            }
            response.sendRedirect("Login");
        }
        catch(Exception a){
            try{
                ServletContext context=this.getServletContext();
                context.setAttribute("boutton", a.getMessage());
                context.setAttribute("id",request.getParameter("id"));
                response.sendRedirect("Login");
            }
            catch(Exception aa){
            }
        }
    }
}
