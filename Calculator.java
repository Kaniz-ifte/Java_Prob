class Calculator {
   public int add(int a, int b) {
       return a + b;
   }
   public int subtract(int a, int b) {
       return a - b;
   }
   public int multiply(int a, int b) {
       return a * b;
   }
  
   // Division with Exception Handling
   public int divide(int a, int b) {
       try {
           return a / b;
       } catch (ArithmeticException e) {
           System.out.println("Error: Division by zero is not allowed.");
           return 0;
       }
   }


   public static void main(String[] args) {
       Calculator calc = new Calculator();
       System.out.println("Sum: " + calc.add(10, 5));
       System.out.println("Difference: " + calc.subtract(10, 5));
       System.out.println("Product: " + calc.multiply(10, 5));
       System.out.println("Quotient: " + calc.divide(6, 3));
       System.out.println("Quotient: " + calc.divide(10, 0)); // Triggers exception
   }
}


