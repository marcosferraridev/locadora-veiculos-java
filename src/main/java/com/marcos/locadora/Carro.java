package com.marcos.locadora;

public class Carro extends Veiculo implements Locavel {


    public Carro(String modelo, String marca, String placa, int ano, double valordiaria){

        super(modelo, marca, placa, ano, valordiaria);
    }

    @Override
    public double calculoDiaria(int dias){
        return getValordiaria() * dias;
    }

    @Override
    public void alugar(){
        if(isDisponivel()){
            setDisponivel(false);
            System.out.println(getModelo() + " alugado(a)!");
        } else {
            System.out.println(getModelo() + " Indisponivel!");
        }
    }

    @Override
    public void devolver(){
        if(isDisponivel()){

            System.out.println("Este veiculo ja está disponivel, certifique-se de que o indice está correto!");

        } else {

            setDisponivel(true);
            System.out.println("Veiculo devolvido com sucesso! Tenha um ótimo dia!");
        }
    }


    //sobscreve o metodo da classe abstrata
    @Override
    public void exibir(){

        System.out.println("\n--CARRO--\n");
        System.out.println("Modelo: " + getModelo());
        System.out.println("Marca: " + getMarca());
        System.out.println("Placa: " + getPlaca());
        System.out.println("Ano: " + getAno());
        System.out.println("Valor da diária: R$" + getValordiaria());

        exibirDisponibilidade();
    }


}
