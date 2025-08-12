public class SpeedingFines extends Fine {
    public SpeedingFines(String citizenName, int speed) {
        super();
    }

    @Override
    public void Fine(String citizenName, int speed, int finePayable) {
        super.Fine(citizenName, speed, finePayable);
        this.citizenName = citizenName;
        this.speed = speed;
        this.finePayable=finePayable;
    }
   public void PrintFine(){
       System.out.println("*************************************************************");
       System.out.println("Person: " + getCitizenName());
       System.out.println("Speed :" + getSpeed());
       System.out.println("Fine Payable :"+ getFinePayable());
       System.out.println("**********************************************************");

    }
}
