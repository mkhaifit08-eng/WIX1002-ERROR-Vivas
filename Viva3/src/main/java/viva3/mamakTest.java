/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.viva3;
import java.util.*;

/**
 *
 * @author fawwa
 */


class Menuitem{
    
    private String dish ;
    private double price ;
    
    
    public Menuitem(String dish , double price ) {
        this.dish = dish ;
        this.price = price ;
    }
    
    public String getdish () {return dish ; }
    public double getprice (){return price ;}
    
}

class OrderLine {
    
    private int quantity ;
    private Menuitem item ;
    
    
    public OrderLine(Menuitem item , int quantity ) {
        this.item = item ;
        this.quantity = quantity ;
    }
    
    
    public Menuitem getitem() { return item; }
    public int getquantity() { return quantity; }
    
    
    public void add(int add){
        this.quantity += add ;
    }
    
    public double total(){
        return item.getprice() * quantity ;
    }
}



class Order {
    
    private int table ;
    private ArrayList <OrderLine> listorder;
    
    
    public Order(int table){
        this.table = table ;
        this.listorder = new ArrayList<>();
    }
    
    public int gettable(){ return table ; }
    
    public void additem(Menuitem item , int quantity){
        if(quantity <= 0 ){System.out.println("TABLE " + table + " IS INVALID" );}
        
        for(OrderLine utoh : listorder ){
            if(utoh.getitem().getdish().equals(item.getdish())){
                utoh.add(quantity);
                System.out.println("Table " + table + ": " + quantity + " more " + item.getdish()+ ".");
            }  
        }
        
        listorder.add(new OrderLine(item,quantity));
        System.out.println("Table " + table + ": " + quantity + " x " + item.getdish()+ " added.");
    }
     
    
    public double subtotal(){
        double sum = 0.0 ;
        for(OrderLine utoh : listorder ){
            sum += utoh.total();
        }
        return sum ;
    }
    
    public double service(){
        return subtotal() * 0.06 ;
    }
    
    
    public double getGrandtotal(){
        return subtotal() + service();
    }
    
    public void mergeWith(Order extra){
        for(OrderLine utoh : extra.listorder){
            this.additem(utoh.getitem() , utoh.getquantity());
        }
        extra.listorder.clear();
        System.out.println("Table " + extra.table + " merged into Table " + this.table + ".");   
    }
    
    public void printBill() {
        System.out.println("=========== RESTORAN ANNA MAMAK ===========");
        System.out.println("Table " + table);
        for (OrderLine line : listorder) {
            System.out.printf("%-20s x%-3d RM %6.2f%n",
                    line.getitem().getdish(),
                    line.getquantity(),
                    line.total());
        }
        System.out.println("-------------------------------------------");
        System.out.printf("%-25s RM %6.2f%n", "Subtotal", subtotal());
        System.out.printf("%-25s RM %6.2f%n", "Service charge (6%)", service() );
        System.out.printf("%-25s RM %6.2f%n", "TOTAL", getGrandtotal());
        System.out.println("===========================================");
    }
}





public class mamakTest {
 public static void main(String[] args) {
 Menuitem roti = new Menuitem("Roti Canai", 1.80);
 Menuitem tehTarik = new Menuitem("Teh Tarik", 2.50);
 Menuitem mee = new Menuitem("Mee Goreng Mamak", 7.50);
 Menuitem milo = new Menuitem("Milo Ais", 3.20);
 Order t5 = new Order(5);
 Order t6 = new Order(6);
 System.out.println("=== Taking orders ===");
 t5.additem(roti, 3);
 t5.additem(tehTarik, 2);
 t5.additem(roti, 1);
 t6.additem(mee, 2);
 t6.additem(milo, 0);
 t6.additem(milo, 2);
 t6.additem(tehTarik, 1);
 System.out.printf("%nTable 5 subtotal: RM%.2f%n", t5.subtotal());
 System.out.printf("Table 6 subtotal: RM%.2f%n", t6.subtotal());
 System.out.println("\n=== Table 6 friends join Table 5, one bill please! ===");
 t5.mergeWith(t6);
 System.out.printf("Table 6 subtotal now: RM%.2f%n%n", t6.subtotal());
 t5.printBill();
 }
}
