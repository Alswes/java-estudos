# ☕ java-estudos

**Meus exercícios de Java básico, feitos para chegar à automação de testes com Selenium.**

Estou estudando Análise de Testes (QA). Muitas vagas da área pedem testes automatizados em Java com Selenium, então este repositório guarda o caminho desde os primeiros conceitos da linguagem. Cada exercício usa temas do meu dia a dia: pedidos de compra, entregas e casos de teste.

> Os exercícios são escritos por mim. Uso IA (Claude) como professor: ela explica o conceito e revisa o meu código, mas não escreve as respostas.

---

## 📂 O que tem aqui

| Arquivo | O que é |
| --- | --- |
| `Main.java` | Meu primeiro programa em Java: mostra uma mensagem na tela |
| `Exercicio1.java` | Variáveis e tipos: dados de um pedido de compra e o cálculo do valor total |
| `EXERCICIOS.md` | A lista completa dos exercícios, com o conceito de cada um |

---

## 🧩 O que é o `main`

Todo programa Java começa por um método chamado `main`. É a porta de entrada: quando o programa roda, o Java procura o `main` e executa o que está dentro dele, de cima para baixo.

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Java!");
