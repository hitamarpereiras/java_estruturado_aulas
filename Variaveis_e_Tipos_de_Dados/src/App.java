public class App {
    public static void main(String[] args) throws Exception {
        // Tipo - nomeDaVariavel - valorDaVariavel

        // Tipos inteiros

        byte byteVar = 127;
        short shortVar = 32727;
        int intVar = 2147483647;
        long longVar = 9223372036854775807L; // Nescessário o 'L' no final para indicar que é um long

        // Variáveis de ponto flutuante

        float floatVar = 75.26f;

        System.out.println("Variaveis inteiras:");
        System.out.println("Valor da variável byte: " + byteVar);
        System.out.println("valor da variavel short: " + shortVar);
        System.out.println("valor da variavel int: " + intVar);
        System.out.println("valor da variavel long: " + longVar);
        System.out.println("\n");

        System.out.println("Variaveis ponto flutuante:");
        System.out.println("Valor da variavel float: " + floatVar);
    }
}
