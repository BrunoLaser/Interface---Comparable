# Projeto Interface Comparable em Java

Este projeto é um exemplo simples em Java que demonstra como utilizar a interface `Comparable` para definir uma ordem natural para objetos customizados.

## Descrição

A aplicação lê dados de funcionários (nome e salário) de um arquivo de texto, armazena esses dados em uma lista de objetos `Employee` e, em seguida, ordena essa lista com base no critério definido na implementação do método `compareTo`. Finalmente, a lista ordenada é impressa no console.

O objetivo principal é ilustrar como `Collections.sort()` utiliza a implementação de `Comparable` em uma classe para ordenar coleções de seus objetos.

## Funcionalidades

- Leitura de dados de um arquivo `.txt` no formato CSV (vírgula como separador).
- Criação de uma lista de objetos `Employee`.
- Implementação da interface `Comparable<Employee>` para ordenar funcionários por salário (ordem crescente).
- Utilização de `Collections.sort()` para ordenar a lista.
- Impressão da lista ordenada no console.

## Estrutura do Projeto

```
/
├── src/
│   ├── App.java                  # Classe principal que executa a aplicação
│   ├── entities/
│   │   └── Employee.java         # Classe de modelo que representa um funcionário
│   └── arquivos/
│       └── lista.txt             # Arquivo de entrada com os dados dos funcionários
└── README.md                     # Este arquivo
```

## Como Executar

1. Certifique-se de que você tem o JDK (Java Development Kit) instalado.
2. Crie o arquivo `src/arquivos/lista.txt` com o seguinte formato (um funcionário por linha):

    ```
    Nome,Salario
    Maria Brown,4300.00
    Alex Green,3100.00
    Bob Grey,3100.00
    Anna White,5000.00
    ```

3. Compile os arquivos `.java`.
4. Execute a classe `App`. A saída no console será a lista de funcionários ordenada por salário.
