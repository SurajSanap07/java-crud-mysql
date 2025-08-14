package empjdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewEmployees {
    public static void main(String[] args) throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                rs.getString("email") + " | " +
                rs.getDouble("salary") + " | " +
                rs.getString("department")
            );
        }
        con.close();
    }
}
