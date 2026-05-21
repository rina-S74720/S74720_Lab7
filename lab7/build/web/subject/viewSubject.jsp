<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page import="java.util.List"%>
<%@page import="com.lab.bean.SubjectBean"%>

<!DOCTYPE html>
<html>

    <head>
        <title>View Subjects</title>
    </head>

    <body>

        <h2>Registered Subjects</h2>

        <a href="registerSubject.jsp">
            Add New Subject
        </a>

        <br><br>

        <table border="1" cellpadding="10">

            <tr>

                <th>ID</th>
                <th>Subject Code</th>
                <th>Subject Name</th>
                <th>Action</th>

            </tr>

            <%

                List<SubjectBean> subjectList
                        = (List<SubjectBean>) request.getAttribute("subjectList");

                for (SubjectBean s : subjectList) {

            %>

            <tr>

                <td><%= s.getId()%></td>

                <td><%= s.getSubjectCode()%></td>

                <td><%= s.getSubjectName()%></td>

                <td>

                    <a href="../SubjectServlet?action=edit&id=<%= s.getId()%>">
                        Edit
                    </a>

                    |

                    <a href="../SubjectServlet?action=delete&id=<%= s.getId()%>"
                       onclick="return confirm('Delete this subject?')">

                        Delete

                    </a>

                </td>

            </tr>

            <%

                }

            %>

        </table>

        <br>

        <a href="../dashboard.jsp">
            Back Dashboard
        </a>

    </body>
</html>