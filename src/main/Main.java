package main;

import main.utils.BankAccount;
import main.utils.Calculator;
import main.utils.StringUtils;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
        public class Main {
            public static void main(String[] args) {

                BankAccount account = new BankAccount();
                account.deposit(1000);
                account.withdraw(250);
                System.out.println("BankAccount balance: " + account.getBalance());


                Calculator calc = new Calculator();
                System.out.println("Calculator add: " + calc.add(5, 3));
                System.out.println("Calculator divide: " + calc.divide(10, 2));


                StringUtils utils = new StringUtils();
                String testStr = "Level";
                System.out.println("Is '" + testStr + "' palindrome? " + utils.isPalindrome(testStr));
                System.out.println("Reverse of 'Hello': " + utils.reverse("Hello"));
                System.out.println("Is blank: " + utils.isBlank("   "));
    }
}