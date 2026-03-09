package JAVA;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDatabase {

    public void addEmployee(Employee e) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO employee VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.id);
            ps.setString(2, e.name);
            ps.setDouble(3, e.salary);

            ps.executeUpdate();

            System.out.println("Employee Added Successfully");

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void viewEmployees() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employee";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");

                System.out.println(id + " " + name + " " + salary);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}