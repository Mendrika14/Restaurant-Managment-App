/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Vector;
import javax.servlet.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.*;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import metier.*;
import model.*;

/**
 *
 * @author MON PC
 */
public class LoadFact extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    public void doGet(HttpServletRequest request, HttpServletResponse response){
        try{
            HttpSession session = request.getSession();
            Vector<Achat> list=AchatService.find_achat(session.getAttribute("id").toString());
            System.out.println("TTTTTT   ");
            request.setAttribute("produit", list);
            request.setAttribute("isa", null);
            if(AchatService.get_last_achat(session.getAttribute("id").toString())==null || AchatService.get_last_achat(session.getAttribute("id").toString()).isEqual(LocalDate.now())==false){
                request.setAttribute("but", "<br><br><button style=\"margin-left:375px;\"  class=\"btn\">Passer la commander</button>");
            }
            ServletContext context=this.getServletContext();
            if(context.getAttribute("bou")!=null){
                request.setAttribute("but",context.getAttribute("bou"));
            }
            RequestDispatcher dispat =request.getRequestDispatcher("Facture.jsp");
            dispat.forward(request, response);
        }
        catch(Exception a){
            try{
                request.setAttribute("but", "<h1>"+a.getMessage()+"</h1>");
                RequestDispatcher dispat =request.getRequestDispatcher("Facture.jsp");
                dispat.forward(request, response);
            }
            catch(Exception ao){
           }
        }
    }
}
