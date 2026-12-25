package com.mall.web;

import com.mall.dao.AddressDao;
import com.mall.entity.Address;
import com.mall.entity.User;
import com.mall.util.ServletParams;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddressServlet extends HttpServlet {
    private AddressDao addressDao = new AddressDao();

    /**
     * 按编号取地址并校验归属；不属于当前用户或不存在时返回 null。
     */
    private Address ownedAddress(User user, int id) {
        if (id <= 0) {
            return null;
        }
        Address address = addressDao.findById(id);
        if (address == null || !user.getUsername().equals(address.getUsername())) {
            return null;
        }
        return address;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String action = req.getParameter("action");
        if ("add".equals(action)) {
            req.getRequestDispatcher("/addressForm.jsp").forward(req, resp);
        } else if ("edit".equals(action)) {
            int id = ServletParams.parseInt(req.getParameter("id"), -1);
            Address address = ownedAddress(user, id);
            if (address == null) {
                resp.sendRedirect(req.getContextPath() + "/address");
                return;
            }
            req.setAttribute("addr", address);
            req.getRequestDispatcher("/addressForm.jsp").forward(req, resp);
        } else if ("delete".equals(action)) {
            int id = ServletParams.parseInt(req.getParameter("id"), -1);
            if (ownedAddress(user, id) != null) {
                addressDao.delete(id);
            }
            resp.sendRedirect(req.getContextPath() + "/address");
        } else if ("default".equals(action)) {
            int id = ServletParams.parseInt(req.getParameter("id"), -1);
            if (ownedAddress(user, id) != null) {
                addressDao.setDefault(user.getUsername(), id);
            }
            resp.sendRedirect(req.getContextPath() + "/address");
        } else {
            req.setAttribute("addresses", addressDao.findByUsername(user.getUsername()));
            req.getRequestDispatcher("/addressList.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String idStr = req.getParameter("id");
        String receiver = req.getParameter("receiver");
        String phone = req.getParameter("phone");
        String addressText = req.getParameter("address");
        if (receiver == null || receiver.trim().isEmpty()
                || phone == null || phone.trim().isEmpty()
                || addressText == null || addressText.trim().isEmpty()) {
            int id = ServletParams.parseInt(idStr, -1);
            Address address = id > 0 ? ownedAddress(user, id) : null;
            req.setAttribute("error", "收货人、电话、地址都不能为空");
            if (address != null) {
                req.setAttribute("addr", address);
            }
            req.getRequestDispatcher("/addressForm.jsp").forward(req, resp);
            return;
        }
        int id = ServletParams.parseInt(idStr, -1);
        if (id <= 0) {
            Address address = new Address(user.getUsername(), receiver.trim(), phone.trim(), addressText.trim());
            address.setIsDefault(addressDao.findByUsername(user.getUsername()).isEmpty());
            addressDao.add(address);
        } else {
            Address address = ownedAddress(user, id);
            if (address == null) {
                resp.sendRedirect(req.getContextPath() + "/address");
                return;
            }
            address.setReceiver(receiver.trim());
            address.setPhone(phone.trim());
            address.setAddress(addressText.trim());
            addressDao.update(address);
        }
        resp.sendRedirect(req.getContextPath() + "/address");
    }
}
