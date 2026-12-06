
public class TestCar_2 {
    public static void main(String[] args) {
        
        Car car = new Sedan(230, 10000, "Black", 20);
        
        System.out.println("Car Sedan");
        
        System.out.println("Speed : " + car.getSpeed()
        + "\nRegular Price : " + car.getRegularPrice()
        + "\nColour :" + car.getColour());
        
        car = new Ford(260, 30000, "Orange", 2017);
        
        System.out.println("Car Ford");
        
        System.out.println("Speed :" + car.getSpeed()
        + "\nRegular Price : " + car.getRegularPrice()
        + "\nColour : " + car.getColour());
        
        car = new Truck(300, 600000.00, "Grey", 2500);
        
        System.out.println("Car Truck");
        
        System.out.println("Speed : " + car.getSpeed()
        + "\nRegular Price : " + car.getRegularPrice()
        + "\nColour : " + car.getColour());
        
    }
}