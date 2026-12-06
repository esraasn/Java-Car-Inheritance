

public class TestCar_3 {
    public static void main(String[] args) {
        Car[] car = new Car[3];
        
        car[0] = new Sedan(230, 1000, "Black", 20);
        car[1] = new Ford(260, 3000, "Orange", 2017);
        car[2] = new Truck(300, 600000.00, "Grey", 2500);
        
        displayFeatures( car[0] );
        displayFeatures( car[1] );
        displayFeatures( car[2] );
    }
    
    public static void displayFeatures(Car car) {
        
        System.out.println("-------------------");
        System.out.println("Speed :" + car.getSpeed()
        + "\nRegular Price : " + car.getRegularPrice()
        + "\nColour : " + car.getColour()
        +"\nName : " + car.getNameofCar());
    }
}