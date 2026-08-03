package Service;

import Entity.Customer;
import Entity.Invoice;
import config.dbconfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceServices {
    public static void addInvoices(Invoice invoice) throws SQLException {
        Connection conn = dbconfig.getConnection();
        PreparedStatement ps = conn.prepareStatement("INSERT INTO invoices (customer_id,vehicle_id,services_id) VALUES (?,?,?)");
        ps.setInt(1,invoice.getCustomer_id());
        ps.setInt(2,invoice.getVehicle_id());
        ps.setInt(3,invoice.getServices_id());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public static List<Invoice> getallinvoices() throws SQLException {
        List<Invoice> list = new ArrayList<>();
        Connection conn = dbconfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM invoices");
        while(rs.next()){
            list.add(new Invoice(rs.getInt("id"),
                    rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"),
                    rs.getInt("services_id")));
        }
        return list;

    }
}
