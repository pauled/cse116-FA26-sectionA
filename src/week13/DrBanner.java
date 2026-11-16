package week13;

public class DrBanner implements State{
    private BruceBanner banner;

    public DrBanner(BruceBanner bruce){
        this.banner=bruce;
    }
    public void makeAngry(){
        this.banner.setState(new TheHulk(this.banner));
    }
    public void calmDown(){
        System.out.println("already calm");
    }
    public void useCar(Car car){
        car.drive(false);
    }
    public void fight(){
        System.out.println("ends badly");
    }
}