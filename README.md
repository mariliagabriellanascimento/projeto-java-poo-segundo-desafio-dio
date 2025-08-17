# Jogo da Forca - Desafio DIO

📚 **Projeto desenvolvido como parte do Desafio "Entendendo Desafio" da DIO**, com o objetivo de aplicar conceitos de Programação Orientada a Objetos (POO) em Java. O projeto consiste na criação de um jogo tradicional da forca, onde o usuário tenta adivinhar uma palavra oculta, interagindo com o sistema via console.

## 🚀 Objetivos de Aprendizagem

Ao concluir este desafio, foram abordados e aplicados os seguintes conceitos:

- **Programação Orientada a Objetos (POO):** Criação de classes, objetos, métodos e encapsulamento.
- **Manipulação de Strings:** Processamento de palavras e controle de tentativas.
- **Listas e Enums:** Gerenciamento de tentativas, letras e palavras.
- **Exceções Personalizadas:** Criação e manipulação de erros específicos.
- **Lógica de Jogo e Interatividade:** Controle de fluxo do jogo com menus e entradas de dados.
- **Documentação e GitHub:** Estruturação clara da documentação técnica e utilização do GitHub como ferramenta de portfólio.

## 📝 Descrição do Desafio

Este laboratório tem como foco o uso dos conceitos de POO, onde você irá desenvolver a lógica de um jogo de forca simplificado. O sistema deve permitir ao usuário:

- **Escolher uma palavra oculta** e interagir com ela.
- **Adivinhar a palavra** digitando letras, com um número limitado de tentativas.
- **Visualizar a evolução do jogo** em um formato gráfico simples da forca.
- **Exibir mensagens de vitória ou derrota**, com o controle de tentativas.

## 🎮 Funcionalidades do Jogo

- **Escolha da Palavra:** A palavra oculta é escolhida aleatoriamente de uma lista de palavras predefinidas.
- **Entrada de Letras:** O jogador pode inserir uma letra por vez e o sistema informa se ela está correta.
- **Exibição do Progresso:** O sistema exibe a palavra com as letras descobertas e as tentativas restantes.
- **Gráficos da Forca:** Um gráfico simplificado da forca é atualizado a cada tentativa errada.
- **Mensagens de Vitória/Derrota:** O jogo termina quando o jogador adivinha a palavra ou esgota as tentativas.

## 🛠️ Tecnologias Utilizadas

- **Java 17+**
- **Programação Orientada a Objetos (POO)**
- **Git e GitHub** para versionamento e controle de código
- **Console (Terminal)** para interação com o usuário

## 🎯 Estrutura do Projeto

- **Classes:** Cada entidade do jogo foi modelada por uma classe (por exemplo, `JogoDaForca`, `PalavraOculta`, `Jogador`, etc.).
- **Métodos:** Foram criados métodos responsáveis por realizar as operações do jogo, como verificar letras, mostrar o progresso e controlar o estado do jogo.
- **Encapsulamento:** Variáveis e métodos privados para garantir que o código esteja estruturado de forma segura e eficiente.
- **Exceções Personalizadas:** Para tratar erros específicos, como tentativas inválidas ou palavras não encontradas.