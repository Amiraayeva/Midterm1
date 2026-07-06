package midtermexam;

public class Building {
    private String siding;
    private double squareFeet;

    public Building(String siding) {
        this.siding = siding;
        this.squareFeet = 0;
    }

    public String getSiding() {
        return siding;
    }

    public void setSiding(String siding) {
        this.siding = siding;
    }

    public double getSquareFeet() {
        return squareFeet;
    }

    public void setSquareFeet(double squareFeet) {
        this.squareFeet = squareFeet;
    }
}