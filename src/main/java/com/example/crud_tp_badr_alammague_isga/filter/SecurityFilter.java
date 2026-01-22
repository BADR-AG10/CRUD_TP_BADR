package com.example.demo_tp.filter;

import com.example.demo_tp.Model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class SecurityFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Force l'encodage UTF-8 pour éviter les problèmes d'accents
        req.setCharacterEncoding("UTF-8");
        res.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        String path = req.getServletPath();

        // --- 2. PAGES PUBLIQUES (Autorisation de l'inscription) ---
        if (path.equals("/login.jsp") ||
                path.equals("/loginServlet") ||
                path.equals("/register.jsp") ||    // <--- AUTORISER LA PAGE JSP
                path.equals("/registerServlet") ||     // <--- AUTORISER LA SERVLET DE CRÉATION
                path.endsWith(".css") ||
                path.contains("/images/") ||
                req.getParameter("lang") != null) {

            chain.doFilter(request, response);
            return;
        }

        // --- 3. VÉRIFICATION CONNEXION ---
        User user = (session != null) ? (User) session.getAttribute("utilisateurConnecte") : null;
        if (user == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // --- 4. RESTRICTION VISITEUR ---
        String action = req.getParameter("action");
        if (user != null && "Visiteur".equals(user.getRole())) {
            boolean isWriteAction = "showAddForm".equals(action) || "new".equals(action) ||
                    "edit".equals(action) || "delete".equals(action) ||
                    "add".equals(action) || "update".equals(action);
            if (isWriteAction) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN, "Accès refusé : Droits insuffisants.");
                return;
            }
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}