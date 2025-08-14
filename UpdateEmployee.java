package empjdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateEmployee {
    public static void main(String[] args) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET salary=? WHERE id=?"
        );
        ps.setDouble(1, 80000);
        ps.setInt(2, 1);

        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Updated" : "Update failed");

        con.close();
    }
}
