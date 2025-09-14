package trabalho;

import java.util.ArrayList;
import java.util.Scanner;

public class Aplicacao {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Veiculo> lista = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n===== SISTEMA DE CADASTRO DE VEÍCULOS =====");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Listar veículos");
            System.out.println("3 - Buscar veículo por placa");
            System.out.println("4 - Remover veículo por placa");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();
            scan.nextLine(); 

            switch (opcao) {
                case 1:
                    // Cadastro
                    System.out.print("Marca: ");
                    String marca = scan.nextLine();

                    System.out.print("Modelo: ");
                    String modelo = scan.nextLine();

                    System.out.print("Placa: ");
                    String placa = scan.nextLine();

                    System.out.print("Ano: ");
                    int ano = scan.nextInt();
                    scan.nextLine();

                    Veiculo v = new Veiculo(marca, modelo, placa, ano);
                    lista.add(v);

                    System.out.println("Veículo cadastrado com sucesso!");
                    break;

                case 2:
                    
                    if (lista.isEmpty()) {
                        System.out.println(" Nenhum veículo cadastrado.");
                    } else {
                        System.out.println("\n--- LISTA DE VEÍCULOS ---");
                        for (Veiculo veiculo : lista) {
                            System.out.println(veiculo + 
                                " | Tempo de uso: " + veiculo.calculaTempoUso() + " anos");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite a placa para buscar: ");
                    String buscaPlaca = scan.nextLine();
                    boolean encontrado = false;
                    for (Veiculo veiculo : lista) {
                        if (veiculo.getPlaca().equalsIgnoreCase(buscaPlaca)) {
                            System.out.println("🔎 Encontrado: " + veiculo);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Veículo não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Digite a placa para remover: ");
                    String removePlaca = scan.nextLine();
                    Veiculo remover = null;
                    for (Veiculo veiculo : lista) {
                        if (veiculo.getPlaca().equalsIgnoreCase(removePlaca)) {
                            remover = veiculo;
                            break;
                        }
                    }
                    if (remover != null) {
                        lista.remove(remover);
                        System.out.println("Veículo removido com sucesso!");
                    } else {
                        System.out.println("Veículo não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (opcao != 0);

        scan.close();
    }
}
