package ware;

public class Item{
    //Attribute der Klasse Item
    private String name;
    private int anzahl;
    private double preis;
    
    //Konstruktor
    public Item(String name, int anzahl, double preis){
        this.name = name;
        this.anzahl = anzahl;
        this.preis = preis;
    }
    
    //Get-Methoden
    public String getName(){
        return name;
    }
    
    public int getAnzahl(){
        return anzahl;
    }
    
    public double getPreis(){
        return preis;
    }
    
    //Andere Methoden
    //Gibt den Gesamtpreis in Euro zurück.
    public double getGesamtPreis(){
        return anzahl * preis;
    }
    
    //Erlaubt IO.println(item)
    public String toString(){
        return anzahl + "x " + name + ", Gesamtpreis: " + String.format("%.2f", getGesamtPreis()) + " Euro";
    }
}
