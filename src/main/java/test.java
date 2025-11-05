import util.DBConnection;
import java.sql.Connection;

public class test {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        System.out.println(conn != null ? " OK" : " Fail");
    }
}
