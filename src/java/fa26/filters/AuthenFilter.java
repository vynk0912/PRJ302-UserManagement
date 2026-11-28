package fa26.filters;

import fa26.user.UserDTO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(filterName = "AuthenFilter", urlPatterns = {"/*"})
public class AuthenFilter implements Filter {

    private static final boolean debug = true;
    private List<String> USER_RESOURCE;
    private List<String> ADMIN_RESOURCE;
    private List<String> NON_AUTHEN_RESOURCE;
    private static final String US = "US";
    private static final String AD = "AD";
    private static final String LOGIN_PAGE = "login.jsp";

    private FilterConfig filterConfig = null;

    public AuthenFilter() {
        USER_RESOURCE = new ArrayList<>();
        USER_RESOURCE.add("user.jsp");

        ADMIN_RESOURCE = new ArrayList<>();
        ADMIN_RESOURCE.add("admin.jsp");
        ADMIN_RESOURCE.add("user.jsp");

        NON_AUTHEN_RESOURCE = new ArrayList<>();
        NON_AUTHEN_RESOURCE.add("login.html");
        NON_AUTHEN_RESOURCE.add("login.jsp");
        // KHÔNG cho MainController vào đây nữa để kiểm soát action bên dưới
        NON_AUTHEN_RESOURCE.add(".png");
        NON_AUTHEN_RESOURCE.add(".jpg");
        NON_AUTHEN_RESOURCE.add(".gif");
        NON_AUTHEN_RESOURCE.add("shopping.html");
        NON_AUTHEN_RESOURCE.add("shopping.jsp");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        try {
            HttpServletRequest req = (HttpServletRequest) request;
            HttpServletResponse res = (HttpServletResponse) response;
            String uri = req.getRequestURI();
            int index = uri.lastIndexOf("/");
            String resource = uri.substring(index + 1);

            // Xử lý riêng cho MainController để check action
            if (uri.endsWith("MainController")) {
                String action = req.getParameter("action");
                // Các action công khai không cần đăng nhập
                if (action == null || action.equals("Login") || action.equals("Search")
                        || action.equals("Shopping") || action.equals("Add") || action.equals("View")) {
                    chain.doFilter(request, response);
                    return;
                } else {
                    // Các action yêu cầu đăng nhập (Delete, Update, Checkout, v.v.)
                    HttpSession session = req.getSession(false);
                    if (session == null || session.getAttribute("LOGIN_USER") == null) {
                        res.sendRedirect(LOGIN_PAGE);
                        return;
                    } else {
                        // Kiểm tra xem nếu là action nhạy cảm thì user phải có quyền AD
                        UserDTO loginUser = (UserDTO) session.getAttribute("LOGIN_USER");
                        if (("Delete".equals(action) || "Update".equals(action) || "UpdateStatus".equals(action))
                                && !"AD".equals(loginUser.getRoleID())) {
                            res.sendRedirect(LOGIN_PAGE);
                            return;
                        }
                        chain.doFilter(request, response);
                        return;
                    }
                }
            }
            boolean checkContain = false;
            for (String value : NON_AUTHEN_RESOURCE) {
                if (uri.contains(value)) {
                    checkContain = true;
                    break;
                }
            }

            if (checkContain) {
                chain.doFilter(request, response);
            } else {
                HttpSession session = req.getSession(false);
                if (session == null || session.getAttribute("LOGIN_USER") == null) {
                    res.sendRedirect(LOGIN_PAGE);
                } else {
                    UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
                    String roleID = user.getRoleID();

                    if (AD.equals(roleID) && ADMIN_RESOURCE.contains(resource)) {
                        chain.doFilter(request, response);
                    } else if (US.equals(roleID) && USER_RESOURCE.contains(resource)) {
                        chain.doFilter(request, response);
                    } else {
                        res.sendRedirect(LOGIN_PAGE);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public FilterConfig getFilterConfig() {
        return (FilterConfig) filterConfig;
    }

    public void setFilterConfig(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
    }

    public void destroy() {
    }

    public void init(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
        if (filterConfig != null && debug) {
            log("AuthenFilter:Initializing filter");
        }
    }

    public void log(String msg) {
        if (filterConfig != null && filterConfig.getServletContext() != null) {
            filterConfig.getServletContext().log(msg);
        }
    }
}
