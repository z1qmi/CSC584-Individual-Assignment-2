package controller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProfileBean;
import model.ProfileDAO;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO profiles = new ProfileDAO();

    @Override
    public void init() throws ServletException {
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
        } catch (ClassNotFoundException error) {
            throw new ServletException("Add the Java DB client to the GlassFish domain library.", error);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        ProfileBean profile = new ProfileBean();
        profile.setName(readText(request, "name"));
        profile.setStudentID(readText(request, "studentId"));
        profile.setProgramme(readText(request, "programme"));
        profile.setEmail(readText(request, "email"));
        profile.setHobbies(readText(request, "hobbies"));
        profile.setIntroduction(readText(request, "introduction"));

        // Keep the submitted field sizes within the Profile table's limits.
        if (!fits(profile.getName(), 100) || !fits(profile.getStudentID(), 20)
                || !fits(profile.getProgramme(), 100) || !fits(profile.getEmail(), 100)
                || !fits(profile.getHobbies(), 255) || !fits(profile.getIntroduction(), 500)) {
            showError(request, response, HttpServletResponse.SC_BAD_REQUEST,
                    "Complete all fields and keep each entry within its character limit.");
            return;
        }

        try {
            profiles.insert(profile);
        } catch (SQLException error) {
            if ("23505".equals(error.getSQLState())) {
                showError(request, response, HttpServletResponse.SC_CONFLICT,
                        "A profile with that student ID is already saved.");
            } else {
                log("Could not insert profile", error);
                showError(request, response, HttpServletResponse.SC_SERVICE_UNAVAILABLE,
                        "The profile could not be saved. Check that Java DB is running and the table exists.");
            }
            return;
        }

        request.setAttribute("profile", profile);
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String search = readText(request, "search");
        try {
            request.setAttribute("profiles", profiles.findProfiles(search));
            request.setAttribute("search", search);
            request.getRequestDispatcher("/viewProfiles.jsp").forward(request, response);
        } catch (SQLException error) {
            log("Could not read profiles", error);
            showError(request, response, HttpServletResponse.SC_SERVICE_UNAVAILABLE,
                    "Profiles could not be loaded. Check that Java DB is running and the table exists.");
        }
    }

    private String readText(HttpServletRequest request, String field) {
        String value = request.getParameter(field);
        return value == null ? "" : value.trim();
    }

    private boolean fits(String value, int limit) {
        return !value.isEmpty() && value.length() <= limit;
    }

    private void showError(HttpServletRequest request, HttpServletResponse response,
                           int status, String message) throws ServletException, IOException {
        response.setStatus(status);
        request.setAttribute("message", message);
        request.getRequestDispatcher("/WEB-INF/profileError.jsp").forward(request, response);
    }
}
