package empjdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteEmployee {
    public static void main(String[] args) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM employees WHERE id=?"
        );
        ps.setInt(1, 2);

        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Deleted" : "Delete failed");

        con.close();
    }
}
