public class Bread {
    private String name;
    private String type;
    private String dateOfExpiration;
    private double price;

    public Bread(String name, String type, double price,String dateOfExpiration) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.dateOfExpiration = dateOfExpiration;
    }

    public void setBreadName(String name) {
        this.name = name;
    }

    public void setBreadPrice(double price) {
        this.price = price;
    }

    public void setBreadType(String type) {
        this.type = type;
    }

    public void setBreadExpiration(String expiration) {
        dateOfExpiration = expiration;
    }

    public String getBreadName() {
        return name;
    }

    public String getBreadType() {
        return type;
    }

    public double getBreadPrice() {
        return price;
    }

    public String getBreadExpirationDate() {
        return dateOfExpiration;
    }

    @Override 
    public String toString() {
        return "" + name + "\nPrice: " + price +
            "\nExpiration Date: " + dateOfExpiration;
    }
}
