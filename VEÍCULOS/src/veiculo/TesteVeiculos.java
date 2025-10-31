package veiculo;

import java.util.Scanner;

public class TesteVeiculos {
	public static void executar() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== TESTE DE VEÍCULOS ===");
        System.out.println("Escolha um veículo:");
        System.out.println("1 - Carro");
        System.out.println("2 - Bicicleta");
        System.out.print("Opção: ");
        
        int opcao = scanner.nextInt();
        
        Veiculo veiculo;
        
        if (opcao == 1) {
            veiculo = new Carro();
        } else {
            veiculo = new Bicicleta();
        }
        
        System.out.print("Resultado: ");
        veiculo.mover();
        
        scanner.close();
    }
}
