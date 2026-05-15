# 🚀 Java 21: Interfaces Funcionais, Lambdas e Streams

> Projeto didático em Java 21 criado para praticar **expressões lambda**, **interfaces funcionais da API do Java** e **Streams** de forma simples, direta e fácil de revisar.

Este repositório foi pensado como um material de consulta rápida para quem quer relembrar a sintaxe e o uso prático dos recursos funcionais mais comuns do Java moderno.

## ✨ O que este projeto demonstra

* Uso de **`Predicate`** para validações e filtros
* Uso de **`Function`** para transformar valores
* Uso de **`Consumer`** para executar ações sem retorno
* Uso de **`Supplier`** para fornecer valores
* Uso de **Streams** com `filter`, `map` e `forEach`
* Uso de **`record`** para modelar dados de forma enxuta

## 💡 Destaques do projeto

* Código curto, limpo e organizado
* Exemplo próximo do uso real do dia a dia
* Saída no terminal separada por blocos para facilitar a leitura
* Estrutura enxuta, ideal para estudo e revisão rápida
* Projeto em Java puro, sem frameworks

## 🧠 Conceitos aplicados

* `record`
* Interfaces funcionais prontas do Java
* Expressões lambda
* `Predicate<T>`
* `Function<T, R>`
* `Consumer<T>`
* `Supplier<T>`
* Streams
* `filter()`
* `map()`
* `forEach()`
* Method reference

## 🛠️ Tecnologias utilizadas

* Java 21
* Maven
* Aplicação de console

## 📁 Estrutura do projeto

```bash
src/main/java/com/matheusstopa/
├── Main.java
└── Produto.java
```

## ▶️ Como executar o projeto

### Pré-requisitos

* Java 21 instalado
* Maven instalado

### Passo a passo

1. Clone o repositório:

```bash
git clone https://github.com/Matheus-Batista-Stopa/java-21-interfaces-lambda-streams.git
```

2. Acesse a pasta do projeto:

```bash
cd java-21-interfaces-lambda-streams
```

3. Compile o projeto:

```bash
mvn clean compile
```

4. Execute a classe principal:

```bash
java -cp target/classes com.matheusstopa.Main
```

## 🧭 Saída esperada

Ao executar o projeto, o terminal exibe blocos separados demonstrando:

* lista de produtos
* validação com `Predicate`
* transformação com `Function`
* execução com `Consumer`
* geração com `Supplier`
* processamento com `Streams`

## 📌 Exemplos mostrados no código

* Filtrar produtos com preço maior que 100
* Transformar nomes para maiúsculo
* Imprimir objetos usando `Consumer`
* Criar um produto padrão com `Supplier`
* Percorrer a lista com `Stream` e imprimir apenas os nomes

## 🚧 Melhorias futuras

* Incluir exemplos adicionais com `Comparator`
* Adicionar exemplos de `Optional`
* Criar uma segunda versão com interfaces funcionais próprias
* Adicionar testes automatizados
* Mostrar exemplos de `map`, `sorted` e `reduce` em Streams

## 👨‍💻 Autor

Desenvolvido por **Matheus Stopa**.

LinkedIn: linkedin.com/in/matheus-batista-stopa

## 📄 Licença

Projeto criado para fins de estudo e portfólio.