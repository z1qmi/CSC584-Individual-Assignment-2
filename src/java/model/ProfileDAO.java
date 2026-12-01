package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProfileDAO {

    private static final String URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String USER = "app";
    private static final String PASSWORD = "app";

    private Connection openConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void insert(ProfileBean profile) throws SQLException {
        String sql = "INSERT INTO Profile "
                + "(studentID, name, programme, email, hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, profile.getStudentID());
            statement.setString(2, profile.getName());
            statement.setString(3, profile.getProgramme());
            statement.setString(4, profile.getEmail());
            statement.setString(5, profile.getHobbies());
            statement.setString(6, profile.getIntroduction());
            statement.executeUpdate();
        }
    }

    public List<ProfileBean> findProfiles(String search) throws SQLException {
        String sql = "SELECT studentID, name, programme, email, hobbies, introduction FROM Profile";
        boolean searching = !search.isEmpty();
        if (searching) {
            sql += " WHERE LOWER(studentID) = ? OR LOCATE(?, LOWER(name)) > 0";
        }
        sql += " ORDER BY name, studentID";

        List<ProfileBean> profiles = new ArrayList<>();
        try (Connection connection = openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            if (searching) {
                String term = search.toLowerCase(Locale.ROOT);
                statement.setString(1, term);
                statement.setString(2, term);
            }

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    ProfileBean profile = new ProfileBean();
                    profile.setStudentID(result.getString("studentID"));
                    profile.setName(result.getString("name"));
                    profile.setProgramme(result.getString("programme"));
                    profile.setEmail(result.getString("email"));
                    profile.setHobbies(result.getString("hobbies"));
                    profile.setIntroduction(result.getString("introduction"));
                    profiles.add(profile);
                }
            }
        }
        return profiles;
    }
}
