package week_2.Day_4;

import java.sql.*;

public class JdbcExample {

    private static final String URL = "jdbc:mysql://localhost:3306/day4_demo";
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection connection = DriverManager.getConnection(URL,USER_NAME,PASSWORD)){
            createTable(connection);
            insertUser(connection,"maulik","maulik.kanani@niyantras");
            insertUser(connection,"kartik","kartik@gmail.com");
            System.out.println("after insert");
            readUser(connection);
            updateUserEmail(connection,1,"xyz@gmail.com");
            System.out.println("after update");
            readUser(connection);
            deleteUser(connection,1);
            System.out.println("after delete");
            readUser(connection);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    private  static void createTable (Connection con) throws SQLException
    {
         String sql = """
                 CREATE TABLE IF NOT EXISTS users (
                 id  INT PRIMARY KEY AUTO_INCREMENT,
                 name VARCHAR(100) NOT NULL,
                 email VARCHAR(100) NOT NULL
                 )
                 """;
         try(PreparedStatement pstmt = con.prepareStatement(sql))
         {
             pstmt.execute();
         }
    }

    private static void insertUser (Connection con ,String name, String email) throws SQLException
    {
        String sql = "INSERT INT users (name, email) VALUES(?, ?)";
        try(PreparedStatement pstmt = con.prepareStatement(sql))
        {
            pstmt.setString(1,name);
            pstmt.setString(2,email);
            pstmt.execute();
        }
    }

    private static void readUser(Connection con) throws SQLException
    {
        String sql = "SELECT * FROM users";
        try(PreparedStatement ps = con.prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {
                System.out.println(rs.getInt("id"));
                System.out.println(rs.getString("name"));
                System.out.println(rs.getString("email"));
            }
        }
    }

    private static void updateUserEmail(Connection con, int id, String newEmail) throws SQLException
    {
        String sql = "UPDATE users SET email = ? WHERE id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1,newEmail);
            ps.setInt(2,id);
            ps.execute();
        }
    }

    private static void deleteUser(Connection con, int id) throws SQLException
    {
        String sql = "DELETE FROM users WHERE WHERE id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1,id);
            ps.execute();
        }
        
    }
}
