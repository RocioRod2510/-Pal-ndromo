import java.util.Scanner;
 public class Palindromo {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Ingresa una cadena de texto: ");
         String texto = sc.nextLine();
         if (esPalindromo(texto)) {
             System.out.println("Es palíndromo");
         } else {
             System.out.println("No es palíndromo");
         }
         sc.close();
     }
     public static boolean esPalindromo(String texto) {
         String textoSinEspacios = texto.replaceAll("\\s+", "").toLowerCase();
         String inverso = new StringBuilder(textoSinEspacios).reverse().toString();
         return textoSinEspacios.equals(inverso);
     }
 }