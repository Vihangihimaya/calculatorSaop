package com.example.calculatorsaop;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "temperature", value = "/temperature")
public class TemperatureServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Temperature Service</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Temperature Converter</h1>");
        out.println("<form method='post' action='temperature'>");
        out.println("Value: ");
        out.println("<input type='number' name='temp' step='any' required><br><br>");
        out.println("Conversion: ");

        out.println("<select name='operation'>");
        out.println("<option value='celsiusToFahrenheit'>Celsius to Fahrenheit</option>");
        out.println("<option value='fahrenheitToCelsius'>Fahrenheit to Celsius</option>");
        out.println("</select>");

        out.println("<br><br>");
        out.println("<input type='submit' value='Convert'>");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        double temp = Double.parseDouble(request.getParameter("temp"));
        String operation = request.getParameter("operation");
        double result = 0;

        switch (operation) {
            case "celsiusToFahrenheit":
                result = (temp * 9 / 5) + 32;
                break;
            case "fahrenheitToCelsius":
                result = (temp - 32) * 5 / 9;
                break;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Result: " + result + "</h2>");
        out.println("<a href='temperature'>Back</a>");
        out.println("</body></html>");
    }
}