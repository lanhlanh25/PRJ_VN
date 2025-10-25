/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author dothi
 */
@WebServlet(urlPatterns = {"/cal"})
public class Calculate extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        try {
            int num1 = Integer.parseInt(request.getParameter("num1"));
            int num2 = Integer.parseInt(request.getParameter("num2"));
            String pheptinh = request.getParameter("Pheptinh");
            response.setContentType("text/html;charset=UTF-8");
            int ketqua=0;
            if (pheptinh.equals("+")) {
                ketqua = num1 + num2;
            } else if (pheptinh.equals("-")) {
                ketqua = num1 - num2;
            } else if (pheptinh.equals("*")) {
                ketqua = num1 * num2;
            } else if (pheptinh.equals("/")) {
                if (num2==0) {
                    out.print("Không thể chia cho 0");
                    return;
                }
                else
                ketqua = num1 / num2;
            }
            request.setAttribute("kq", ketqua);
            RequestDispatcher dispatcher = request.getRequestDispatcher("ketqua.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
