# Java – Programação Orientada a Objetos

Exercícios feitos durante a faculdade de **Ciência da Computação** (Dom Helder Escola Superior) para praticar os conceitos básicos de **orientação a objetos em Java**.

## Projetos

| Pasta | O que faz | Conceitos praticados |
|---|---|---|
| [AGENDA](AGENDA) | Cadastra contatos com e-mail, endereço residencial e comercial e vários telefones, e lista os contatos no final | Classes, encapsulamento (getters/setters), **composição** entre objetos, `ArrayList` |
| [BIBLIOTECA](BIBLIOTECA) | Registra o empréstimo de um livro para uma pessoa, com data de início e vencimento | Associação entre classes (Pessoa, Livro, Empréstimo), construtores, `toString()` |
| [CARRO](CARRO) | Lê a placa e o ano de 5 carros, calcula o imposto de cada um pela idade e mostra o total e quantos são isentos | Vetor de objetos, métodos com regra de negócio |
| [PESSOA](PESSOA) | Lê nome e idade e calcula a idade em meses e a idade em 2050 | Primeira classe, construtor e métodos |

## Como executar

Cada pasta é um programa independente. Exemplo com a Agenda:

```bash
cd AGENDA
javac *.java
java Agendamain
```

## Tecnologias

- Java
- `Scanner` para entrada de dados pelo terminal

---
Feito por [Bernardo de Sousa Franco](https://www.linkedin.com/in/bernardo-de-sousa-franco) durante os estudos.
