# Gerador de Gráfico

Programa em Java que sorteia números aleatórios dentro de um intervalo e gera uma página HTML com um gráfico de linha desses valores (Google Charts).

![Java](https://img.shields.io/badge/Java-17%2B-orange)

## Contexto

Exercício da disciplina **Programação Orientada a Objetos I** (Ciência da Computação, IFC Campus Rio do Sul) para praticar laços, `Random` e gravação de arquivo.

## Como funciona

1. Pergunta quantos números gerar (precisa ser maior que zero)
2. Pergunta o mínimo e o máximo (o máximo não pode ser menor que o mínimo)
3. Sorteia os números com `Random` e monta o HTML com os pares `[posição, valor]`
4. Grava `grafico.html` no diretório atual; abra no navegador para ver o gráfico (precisa de internet, pois carrega o Google Charts)

O `GeradordeGrafico/grafico.html` que já está no repositório é o resultado de uma execução de exemplo.

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)
- Navegador com internet para ver o gráfico

## Como rodar

```bash
cd GeradordeGrafico
javac -encoding UTF-8 -d out src/Main.java
java -cp out Main
# depois abra GeradordeGrafico/grafico.html no navegador
```

## Estrutura

```
GeradordeGrafico/
├── src/Main.java
└── grafico.html     # saída de exemplo
```

## Status e próximos passos

Concluído. Ideias:

- Usar `StringBuilder` em vez de concatenar `String` dentro do laço
- Tratar entrada não numérica (`InputMismatchException`)
- Receber o nome do arquivo de saída por argumento

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul
