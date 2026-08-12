 Sistema de Conta Bancária (Desafio de Encapsulamento)
Este projeto implementa um sistema bancário robusto em Java, focado na aplicação prática do encapsulamento para proteger a integridade de dados sensíveis, como o saldo de um cliente.
 Objetivo
Demonstrar o uso de modificadores de acesso para ocultar a implementação interna e garantir que as regras de negócio sejam centralizadas na própria classe, evitando estados inconsistentes no objeto.
 Regras de Negócio Aplicadas
Conforme os requisitos do sistema e as boas práticas de OO, as seguintes regras foram implementadas:

    Proteção de Dados: Os atributos titular, saldo e limite são estritamente privados (private), impedindo o acesso ou modificação direta por outras classes.
    Saldo Inicial: Toda conta é instanciada obrigatoriamente com o saldo zerado.
    Depósito Validado: O método depositar(double valor) só processa a operação se o valor for estritamente positivo, protegendo a conta contra depósitos negativos que poderiam burlar o sistema.
    Saque com Limite: O método sacar(double valor) verifica se a soma do saldo atual com o limite de crédito é suficiente para cobrir o valor solicitado, garantindo que o saldo não fique negativo além do permitido.
    Encapsulamento de Escrita: Não existe o método setSaldo(). O saldo só pode ser alterado através das operações legítimas de negócio (depósito e saque).
    Limite Imutável: O limite é definido apenas no momento da criação da conta através do construtor e não possui método para alteração posterior, garantindo segurança ao contrato inicial.

 Tecnologias

    Linguagem: Java
    Paradigma: Orientado a Objetos (com foco em ocultamento de informações).

 Estrutura de Arquivos

    ContaBancaria.java: Contém a lógica de negócio, atributos privados e métodos de validação.
    Principal.java: Classe com o método main, responsável por instanciar os objetos e gerenciar o menu de interação via terminal.

 Como Executar

    Compile a classe de lógica e o ponto de entrada:
    Inicie a aplicação:

 Conceitos Técnicos Utilizados

    Information Hiding: Ocultar como os dados são guardados, permitindo mudar a implementação interna (como o cálculo do saque) sem afetar quem usa a classe.
    Programação Voltada à Interface: O usuário interage apenas com os métodos públicos (getSaldo, sacar, depositar), sem precisar conhecer as variáveis internas.
    Validadores Internos: A classe assume a responsabilidade de julgar se um novo valor é válido, em vez de delegar essa tarefa ao programador que utiliza o sistema.
