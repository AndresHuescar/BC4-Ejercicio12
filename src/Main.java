import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "RIBERA";
        String pass = "ribera";

        // consulta
        String sql = "SELECT COUNT(*) AS TOTAL FROM EMPLEADO WHERE salario > 3000";

        try (
                Connection con = DriverManager.getConnection(url, user, pass);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {
            if (rs.next()) {
                int total = rs.getInt("TOTAL");
                System.out.println("Número de empleados con salario mayor a 3000: " + total);
            }

        } catch (Exception e) {
            System.out.println("Error al contar empleados:");
            e.printStackTrace();
        }
    }
}