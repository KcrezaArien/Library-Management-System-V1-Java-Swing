/* 
    This is the central memory storage for our Show Available Items Menu
*/
import java.util.ArrayList;

public class Library {
    private ArrayList<Item> items = new ArrayList<>();

    public void addItem(Item item){
        items.add(item);
    }

    public void loanItem(String name, String date){
        for (Item i : items){
            if(i.name.trim().equalsIgnoreCase(name.trim()) && !i.isLoaned){
                i.isLoaned = true;
                i.dateLoaned = date;
                return;
            }
        }
    }

    public void returnItems(String name, String date){
        for(Item i : items){
            if(i.name.trim().equalsIgnoreCase(name.trim()) && i.isLoaned){
                i.isLoaned = false;
                i.dateReturned = date;
                return;
            }
        }
    }

    public int getAvailableCount(){
        int count = 0;
        for(Item i : items){
            if(i.isLoaned) count++;
        }
        return count;
    }

    public int getLoanedCount(){
        int count = 0;
        for(Item i : items){
            if(i.isLoaned) 
                count++;
        }
        return count;
    }

    public ArrayList<Item> getAvailableItems(){
        ArrayList<Item> list = new ArrayList<>();

        for (Item i : items){
            if(!i.isLoaned){
                list.add(i);
            }
        }

        return list;
    }

    public ArrayList<Item> getReturnedItems(){
        ArrayList<Item> list = new ArrayList<>();
        for(Item i : items){
            if (i.dateReturned != null) 
                list.add(i);
        }
        return list;
    }

    public ArrayList<Item> getLoanedItems(){
        ArrayList<Item> list = new ArrayList<>();
        for(Item i : items){
            if (i.dateLoaned != null) list.add(i);
        }
        return list;
    }
}
