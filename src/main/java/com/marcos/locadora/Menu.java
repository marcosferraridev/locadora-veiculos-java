package com.marcos.locadora;

import java.util.Scanner;
import java.util.ArrayList;

public class Menu {

    private Scanner scanner = new Scanner(System.in);

    private ArrayList<Veiculo> veiculos = new ArrayList<>();

    private void cadastrarVeiculo(){

        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        System.out.println("3 - Caminhão");
        System.out.println("Digite sua opcao: ");

        int tipo = scanner.nextInt();
        scanner.nextLine();  // limpa o buffer

        System.out.println("Modelo do veiculo: ");
        String modelo = scanner.nextLine();

        System.out.println("Marca do veiculo: ");
        String marca = scanner.nextLine();

        System.out.println("Placa do veiculo: ");
        String placa = scanner.nextLine();

        System.out.println("Ano do veiculo: ");
        int ano = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Valor da diaria: ");
        double valorDiaria = scanner.nextDouble();
        scanner.nextLine();

        if(tipo == 1){

            Carro novoCarro = new Carro(modelo, marca, placa, ano, valorDiaria);
            veiculos.add(novoCarro);

        } else if (tipo == 2) {

            System.out.println("Cilindradas: ");
            int cilindradas = scanner.nextInt();

            Moto novaMoto = new Moto(modelo, marca, placa, ano, valorDiaria, cilindradas);
            veiculos.add(novaMoto);

        } else if (tipo == 3){

            System.out.println("Tipo de carga: ");
            String tipoCarga = scanner.nextLine();

            Caminhao novoCaminhao = new Caminhao(modelo, marca, placa, ano, valorDiaria, tipoCarga);
            veiculos.add(novoCaminhao);

        } else {
            System.out.println("Opção invalida! Tente novamente.");
        }
    }

    private void listarVeiculos(){

        if(veiculos.isEmpty()){
            System.out.println("\nNenhum veiculo cadastrado!\n");
            return;
        }

        System.out.println("---VEICULOS CADASTRADOS---");

        for(int i = 0; i < veiculos.size(); i++){

            System.out.println("\nIndice: " + i);

            veiculos.get(i).exibir();
        }
    }

    private void alugarVeiculo(){

        try {
            if(veiculos.isEmpty()){
                System.out.println("\nNenhum veiculo cadastrado!\n");
                return;
            }

            listarVeiculos();

            System.out.println("\nDigite o indice do veiculo desejado: ");
            int indice = scanner.nextInt();

            if(indice < 0 || indice >= veiculos.size()){
                throw new RegraAluguelException("Indice de veiculo invalido para aluguel.");
            }

            // pega o veiculo da lista na posicao escolhida
            Veiculo veiculo = veiculos.get(indice);

            if(!veiculo.isDisponivel()){
                throw new RegraAluguelException("O veiculo selecionado ja esta alugado.");
            }

            System.out.println("Quantos dias deseja alugar: ");
            int dias = scanner.nextInt();

            if(dias <= 0){
                throw new RegraAluguelException("A quantidade de dias deve ser maior que zero.");
            }

            double valor = ((Locavel) veiculo).calculoDiaria(dias);

            System.out.println("Valor total: R$ " + valor);

            System.out.println("Deseja confirmar pedido?");
            System.out.println("\n1 - sim");
            System.out.println("2 - nao");
            int escolha = scanner.nextInt();

            if(escolha == 1){

                // faz um casting para locavel, pois a classe veiculo nao tem o metodo alugar();
                ((Locavel) veiculo).alugar();

            } else {
                System.out.println("\nPedido cancelado\n!");
            }

        } catch (RegraAluguelException e) {
            System.out.println("\nRegra de negocio: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\nErro inesperado durante o aluguel: " + e.getMessage());
            scanner.nextLine();
        } finally {
            System.out.println("Finalizando operacao de aluguel (limpeza/encerramento).");
        }

    }

    private void devolverVeiculo(){
        if(veiculos.isEmpty()){
            System.out.println("Nenhum veiculo cadastrado!");
        }

        listarVeiculos();

        System.out.println("\nDigite o indice do carro a ser devolvido: ");
        int indice = scanner.nextInt();

        Veiculo veiculo = veiculos.get(indice);

        ((Locavel) veiculo).devolver();
    }

    public void exibirMenu(){

        int opcao;

        do {

            System.out.println("\n=======MENU LOCADORA=======\n");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Listar veículos");
            System.out.println("3 - Alugar veículo");
            System.out.println("4 - Devolver veículo");
            System.out.println("0 - Sair");
            System.out.println("Digite sua opcao: ");

            opcao = scanner.nextInt();

            switch (opcao){
                case 1:
                    cadastrarVeiculo();
                    break;

                case 2:
                    listarVeiculos();
                    break;

                case 3:
                    alugarVeiculo();
                    break;

                case 4:
                    devolverVeiculo();
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
            }

        } while(opcao != 0);
    }


}
