import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class TourServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");

        int persons = Integer.parseInt(
                request.getParameter("persons"));

        // Cost per person
        int costPerPerson = 5000;

        // Total cost
        int totalCost = persons * costPerPerson;

        out.println("<html><body>");

        out.println("<h2>Tour Package Details</h2>");

        out.println("<table border='1'>");

        out.println("<tr><td>Customer Name</td><td>"
                + name + "</td></tr>");

        out.println("<tr><td>Number of Persons</td><td>"
                + persons + "</td></tr>");

        out.println("<tr><td>Cost Per Person</td><td>"
                + costPerPerson + "</td></tr>");

        out.println("<tr><td>Total Cost</td><td>"
                + totalCost + "</td></tr>");

        out.println("</table>");

        out.println("</body></html>");
    }
}