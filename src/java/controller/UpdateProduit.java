 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import metier.ProduitService;
import model.Produit;

/**
 *
 * @author MON PC
 */
public class UpdateProduit extends HttpServlet {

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
        try{
            res=response.getWriter();

                Produit ao=new Produit(request.getParameter("ida"),request.getParameter("nom"),request.getParameter("description"),Integer.parseInt(request.getParameter("prix")),request.getParameter("tag").toString(),0);
                ProduitService.update(ao);                
                Produit pro=ProduitService.find_produit(request.getParameter("ida")) ;
                request.setAttribute("produit", pro);
                request.setAttribute("mot", "<h5>Mis à jour reussit!</h5>");
                RequestDispatcher dispat =request.getRequestDispatcher("updateProduit.jsp");
                System.out.println("ansnasjn");
                dispat.forward(request, response);
        }
        catch(Exception a){
            try{
                Produit pro=ProduitService.find_produit(request.getParameter("ida")) ;
                request.setAttribute("produit", pro);
                request.setAttribute("mot", "<h6>Mis à jour echec!</h6>");                
                RequestDispatcher dispat =request.getRequestDispatcher("updateProduit.jsp");
                dispat.forward(request, response);        
            }
            catch(Exception az){
                res.print(a.getMessage()+request.getParameter("id"));
            }
        }
    }
}

