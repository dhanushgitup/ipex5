import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/NewServlet")  // Important: this must match the form action!
public class NewServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            // Retrieve user info
            String fullname = request.getParameter("name1");
            String email = request.getParameter("email");
            String username = request.getParameter("name");
            String password = request.getParameter("password");

            // Retrieve quiz answers
            String q1 = request.getParameter("q1");
            String q2 = request.getParameter("q2");
            String q3 = request.getParameter("q3");
            String q4 = request.getParameter("q4");

            // Calculate score
            int score = 0;
            if ("Delhi".equalsIgnoreCase(q1)) score++;       // Correct capital is Delhi
            if ("Kotlin".equalsIgnoreCase(q2)) score++;
            if ("4".equals(q3 != null ? q3.trim() : "")) score++;
            if ("blue".equalsIgnoreCase(q4 != null ? q4.trim() : "")) score++;

            // Generate response HTML
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Quiz Result</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; margin: 40px; }");
            out.println(".result-container { max-width: 600px; margin: auto; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='result-container'>");
            out.println("<h1>Quiz Results</h1>");

            out.println("<h3>User Information</h3>");
            out.println("<p><strong>Full Name:</strong> " + (fullname != null ? fullname : "Not provided") + "</p>");
            out.println("<p><strong>Email:</strong> " + (email != null ? email : "Not provided") + "</p>");
            out.println("<p><strong>Username:</strong> " + (username != null ? username : "Not provided") + "</p>");
            out.println("<p><strong>Password:</strong> " + (password != null ? password : "Not provided") + "</p>");

            out.println("<hr>");

            out.println("<h3>Your Answers</h3>");
            out.println("<p>1. Capital of India: " + (q1 != null ? q1 : "No answer") + "</p>");
            out.println("<p>2. Language for Android development: " + (q2 != null ? q2 : "No answer") + "</p>");
            out.println("<p>3. What is 2 + 2?: " + (q3 != null ? q3 : "No answer") + "</p>");
            out.println("<p>4. Sky color on a clear day: " + (q4 != null ? q4 : "No answer") + "</p>");

            out.println("<hr>");

            out.println("<h2>Your Final Score: " + score + " out of 4</h2>");

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}

