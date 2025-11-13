import java.sql.*;
public class RetrieveEmployeeData { public static void main(String[] args) { 
  String url = "jdbc:mysql://localhost:3306/companyDB";
  String username = "root"; String password = "yourpassword";
  String query = "SELECT empid, name, salary FROM emp";
  try { Class.forName("com.mysql.cj.jdbc.Driver"); 
       Connection con = DriverManager.getConnection(url, username, password); Statement stmt = con.createStatement(); 
       ResultSet rs = stmt.executeQuery(query);
       System.out.println("EmpID\tName\tSalary"); 
         System.out.println("---------------------------------");
         while (rs.next()) { int empid = rs.getInt("empid"); 
                            String name = rs.getString("name");
                            double salary = rs.getDouble("salary"); 
                            System.out.println(empid + "\t" + name + "\t" + salary); 
                           } 
       rs.close();
       stmt.close(); 
       con.close(); } 
  catch (Exception e) {
    e.printStackTrace(); 
  } 
} 
}
