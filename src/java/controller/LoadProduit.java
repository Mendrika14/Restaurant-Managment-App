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
import metier.ProduitService;
import model.Produit;

/**
 *
 * @author MON PC
 */
public class LoadProduit extends HttpServlet {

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
            Produit pro=ProduitService.find_produit(request.getParameter("id")) ;
            request.setAttribute("produit", pro);
            RequestDispatcher dispat =request.getRequestDispatcher("updateProduit.jsp");
            dispat.forward(request, response);
        }
        catch(Exception a){
        }
    }
}
