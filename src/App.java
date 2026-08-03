import Entity.Customer;
import Entity.Invoice;
import Service.BillingServices;

import java.security.Provider;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        BillingServices service = new BillingServices();
        while(true){
            System.out.println("1. Add Customer \n2. Generate Invoice \n3. Show Invoice \n4. Exit");
            int ch = sc.nextInt();
            switch (ch){
                case 1:
                    System.out.println("Customer name: ");
                    String name = sc.next();
                    System.out.println("Phone Number: ");
                    String ph = sc.next();
                    Service.CustomerService.addcustomer(new Customer(1,name,ph));
                case 2:
                    System.out.println("Customer ID: ");
                    int cid = sc.nextInt();
                    System.out.println("Vehicle ID: ");
                    int vid = sc.nextInt();
                    System.out.println("Enter number of services:");
                    int n = sc.nextInt();
                    List<Integer> sids = new ArrayList<>();
                    for(int i=0; i<n; i++){
                        System.out.println("enter the service id: ");
                        sids.add(sc.nextInt());
                    }
                    service.createinvoice(cid,vid,sids);
                    break;
                case 3:
                    System.out.println("All the Invoices are given Below: ");
                    service.showallinvoices();
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Not a valid choice");
            }
        }
    }
}
