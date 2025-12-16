public class calculadora {
    
    // Método para sumar dos números
    public static double sumar(double a, double b) {
        return a + b;
    }
    
    // Método para restar dos números
    public static double restar(double a, double b) {
        return a - b;
    }
    
    // Método para multiplicar dos números
    public static double multiplicar(double a, double b) {
        return a * b;
    }
    
    // Método para dividir dos números
    public static double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Error: No se puede dividir por cero");
            return 0;
        }
        return a / b;
    }
    
    // Método principal para probar la calculadora
    public static void main(String[] args) {
        // Ejemplos de uso
        double num1 = 10;
        double num2 = 5;
        
        System.out.println("=== Calculadora ===");
        System.out.println("Número 1: " + num1);
        System.out.println("Número 2: " + num2);
        System.out.println();
        
        System.out.println("Suma: " + num1 + " + " + num2 + " = " + sumar(num1, num2));
        System.out.println("Resta: " + num1 + " - " + num2 + " = " + restar(num1, num2));
        System.out.println("Multiplicación: " + num1 + " * " + num2 + " = " + multiplicar(num1, num2));
        System.out.println("División: " + num1 + " / " + num2 + " = " + dividir(num1, num2));
    }
}

