package com.lab.controller;

import com.lab.bean.StudentBean;
import com.lab.bean.SubjectBean;
import com.lab.dao.SubjectDAO;

import java.io.IOException;

import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SubjectServlet extends HttpServlet {

    private SubjectDAO subjectDAO = new SubjectDAO();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession(false);

        StudentBean user
                = (StudentBean) session.getAttribute("loggedUser");

        if (user == null) {

            response.sendRedirect("../login.html");
            return;
        }

        // VIEW
        if ("view".equals(action)) {

            List<SubjectBean> subjectList
                    = subjectDAO.getAllSubjects(user.getMatricNo());

            request.setAttribute("subjectList", subjectList);

            request.getRequestDispatcher(
                    "subject/viewSubjects.jsp")
                    .forward(request, response);
        } // DELETE
        else if ("delete".equals(action)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            subjectDAO.deleteSubject(id);

            response.sendRedirect(
                    "SubjectServlet?action=view");
        } // EDIT
        else if ("edit".equals(action)) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            SubjectBean subject
                    = subjectDAO.getSubjectById(id);

            request.setAttribute("subject", subject);

            request.getRequestDispatcher(
                    "subject/updateSubject.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession(false);

        StudentBean user
                = (StudentBean) session.getAttribute("loggedUser");

        // ADD SUBJECT
        if ("add".equals(action)) {

            SubjectBean subject = new SubjectBean();

            subject.setMatricNo(user.getMatricNo());

            subject.setSubjectCode(
                    request.getParameter("subjectCode"));

            subject.setSubjectName(
                    request.getParameter("subjectName"));

            subjectDAO.addSubject(subject);

            response.sendRedirect(
                    "SubjectServlet?action=view");
        } // UPDATE SUBJECT
        else if ("update".equals(action)) {

            SubjectBean subject = new SubjectBean();

            subject.setId(
                    Integer.parseInt(request.getParameter("id"))
            );

            subject.setSubjectCode(
                    request.getParameter("subjectCode")
            );

            subject.setSubjectName(
                    request.getParameter("subjectName")
            );

            subjectDAO.updateSubject(subject);

            response.sendRedirect(
                    "SubjectServlet?action=view");
        }
    }
}
