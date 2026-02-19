/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author user
 */
public class PizzaMain {

    public static void main(String[] args) {

        Pizza p1 = new Pizza("large", 1, 1, 2);  // Example from question
        Pizza p2 = new Pizza("medium", 2, 1, 1);

        System.out.println(p1.getDescription());
        System.out.println(p2.getDescription());

        PizzaOrder order = new PizzaOrder();
        order.addPizza(p1);
        order.addPizza(p2);

        System.out.println("Total Order Cost: $" + order.calcTotal());
    }
}

