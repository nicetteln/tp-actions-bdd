import org.junit.jupiter.api.*;
import java.sql.*;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class StudentsTest {
    private Connection conn;

    @BeforeEach
    void setUp() throws SQLException {
        conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/tp", "postgres", "postgres");
        try (Statement st = conn.createStatement()) {
            st.execute("TRUNCATE TABLE students RESTART IDENTITY;");
        }
    }

    @AfterEach
    void tearDown() throws SQLException {
        if (conn != null) conn.close();
    }

    @Test
    void testAjouterEtLire() throws SQLException {
        Students.addStudent(conn, "Sami", 16.5);
        assertEquals(Optional.of(16.5), Students.getStudentGrade(conn, "Sami"));
    }

    @Test
    void testEtudiantInexistant() throws SQLException {
        assertEquals(Optional.empty(), Students.getStudentGrade(conn, "Inconnu"));
    }

    @Test
    void testMoyenne() throws SQLException {
        Students.addStudent(conn, "Amel", 10.0);
        Students.addStudent(conn, "Karim", 14.0);
        assertEquals(12.0, Students.averageGrade(conn), 0.001);
    }
}
