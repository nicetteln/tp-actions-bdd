import java.sql.*;
import java.util.Optional;

public class Students {
    public static void addStudent(Connection conn, String name, double grade) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO students (name, grade) VALUES (?, ?)")) {
            ps.setString(1, name);
            ps.setDouble(2, grade);
            ps.executeUpdate();
        }
    }

    public static Optional<Double> getStudentGrade(Connection conn, String name) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT grade FROM students WHERE name = ?")) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(rs.getDouble("grade"));
                return Optional.empty();
            }
        }
    }

    public static double averageGrade(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT AVG(grade) FROM students")) {
            rs.next();
            return rs.getDouble(1);
        }
    }
}
