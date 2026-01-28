import Project.ConnectionProvider;
import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class tables {
    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();
            st = con.createStatement();
            st.executeUpdate("create table users(name varchar(200),email varchar(200),password varchar(50),securityQuestion varchar(500),answer varchar(200),address varchar(200),status varchar(20))");
            st.executeUpdate("CREATE TABLE customer (" + "id INT, " +"name VARCHAR(200), " + "mobileNumber VARCHAR(20), " + "Nationality VARCHAR(200), " + "gender VARCHAR(50), " +"email VARCHAR(200), " +"idProof VARCHAR(200), " + "address VARCHAR(500), " +"checkin VARCHAR(50), " + "roomNumber VARCHAR(10), " +    "bed VARCHAR(200), " +    "roomType VARCHAR(200), " +   "pricePerday VARCHAR(10), " +  "numberOfdayStay INT, " +   "totalAmount VARCHAR(200), " + "checkOut VARCHAR(50)" +  ")");
            JOptionPane.showMessageDialog(null, "Table created Successfully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try {
                if (con != null) con.close();
                if (st != null) st.close();
            } catch (Exception e) {
               
            }
        }
    }
}