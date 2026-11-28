/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package fa26.controllers;

import fa26.user.UserDAO;
import fa26.user.UserDTO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "UpdateController", urlPatterns = {"/UpdateController"})
public class UpdateController extends HttpServlet {

    public static final String ERROR = "SearchController";
    public static final String SUCCESS = "SearchController";
    public static final String USER_PAGE = "user.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        try {
            String uID = request.getParameter("uID");
            String name = request.getParameter("name");
            String roleID = request.getParameter("roleID");

            HttpSession session = request.getSession();
            UserDTO loginUser = (UserDTO) session.getAttribute("LOGIN_USER");

            if (loginUser.getuID().equals(uID) && !"AD".equals(roleID)) {
                request.setAttribute("ERROR_MESSAGE", "Cannot change your own role !!");
                request.getRequestDispatcher(url).forward(request, response);
                return;
            }
            UserDAO dao = new UserDAO();
            UserDTO user = new UserDTO(uID, name, roleID, "");
            boolean check = dao.update(user);

            if (check) {
                if (loginUser != null && loginUser.getuID().equals(uID)) {
                    loginUser.setName(name);
                    loginUser.setRoleID(roleID);
                    session.setAttribute("LOGIN_USER", loginUser);

                    if (!"AD".equals(roleID)) {
                        response.sendRedirect(USER_PAGE);
                        return;
                    }
                }
                url = SUCCESS;
            } else {
                request.setAttribute("ERROR_MESSAGE", "Update failed !!!");
            }
        } catch (Exception e) {
            log("Error at UpdateController: " + e.toString());
        }
        request.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
