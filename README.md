Sistema de Veículos em uma Locadora
Descrição

Este projeto foi desenvolvido como parte da disciplina Estrutura de Dados, com o objetivo de aplicar os conceitos de abstração, herança, encapsulamento e polimorfismo em Java.

O sistema simula a gestão de veículos em uma locadora, armazenando informações de diferentes tipos de veículos e calculando o valor do aluguel de acordo com regras específicas.

Requisitos do Exercício

Criar uma classe abstrata Veiculo com atributos:

marca (String)

modelo (String)

ano (int)

valorDiaria (double)

placa (String)

Implementar métodos getters e setters.

Adicionar o método abstrato:

public abstract double calcularAluguel(int dias);


Criar subclasses especializadas:

Carro → atributo quantidadePortas (int) + taxa fixa de R$ 50,00 de limpeza.

Moto → atributo cilindrada (int) + 5% de desconto no valor total.

Caminhao → atributo capacidadeCarga (double) + taxa fixa de R$ 200,00 de manutenção.

Na classe principal (Main), criar uma lista de veículos, instanciar objetos de diferentes tipos e imprimir:

Modelo

Placa

Valor do aluguel

Objetivos do Exercício

✔ Aplicar abstração com a classe Veiculo.
✔ Utilizar herança nas subclasses Carro, Moto e Caminhao.
✔ Garantir encapsulamento nos atributos privados.
✔ Demonstrar polimorfismo no cálculo do aluguel.

Estrutura do Projeto
SistemaLocadora/
├── src/
│   ├── Veiculo.java        # Classe abstrata
│   ├── Carro.java          # Subclasse com taxa de limpeza
│   ├── Moto.java           # Subclasse com desconto
│   ├── Caminhao.java       # Subclasse com taxa de manutenção
│   ├── Main.java           # Classe principal para execução
└── README.md

▶Como Executar

Abra o projeto no Eclipse.

Garanta que o JDK esteja configurado corretamente.

Localize a classe Main.java.

Execute o programa com Run → Java Application.

Exemplo de Saída Esperada
Carro - Placa: ABC1234 - Aluguel: R$ 1050.00
Moto - Placa: XYZ9876 - Aluguel: R$ 570.00
Caminhao - Placa: TRK5555 - Aluguel: R$ 2200.00

Referências

Apostila da disciplina Estrutura de Dados

Documentação oficial Java: https://docs.oracle.com/javase/
