package week_2.Day_5.test;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    private static final String URL = "jdbc:mysql://localhost:3306/day4_demo";
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "password";

    private Connection getConnection () throws SQLException
    {
        return DriverManager.getConnection(URL,USER_NAME,PASSWORD);
    }

    public void initTable()
    {
        String createSql = """
                CREATE TABLE IF NOT EXISTS employees (
                id  INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100) NOT NULL,
                department VARCHAR(50) NOT NULL,
                salary  DOUBLE NOT NULL
                )
                """;
        String clearSql = "TRUNCATE TABLE employees";

        try(Connection con = getConnection();
            PreparedStatement create = con.prepareStatement(createSql);
            PreparedStatement clear = con.prepareStatement(clearSql))
        {
            create.execute();
            clear.execute();
        }
        catch (SQLException e)
        {
            throw new DatabaseException("failed to initialize table",e);
        }
    }

    public void insert(String name, String department, double salary)
    {
        String sql = "INSERT INTO employees (name, department, salary) VALUES (?,?,?)";
        try(Connection con = getConnection();
            PreparedStatement insert = con.prepareStatement(sql))
        {
            insert.setString(1,name);
            insert.setString(2,department);
            insert.setDouble(3,salary);
            insert.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Failed to insert Employee" + name ,e);
        }
    }

    public List<Employee> findAll()
    {
        String sql = "SELECT * FROM employee";
        List<Employee> employees = new ArrayList<>();
        try(Connection  con = getConnection();
            PreparedStatement Query = con.prepareStatement(sql))
        {
            ResultSet rs = Query.executeQuery();
            while (rs.next())
            {
                employees.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                ));
            }
            return employees;
        }
        catch (SQLException e)
        {
            throw new DatabaseException("failed to fetch employee",e);
        }
    }

    public void updateSalary(int id, double newSalary)
    {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";
        try(Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        )
        {
            ps.setDouble(1,newSalary);
            ps.setInt(2,id);
            ps.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new DatabaseException("Failed to update salary for employee id:" + id , e);
        }
    }
}