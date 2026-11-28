/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package fa26.controllers;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MainController extends HttpServlet {

    public static final String WELCOME_PAGE = "login.jsp";
    public static final String LOGIN = "Login";
    public static final String LOGIN_CONTROLLER = "LoginController";

    public static final String SEARCH = "Search";
    public static final String SEARCH_CONTROLLER = "SearchController";

    public static final String DELETE = "Delete";
    public static final String DELETE_CONTROLLER = "DeleteController";

    public static final String LOGOUT = "Logout";
    public static final String LOGOUT_CONTROLLER = "LogoutController";

    public static final String UPDATE = "Update";
    public static final String UPDATE_CONTROLLER = "UpdateController";

    public static final String CREATE = "Create";
    public static final String CREATE_CONTROLLER = "CreateController";

    public static final String UPDATE_STATUS = "UpdateStatus";
    public static final String UPDATE_STATUS_CONTROLLER = "UpdateStatusController";

    public static final String SHOPPING = "Shopping";
    public static final String SHOPPING_CONTROLLER = "ShoppingController";

    public static final String ADD = "Add";
    public static final String ADD_CONTROLLER = "AddController";

    public static final String VIEW = "View";
    public static final String VIEW_CART_PAGE = "cart.jsp";

    public static final String EDIT = "Edit";
    public static final String EDIT_CONTROLLER = "EditController";

    public static final String REMOVE = "Remove";
    public static final String REMOVE_CONTROLLER = "RemoveController";

    public static final String CHECKOUT = "Checkout";
    public static final String CHECKOUT_CONTROLLER = "CheckoutController";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = WELCOME_PAGE;
        try {
            String action = request.getParameter("action");
            if (LOGIN.equals(action)) {
                url = LOGIN_CONTROLLER;
            } else if (SEARCH.equals(action)) {
                url = SEARCH_CONTROLLER;
            } else if (DELETE.equals(action)) {
                url = DELETE_CONTROLLER;
            } else if (LOGOUT.equals(action)) {
                url = LOGOUT_CONTROLLER;
            } else if (UPDATE.equals(action)) {
                url = UPDATE_CONTROLLER;
            } else if (CREATE.equals(action)) {
                url = CREATE_CONTROLLER;
            } else if (UPDATE_STATUS.equals(action)) {
                url = UPDATE_STATUS_CONTROLLER;
            } else if (SHOPPING.equals(action)) {
                url = SHOPPING_CONTROLLER;
            } else if (ADD.equals(action)) {
                url = ADD_CONTROLLER;
            } else if (VIEW.equals(action)) {
                url = VIEW_CART_PAGE;
            } else if (EDIT.equals(action)) {
                url = EDIT_CONTROLLER;
            } else if (REMOVE.equals(action)) {
                url = REMOVE_CONTROLLER;
            } else if (CHECKOUT.equals(action)) {
                url = CHECKOUT_CONTROLLER;
            }

        } catch (Exception e) {
            log("Error at MainController: " + e.toString());
        } finally {
            request.getRequestDispatcher(url).forward(request, response);
        }
    }

// <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
