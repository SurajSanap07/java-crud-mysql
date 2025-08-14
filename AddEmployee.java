package empjdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddEmployee {
    public static void main(String[] args) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees(name, email, salary, department) VALUES(?,?,?,?)"
        );
        ps.setString(1, "John Doe");
        ps.setString(2, "john@example.com");
        ps.setDouble(3, 60000);
        ps.setString(4, "Finance");

        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Inserted" : "Insert failed");

        con.close();
    }
}
