public abstract class Fine {

    String citizenName;
    int speed;
    int finePayable;

    public void Fine(String citizenName,int speed,int finePayable){
        this.citizenName = citizenName;
        this.speed = speed;
        this.finePayable= finePayable;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public int getSpeed() {
        return speed;
    }

    public int getFinePayable() {
        return finePayable;
    }
    public void calculateFine() {
        if (speed <= 120*10.20) {
            System.out.println(finePayable);
        }
    else {
            System.out.println("no fine is payable.");

        }
    }
}
