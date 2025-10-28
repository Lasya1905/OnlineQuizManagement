package Controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.Questiodao;

public class QuizServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Questiodao dao = new Questiodao();
        List<Map<String, String>> questions = dao.getAllQuestions();
        request.setAttribute("questions", questions);
        RequestDispatcher rd = request.getRequestDispatcher("Quiz.jsp");
        rd.forward(request, response);
    }
}