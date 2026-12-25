package com.mall.web;

import com.mall.dao.ProductDao;
import com.mall.entity.Cart;
import com.mall.entity.Product;
import com.mall.util.ServletParams;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class CartServlet extends HttpServlet {
    private ProductDao productDao = new ProductDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/cart.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        String action = req.getParameter("action");
        if ("add".equals(action)) {
            int id = ServletParams.parseInt(req.getParameter("id"), -1);
            Product product = id > 0 ? productDao.findById(id) : null;
            if (product != null) {
                cart.add(product);
            }
        } else if ("update".equals(action)) {
            int id = ServletParams.parseInt(req.getParameter("id"), -1);
            int qty = ServletParams.parseInt(req.getParameter("qty"), 0);
            cart.update(id, qty);
        } else if ("remove".equals(action)) {
            int id = ServletParams.parseInt(req.getParameter("id"), -1);
            cart.remove(id);
        } else if ("clear".equals(action)) {
            cart.clear();
        }
        resp.sendRedirect(req.getContextPath() + "/cart");
    }
}
