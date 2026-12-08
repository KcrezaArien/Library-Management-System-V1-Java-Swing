/* 
    This is our global data model
*/
public class Item {
    String name;
    String type;
    String dateLoaned;
    String dateReturned;
    boolean isLoaned; // True = Not available, False = Available

    public Item(String name, String type){
        this.name = name;
        this.type = type;
        this.isLoaned = false;
    }
}
