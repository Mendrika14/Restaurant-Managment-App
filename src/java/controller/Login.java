/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.*;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Vector;
import javax.servlet.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import metier.ClientService;
import metier.ProduitService;
import metier.*;
import model.*;

/**
 *
 * @author PC
 */
public class Login extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override

     public void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        PrintWriter res=null;
        try{
            res=response.getWriter();
            HttpSession session = request.getSession();
            String ar=ClientService.get_id(request.getParameter("Email"),request.getParameter("Mdp"));
            if(request.getParameter("Email").compareTo("admin")==0 && request.getParameter("Mdp").compareTo("admin")==0){
                session.setAttribute("id", null);
                Vector<Produit> list=ProduitService.get_produit();
                request.setAttribute("produit", list);
                Vector<Achat> lisat=AchatService.find_achat_now("");
                request.setAttribute("date", lisat);
                RequestDispatcher dispat =request.getRequestDispatcher("dashboard.jsp");
                dispat.forward(request, response);                
            }
            
            if(ar!=null){
                session.setAttribute("id", ar);
                Vector<Produit>  list=ProduitService.get_favori();
                request.setAttribute("favori", list);
                String sessionId="";
                Cookie[] cookies = request.getCookies();
                if (cookies != null) {
                    for (int i = 0; i < cookies.length; i++) {
                        if (cookies[i].getName().equals("sessionid")) {
                            sessionId = cookies[i].getValue();
                        }
                    }
                }
                Vector<Produit> lista=ProduitService.get_menu_trier(sessionId);
                request.setAttribute("menu",  lista);
                RequestDispatcher dispat =request.getRequestDispatcher("accueil.jsp");
                dispat.forward(request, response);
//                response.sendRedirect("accueil.jsp");
            }
            else{    
                RequestDispatcher dispat = request.getRequestDispatcher("index.jsp?mot=<h6>Mot de Passe / Nom utilisateur<br/><br/> Incorrect!</h6>");
                dispat.forward(request, response);

            }   
        }
        catch(Exception a){
            res.println(a.getMessage());
        }
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) {
        PrintWriter res=null;
        try{
            res=response.getWriter();
            ServletContext context =this.getServletContext();
            if(context!=null){
                if(context.getAttribute("boutton")!=null && context.getAttribute("id")!=null){
                    request.setAttribute("boutton", context.getAttribute("boutton"));
                    request.setAttribute("id", context.getAttribute("id"));
                }
            }
            HttpSession session = request.getSession();

            if(session.getAttribute("id")==null){
                Vector<Produit> list=ProduitService.get_produit();
                request.setAttribute("produit", list);
                Vector<Achat> lisat=AchatService.find_achat_now("");
                request.setAttribute("date", lisat);
                RequestDispatcher dispat =request.getRequestDispatcher("dashboard.jsp");
                dispat.forward(request, response);                
            }
            else{
                Vector<Produit>  lisata=ProduitService.get_favori();
                request.setAttribute("favori", lisata);
                String sessionId="";
                if(context.getAttribute("isa")!=null){
                    request.setAttribute("isa", context.getAttribute("isa"));
                }
                Cookie[] cookies = request.getCookies();
                if (cookies != null) {
                    for (int i = 0; i < cookies.length; i++) {
                        if (cookies[i].getName().equals("fave")) {
                            sessionId = cookies[i].getValue();
                        }
                    }
                }
                Vector<Produit> lista=ProduitService.get_menu_trier(sessionId);
                System.out.println(sessionId+" efjeifjeijf");
                request.setAttribute("menu",  lista);
                RequestDispatcher dispat =request.getRequestDispatcher("accueil.jsp");
                dispat.forward(request, response);                          
            }
        }
        catch(Exception a){
            res.println(a.getMessage());
        }
    }
}
