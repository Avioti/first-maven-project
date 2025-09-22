package com.pluralsight;

public class ShoppingList {
    public static void main(String[] args) {
System.out.println("apple, orange, banana, pear, grape");

       String[] items = {"Milk", "Eggs", "Bread", "Butter", "Cheese", "Apples", "Bananas", "Chicken", "Rice", "Pasta"};
        System.out.println(String.join(", ", items));
    }
}
