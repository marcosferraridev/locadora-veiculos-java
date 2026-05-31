# Instruções do Exercício

Este trabalho é sobre tratamento de exceções em Java com `try`, `catch` e `finally`.

## Requisitos

1. **Criar uma exceção personalizada**
   - Crie uma classe de exceção própria, por exemplo:
     - `SaldoInsuficienteException`
     - `AtributosNaoPermitidosException`
   - A classe deve herdar de um tipo adequado da hierarquia de exceções do Java.

2. **Implementar tratamento robusto na classe principal (ou de controle)**
   - O fluxo principal deve conter:
     - `try`: bloco onde o método crítico é executado.
     - `catch` específico: captura da exceção personalizada criada por você.
     - `catch` genérico: captura de exceções inesperadas (`Exception` ou `RuntimeException`), como `NullPointerException` ou divisão por zero.
     - `finally`: execução obrigatória de limpeza de recursos (exemplo: fechar conexão simulada ou registrar log de encerramento).

## Entrega

A entrega inclui:

- Código-fonte.
- Vídeo explicativo de até **7 minutos**.

Observações:

- O vídeo deve focar em fundamentos e arquitetura do código.
- Não é obrigatório mostrar o rosto; áudio é suficiente.

## Roteiro obrigatório do vídeo

1. **Hierarquia de exceções (teoria)**
   - Explique onde sua exceção personalizada se encaixa na hierarquia do Java.
   - Mostre a relação entre `Throwable`, `Exception`, `RuntimeException` e sua classe.

2. **Análise de código linha a linha**
   - Mostre a estrutura da classe de exceção.
   - Explique o bloco `try-catch-finally`.
   - Justifique a ordem dos `catch` (específico antes do genérico) e o que aconteceria se fosse invertida.
   - Explique o papel prático do bloco `finally`.

3. **Demonstração prática (live demo)**
   - Altere parâmetros de execução (ou crie cenários separados) para demonstrar:
     - **Cenário A:** execução com sucesso (sem entrar em `catch`, mas com execução de `finally`).
     - **Cenário B:** violação de regra de negócio, caindo no `catch` da exceção personalizada.
     - **Cenário C:** erro inesperado induzido (exemplo: `null` ou divisão por zero), tratado pelo `catch` genérico.

## Regras gerais

- Trabalho individual.

## Critérios de correção

Cada tópico será avaliado pela execução correta e pela clareza na explicação dos conceitos e do funcionamento do código.
