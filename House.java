package midtermexam;

public class House extends Building {

    public House(String siding) {

        super(siding);
    }

    public void calculateTotal(double livingRoom, double kitchen, 
    						   double dining, double bedroom) {
        double total = livingRoom + kitchen + dining + bedroom;
        setSquareFeet(total);
    }
}