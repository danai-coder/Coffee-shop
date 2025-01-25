public class Espresso extends Coffee{
    int numberOfShots;
    public Espresso(String name,String roast, Double price,int numberOfShots){
        super(name, roast,price);
        this.numberOfShots = numberOfShots;
    }
    //@Override
    //public void printInfo(){
      //  System.out.println("The ordered number of shots is "+ numberOfShots);
    //}
    public void printEspressoDetails(){
        System.out.println("Thank you Valued customer, the total price for your espresso is " + numberOfShots*price);
    }

}
