package com.pp.assignment1.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.pp.assignment1.dao.StudentDao;
import com.pp.assignment1.model.Student;

/**
 * Servlet implementation class SignupServlet
 * Assignment 2 - Implementing Prepared Statement/Database Validation to prevent SQL Injection
 */
@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentDao stDao;

    public void init() {
        stDao = new StudentDao();
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get all form parameters
        String userId = request.getParameter("userId");
        String password = request.getParameter("password");
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String country = request.getParameter("country");
        String zipCode = request.getParameter("zipCode");
        String email = request.getParameter("email");
        String sex = request.getParameter("sex");
        String[] languages = request.getParameterValues("language");
        String about = request.getParameter("about");

        // Handle multiple language selections
        String language = "";
        if (languages != null) {
            language = String.join(", ", languages);
        }

        // Create Student object and set all values
        Student st = new Student();
        st.setUserId(userId);
        st.setPassword(password);
        st.setName(name);
        st.setAddress(address);
        st.setCountry(country);
        st.setZipCode(zipCode);
        st.setEmail(email);
        st.setSex(sex);
        st.setLanguage(language);
        st.setAbout(about);

        try {
            int result = stDao.registerStudent(st);
            if (result > 0) {
                response.getWriter().println("Registration Successful! Student registered securely using Prepared Statements.");
            } else {
                response.getWriter().println("Registration Failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}