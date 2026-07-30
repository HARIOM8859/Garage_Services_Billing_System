package Service;

import Entity.Customer;
import com.mysql.cj.protocol.Resultset;
import config.dbconfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    public void addcustomer(Customer customer) throws SQLException {
        Connection conn =dbconfig.getConnection();
        PreparedStatement ps =
                conn.prepareStatement("INSERT INTO customers (name, phone) VALUES (?,?)");
        ps.setString(1, customer.getName());
        ps.setString(2, customer.getPhoneNumber());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Customer> getallusers() throws SQLException {
        List<Customer> list = new ArrayList<>();
        Connection conn = dbconfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM customers");
        while(rs.next()){
            list.add(new Customer(rs.getInt("id"),
                    rs.getString("name"),rs.getString("phoneNumber")));
        }
        return list;

    }
}
