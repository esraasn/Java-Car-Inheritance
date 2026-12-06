
public class Sedan extends Car{
    private int lenght;
    
    public Sedan(int speed, double regularPrice, String colour, int lenght) {
        super(speed, regularPrice, colour);
        this.lenght = lenght;
    }
    
    public int getLength() {
        return lenght;
    }
    
    public void setLength(int lenght) {
        this.lenght = lenght;
    }
    
    public double getRegularPrice() {
        
        if (lenght > 20 )
        return super.getRegularPrice() - super.getRegularPrice()* 0.50;
        return super.getRegularPrice() - super.getRegularPrice()* 0.10;
    }
    
    @Override
    public String getNameofCar() {
        // TODO Auto-generated method stub
        return "Sedan";
    }
}