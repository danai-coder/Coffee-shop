public class Latte extends Coffee{
    String milkType;
    String syrupWanted;
    String syrupFlavor;
    public Latte(String name,String roast,double price,String milkType, String syrupWanted, String syrupFlavour){
        super(name,roast,price);
        this.milkType = milkType;
        this.syrupWanted = syrupWanted;
        this.syrupFlavor = syrupFlavor;
    }
    //@Override
    //public void printInfo(){
        //super.printInfo();
       // System.out.println(syrupWanted + " syrup added...");
      //  System.out.println(syrupFlavor + " flavoured syrup used...");
   // }
    public void printLatteDetails(){
        System.out.println("Thank you valued customer. The amount to be paid is "+ price);
    }
}
