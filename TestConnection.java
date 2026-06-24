package in.kce.main;

import java.sql.Connection;
import in.kce.util.DBUtil;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBUtil.getConnection();

        if(con != null) {
            System.out.println("Database Connected Successfully");
        } else {
            System.out.println("Connection Failed");
        }
    }
}