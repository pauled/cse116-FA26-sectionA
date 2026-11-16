package week13;

public class Car{
    private boolean totaled;

    public Car(){
        this.totaled=false;
    }
    public void drive(boolean overweight){
        if (this.totaled){
            System.out.println("can't drive");
        } else if (overweight){
            System.out.println("suspension damaged");
        } else {
            System.out.println("drive drive drivey drive drive");
        }
    }
    public void smash(){
        this.totaled=true;
    }
}