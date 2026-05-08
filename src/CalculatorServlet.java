import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class CalculatorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            double n1 = Double.parseDouble(request.getParameter("num1"));
            double n2 = Double.parseDouble(request.getParameter("num2"));
            String operation = request.getParameter("operation");

            double result = 0;

            switch (operation) {
                case "add": result = n1 + n2; break;
                case "subtract": result = n1 - n2; break;
                case "multiply": result = n1 * n2; break;
                case "divide":
                    if(n2 == 0) {
                        out.println("<h3>Error: Cannot divide by zero!</h3>");
                        return;
                    }
                    result = n1 / n2;
                    break;
            }

            out.println("<h2>Calculation Result</h2>");
            out.println("<h3>Result: " + result + "</h3>");
            out.println("<a href='index.html'>Go Back</a>");

        } catch (Exception e) {
            out.println("<h3>Invalid Input!</h3>");
        }
    }
}