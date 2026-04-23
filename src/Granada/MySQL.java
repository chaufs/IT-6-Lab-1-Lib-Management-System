package Granada;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class MySQL {
    
    public Connection getConnection()
    {
        Connection con;
        try {     
               String myDriver = "com.mysql.cj.jdbc.Driver";
               String url = "jdbc:mysql://localhost:3306/";
               
               Class.forName(myDriver);
               con = DriverManager.getConnection(url, "root", "");    
               createDatabaseAndTables(con);   
               con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Lib_DB", "root", "");
               
               return con;
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

   
    private void createDatabaseAndTables(Connection con)
    {
        try {
            Statement st = con.createStatement();

            
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS Lib_DB");
            st.executeUpdate("USE Lib_DB");

          
            String createBookTable = "CREATE TABLE IF NOT EXISTS Book_tbl ("
                    + "book_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "book_name VARCHAR(50), "
                    + "author VARCHAR(50), "
                    + "category VARCHAR(50) "
                    + ")";
            st.executeUpdate(createBookTable);
            

         
            String createMemable = "CREATE TABLE IF NOT EXISTS Mem_tbl ("
                    + "mem_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "mem_fname VARCHAR(50), "
                    + "mem_lname VARCHAR(50) "
                    + ")";
            st.executeUpdate(createMemable);
            
            String createBorrowTable = "CREATE TABLE IF NOT EXISTS Borrow_tbl ("
        + "borrow_id INT AUTO_INCREMENT PRIMARY KEY, "
        + "mem_id INT, "      // Foreign Key to Mem_tbl
        + "book_id INT, "     // Foreign Key to Book_tbl
        + "borrow_date DATE, "
        + "FOREIGN KEY (mem_id) REFERENCES Mem_tbl(mem_id), "
        + "FOREIGN KEY (book_id) REFERENCES Book_tbl(book_id)"
        + ")";
st.executeUpdate(createBorrowTable);

            System.out.println("Database and tables created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public void executeSQLQuery(String query,String message)
    {
        Connection con = getConnection();
        Statement st;
        try {
            st = con.createStatement(); 
            
            if((st.executeUpdate(query)) == 1)
            {
                System.out.println("Success: " + message);
            }
            else {
                System.out.println("Failed: " + message);
            }
        } catch(Exception ex){
            ex.printStackTrace();
        }
    }
}