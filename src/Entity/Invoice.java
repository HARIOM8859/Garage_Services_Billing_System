package Entity;

public class Invoice {
    private int id;
    private int customer_id;
    private int vehicle_id;
    private int services_id;

    public Invoice(int id, int customer_id, int vehicle_id, int services_id, int dateofinvoice) {
        this.id = id;
        this.customer_id = customer_id;
        this.vehicle_id = vehicle_id;
        this.services_id = services_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public int getVehicle_id() {
        return vehicle_id;
    }

    public void setVehicle_id(int vehicle_id) {
        this.vehicle_id = vehicle_id;
    }

    public int getServices_id() {
        return services_id;
    }

    public void setServices_id(int services_id) {
        this.services_id = services_id;
    }

    @Override
    public String toString() {
        return "Invoice [" +
                "   id=" + id +
                ",  customer_id =" + customer_id +
                ",  vehicle_id  =" + vehicle_id +
                ",  services_id =" + services_id +
                "       ]";
    }
}
