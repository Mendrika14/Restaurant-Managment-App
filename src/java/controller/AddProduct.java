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
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import metier.ProduitService;
import model.Produit;

/**
 *
 * @author MON PC
 */
@MultipartConfig(
    fileSizeThreshold=1024*1024*1,
    maxFileSize=1024*1024*10,
    maxRequestSize=1024*1024*100
)
public class AddProduct extends HttpServlet {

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
        PrintWriter out=null;
        boolean verf=true;
        try{
            out=response.getWriter();
            Part filepart=request.getPart("file");
            String filename=filepart.getSubmittedFileName();
            if(filename.contains("jpg") || filename.contains("png") || filename.contains("jpeg")){
                for(Part part:request.getParts()){
                    part.write(this.getServletContext().getRealPath("/")+"images"+filename);
                }
                ProduitService.Insert(request.getParameter("nom"),request.getParameter("description"),request.getParameter("prix"),request.getParameter("tag"));
                verf=false;
                Vector<Produit> list=ProduitService.get_produit();
                 request.setAttribute("produit", list);
                 RequestDispatcher dispat =request.getRequestDispatcher("dashboard.jsp");
                 dispat.forward(request, response);
            }
        }
        catch(Exception a){
            out.println(a.getMessage());
        }
        try{
            if(verf){
                RequestDispatcher dispat =request.getRequestDispatcher("ajoutproduit.jsp?mot=<h6>Insertion echec!</h6>");
                dispat.forward(request, response);
            }
        }
        catch(Exception a){
            out.println(a.getMessage());
        }
    }
}
