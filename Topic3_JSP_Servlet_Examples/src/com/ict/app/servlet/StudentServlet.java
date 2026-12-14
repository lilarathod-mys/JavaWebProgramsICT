package com.ict.app.servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ict.app.dao.StudentDAO;
import com.ict.app.model.Student;

/**
 * Single controller for CRUD operations.
 * Actions: list (default), new, insert, edit, update, delete
 */
@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO dao;

    @Override
    public void init() {
        dao = new StudentDAO();
        dao.createTableIfNotExists();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        //if (action == null) action = "list";

        switch (action) {
            case "new":
                request.getRequestDispatcher("/student-form.jsp").forward(request, response);
                break;
            case "edit":
                showEdit(request, response);
                break;
            case "delete":
                delete(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "insert":
                insert(request, response);
                break;
            case "update":
                update(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Student> students = dao.findAll();
        request.setAttribute("students", students);
        request.getRequestDispatcher("/student-list.jsp").forward(request, response);
    }

    private void showEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Student existing = dao.findById(id);
        request.setAttribute("student", existing);
        request.getRequestDispatcher("/student-form.jsp").forward(request, response);
    }

    private void insert(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Student s = new Student();
        s.setName(request.getParameter("name"));
        s.setEmail(request.getParameter("email"));
        s.setCourse(request.getParameter("course"));
        dao.insert(s);
        response.sendRedirect(request.getContextPath() + "/students?action=list&msg=Student+added");
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Student s = new Student();
        s.setId(Integer.parseInt(request.getParameter("id")));
        s.setName(request.getParameter("name"));
        s.setEmail(request.getParameter("email"));
        s.setCourse(request.getParameter("course"));
        dao.update(s);
        response.sendRedirect(request.getContextPath() + "/students?action=list&msg=Student+updated");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        dao.delete(id);
        response.sendRedirect(request.getContextPath() + "/students?action=list&msg=Student+deleted");
    }
}

