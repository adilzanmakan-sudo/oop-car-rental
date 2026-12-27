public class RentalAgency {
    private RentalCar[] cars;
    private int count;
    public RentalAgency(int capacity){ //new construstor
        if (capacity <= 0){
            throw new IllegalArgumentException("Only positive num");
        }
        this.cars = new RentalCar[capacity];
        this.count = 0;
    }
        public boolean add(RentalCar car){ //metod
            if (car == null){
                throw new IllegalArgumentException("Ne pravilnaя car");
            }
            if (count >= cars.length){
                return false;
            }
            cars[count] = car;
            count++;
            return true;
        }
    public RentalCar findid(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                return cars[i];
            }
        }
    return null;
    }
    public boolean removeid(int id){
        for(int i = 0; i < count; i++){
            if (cars[i].getId() == id){
                for (int j = i; j < count - 1; j++){
                    cars[j] = cars[j+1];
                }
            cars[count - 1] = null;
            count--;
            return true;}
        }
    return false;
    }
    public void printall(){
        if (count == 0){
            System.out.println("Нету машин в гараже");
            return;
        }
        for (int i = 0; i < count; i++){
            System.out.println(cars[i]);
        }
    }
    public void printavai(){
        boolean found = false;
        for (int i = 0; i < count; i++){
            if (!cars[i].isRented()){
                System.out.println(cars[i]);
                found = true;
            }
        }
        if (!found){
            System.out.println("Нету свободных");
        }
    }
    public double avprice(){
        if (count == 0){
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++){
            sum += cars[i].getPrice();
        }
        return sum / count;
    }
}
