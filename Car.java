public class Car {
     //property class
    int numberDoors;
    boolean isElectric;

    //constructor default       
    public Car (){
        numberDoors = 4;
        isElectric = false;
    }
    //constructor parameter
    public Car (int numberDoors, boolean isElectric){
        this.numberDoors = numberDoors;
        this.isElectric = isElectric;
    }
    public void print(){
        System.out.println("number doors : " +numberDoors);
        System.out.println("Is Electric : " + isElectric);
    }
}
