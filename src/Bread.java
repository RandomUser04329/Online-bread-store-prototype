public class Bread {
    private String flavor;
    private String name;
    private double price;

    public Bread(String flavor, String name, double price) {
        this.flavor = flavor;
        this.name = name;
        this.price = price;
    }

    public void setBreadFlavor(String f) {
        this.flavor = f;
    }

    public void setBreadPrice(double price) {
        this.price = price;
    }

    public void setBreadName(String n) {
        this.name = n;
    }

    public String getBreadFlavor() {
        return flavor;
    }

    public String getBreadName() {
        return name;
    }

    public double getBreadPrice() {
        return price;
    }


    @Override 
    public String toString() {
        return "Name: " + name + "\nPrice: " + price;
    }
}
