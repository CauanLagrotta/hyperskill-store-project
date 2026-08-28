package calculator;

import java.util.List;
import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
       List<Products> incomes = List.of(
           new Products("Bubblegum", 202.0),
           new Products("Toffee", 118.0),
           new Products("Ice cream", 2250.0),
           new Products("Milk chocolate", 1680.0),
           new Products("Doughnut", 1075.0),
           new Products("Pancake", 80.0)
       );

       System.out.println("Earned amount:");

       incomes.stream()
           .map(product -> product.name + ": " + product.price)
           .forEach(System.out::println);

       Double totalIncome = incomes.stream()
           .map(product -> product.getPrice())
           .reduce(0.0, (acc, current) -> acc + current);

       System.out.println("\n");

       System.out.println("Income: " + totalIncome);

       // ===============================================================

       Scanner scanner = new Scanner(System.in);

       System.out.print("Staff expenses: ");
       double staffExpenses = scanner.nextDouble();
       System.out.println("> " + staffExpenses);

       System.out.print("Other expenses: ");
       double otherExpenses = scanner.nextDouble();
       System.out.println("> " + otherExpenses);

       double expensesCalculate = totalIncome - staffExpenses - otherExpenses;
       System.out.print("Net income: $" + expensesCalculate);

       scanner.close();
    }
}