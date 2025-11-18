import java.sql.*;

public class InsertStudent {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO student (id, name, age) VALUES (?, ?, ?)";
            PreparedStatement stmt = con.prepareStatement(sql);
            
            stmt.setInt(1, 2);          // id
            stmt.setString(2, "Ram"); // name
            stmt.setInt(3, 22);         // age
        //     PreparedStatement stmt = con.prepareStatement(
        //     "UPDATE student SET age=? WHERE id=?"
        //         );

        // stmt.setInt(1, 25);
        // stmt.setInt(2, 1);

        // stmt.executeUpdate();


            int rows = stmt.executeUpdate();
            System.out.println(rows + " row inserted!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
