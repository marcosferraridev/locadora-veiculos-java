package com.marcos.locadora;

public class Moto extends Veiculo implements Locavel {

    private int cilindrada;

    public Moto(String modelo, String marca, String placa, int ano, double valordiaria, int cilindrada){

        super(modelo, marca, placa, ano, valordiaria);
        this.cilindrada = cilindrada;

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

    @Override
    public void exibir(){

        System.out.println("\n--MOTO--\n");
        System.out.println("Modelo: " + getModelo());
        System.out.println("Marca: " + getMarca());
        System.out.println("Placa: " + getPlaca());
        System.out.println("Ano: " + getAno());
        System.out.println("Cilindrada: " + cilindrada);
        System.out.println("Valor da diária: R$" + getValordiaria());

        exibirDisponibilidade();
    }
}
