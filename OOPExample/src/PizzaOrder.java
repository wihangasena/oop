/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
public class PizzaOrder {
    private Pizza[] pizzas;
    private int pizzaCount;

    public PizzaOrder() {
        pizzas = new Pizza[3]; // maximum 3 pizzas
        pizzaCount = 0;
    }

    public void addPizza(Pizza pizza) {
        if (pizzaCount < 3) {
            pizzas[pizzaCount] = pizza;
            pizzaCount++;
        } else {
            System.out.println("Order is full! Cannot add more pizzas.");
        }
    }

    public double calcTotal() {
        double total = 0;

        for (int i = 0; i < pizzaCount; i++) {
            total += pizzas[i].calcCost();
        }

        return total;
    }
}
    

