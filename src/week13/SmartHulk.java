package week13;

public class SmartHulk implements State{
    private BruceBanner banner;

    public SmartHulk(BruceBanner bruce){
        this.banner=bruce;
    }
    public void makeAngry(){
        System.out.println("already angry");
    }
    public void calmDown(){
        System.out.println("already calm");
    }
    public void useCar(Car car){
        car.drive(true);
    }
    public void fight(){
        System.out.println("smash delicately");
    }
}