public class RentalCar {
    private static int nextId = 1;
    private final int id;
    private String brand;
    private String model;
    private int years;
    private double price;
    private boolean rented;
    public RentalCar(String brand, String model, int years, double price) { // создаем конструктор
        this.id = nextId++;
        setBrand(brand);
        setModel(model);
        setYears(years);
        setPrice(price);
        this.rented = false;
    }
    public RentalCar(String brand, String model){  // создаем 2 конструктор
        this(brand, model, 2024, 15000.0);
    }
    public int getId() {
        return id;
    }
    public String getbrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public int getYears() {
        return years;
    }
    public double getPrice() {
        return price;
    }
    public boolean isRented() {
        return rented;
    }
    public void setBrand (String brand){
        if (brand == null || brand.isBlank()){ // isBlank "", " "
            throw new IllegalArgumentException("Ne workaet brand");
        }
            this.brand = brand;
    }

    public void setModel (String model){
        if (model == null || model.isBlank()){
            throw new IllegalArgumentException("Ne workaet model");
        }
        this.model = model;
    }
    public void setYears (int years){
        if (years < 1885 || 2027 < years){
            throw new IllegalArgumentException("Very old or new");
        }
        this.years = years;
    }
    public void setPrice(double price){
        if (price <= 0){
            throw new IllegalArgumentException("Не слишком дешево?");
        }
        this.price = price;
    }
    @Override
    public String toString(){
        return "Car #" + id + ": " + brand + " " + model + "(" + years + ")," + price + ", status=" + (rented ? "rented" : "available");
    }
    public boolean rent(){
        if(rented){
            return false;
        }
        rented = true;
        return true;
    }
    public void reterncar(){
        rented = false;
    }
    public void applydiscond(double percent){
    if (percent <= 0 || percent >= 100){
        throw new IllegalArgumentException("Слишком мало или много процента");
    }
    price = price * (1 - percent/100.0);
    }
}
