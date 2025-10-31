package veiculo;

import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== TESTE DE POLIMORFISMO - VEÍCULOS ===");
        System.out.println("Pressione Enter para testar veículos...");
        scanner.nextLine();

        TesteVeiculos.executar();
        
        System.out.println("\nFim do teste!");
        scanner.close();
    }
}
