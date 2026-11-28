package fa26.controllers;

import fa26.order.OrderDAO;
import fa26.shopping.Cart;
import fa26.user.UserDTO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "CheckoutController", urlPatterns = {"/CheckoutController"})
public class CheckoutController extends HttpServlet {

    public static final String SUCCESS = "cart.jsp";
    public static final String ERROR = "cart.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR; // mặc định quay lại cart.jsp
        try {
            // Bước 2: kiểm tra session còn hay không
            HttpSession session = request.getSession(false);
            UserDTO loginUser = (session == null) ? null : (UserDTO) session.getAttribute("LOGIN_USER");
            if (session == null || loginUser == null) {
                request.setAttribute("RESPONSE_MESSAGE", "Phiên đăng nhập đã hết hạn, vui lòng đăng nhập lại.");
                url = "login.jsp";
                return;
            }

            // Bước 3: lấy giỏ hàng, kiểm tra giỏ còn hàng không
            Cart cart = (Cart) session.getAttribute("CART");
            if (cart == null || cart.getCart() == null || cart.getCart().isEmpty()) {
                request.setAttribute("RESPONSE_MESSAGE", "Giỏ hàng trống, không thể thanh toán.");
                return;
            }

            OrderDAO dao = new OrderDAO();

            // Bước 4: kiểm tra tồn kho
            String lack = dao.checkStock(cart);
            if (lack != null) {
                request.setAttribute("RESPONSE_MESSAGE", "Không đủ hàng trong kho: " + lack);
                return;
            }

            // Bước 5: insert Order + OrderDetail + update Product (trong 1 transaction)
            boolean check = dao.checkout(loginUser.getuID(), cart);
            if (check) {
                // Bước 6: xóa giỏ hàng và báo cho người dùng
                session.removeAttribute("CART");
                request.setAttribute("RESPONSE_MESSAGE", "Đặt hàng thành công! Cảm ơn bạn đã mua hàng.");
                url = SUCCESS;
            } else {
                request.setAttribute("RESPONSE_MESSAGE", "Thanh toán thất bại, vui lòng thử lại.");
            }
        } catch (Exception e) {
            log("Error at CheckoutController: " + e.toString());
            request.setAttribute("RESPONSE_MESSAGE", "Có lỗi xảy ra: " + e.getMessage());
        } finally {
            request.getRequestDispatcher(url).forward(request, response);
        }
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