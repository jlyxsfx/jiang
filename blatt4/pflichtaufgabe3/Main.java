// Ab hier soll alles wie auf dem Aufgabenblatt beschrieben implementiert werden.
import ware.Item;

public class Main{
    static void main(){
        Item i1 = new Item("Apfel", 6, 0.45);
        Item i2 = new Item("Milch", 2, 1.19);
        Item i3 = new Item("Brot", 1, 2.59);
        Item i4 = new Item("Schokolade", 3, 1.49);
        Item i5 = new Item("Kaffee", 2, 6.99);
        Item[] items = {i1, i2, i3, i4, i5};
        for (Item item : items){
            IO.println(item);
        }
    } 
}
