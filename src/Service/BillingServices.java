package Service;

import Entity.Customer;
import Entity.Invoice;
import config.dbconfig;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BillingServices {
    public CustomerService service = new CustomerService();
    public InvoiceServices invoiceService = new InvoiceServices();
    public void createinvoice(int customerid, int vehicleid, List<Integer> serviceids) throws SQLException {
        for(int serviceid:serviceids){
            invoiceService.addInvoices(new Invoice(0,customerid,vehicleid,serviceid));
        }
        System.out.println("Invoice generated successfully!");
    }
    public void showallinvoices() throws SQLException {
        List<Invoice> invoices = invoiceService.getallinvoices();
        for(Invoice invoice : invoices){
            System.out.println(invoice);
        }
    }
}
