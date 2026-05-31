package com.marcos.locadora;

public class RegraAluguelException extends RuntimeException {

    public RegraAluguelException(String mensagem) {
        /* Chama o construtor da classe pai (RuntimeException) e entrega a mensagem para ela.
         * Inicializa a exceção que ja existe na classe pai
         * Reaproveita o comportamento padrão do Java para armazenar e exibir a mensagem de erro, sem reimplementar isso.
         */
        super(mensagem);
    }
}
