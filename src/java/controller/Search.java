/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Vector;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import metier.AchatService;
import metier.ProduitService;
import model.Achat;
import model.Produit;

/**
 *
 * @author PC
 */
public class Search extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    public void doPost(HttpServletRequest request, HttpServletResponse response){
        PrintWriter res=null;
        try{
            res=response.getWriter();
            HttpSession session = request.getSession();
            Vector<Produit> list=ProduitService.get_search(request.getParameter("search").toString());
            request.setAttribute("produit", list);
            RequestDispatcher dispat =request.getRequestDispatcher("resultat.jsp");
            dispat.forward(request, response);
        }
        catch(Exception a){
            res.println(a.getMessage());
        }
    }

}
