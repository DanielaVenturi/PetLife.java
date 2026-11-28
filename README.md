
# Pet Life 🐾


Universidade da Região de Joinville – UNIVILLE

Desenvolvido por **Daniela Venturi, Ayme Adna, Carolina Vitória de Brum**  

## Disciplina e Cursos
Programação Orientada a Objetos

Engenharia de Software e Sistemas de Informação


---

## 1. Sobre o projeto

O Pet Life é um sistema desenvolvido em Java para auxiliar no gerenciamento de animais de estimação, seus tutores e os cuidados realizados.

O sistema funciona por meio de um menu interativo no terminal, permitindo cadastrar, consultar e editar informações.

## 2. Objetivo

O objetivo do projeto é desenvolver uma aplicação que facilite a organização dos dados de animais e tutores, aplicando os principais conceitos da Programação Orientada a Objetos.

## 3. Funcionalidades

- Cadastro de tutores.
- Cadastro de cachorros e gatos.
- Listagem de tutores cadastrados.
- Listagem de animais cadastrados.
- Cadastro e listagem de cuidados.
- Associação de animais aos seus tutores.
- Consulta dos animais de cada tutor.
- Edição dos dados dos animais.
- Armazenamento dos dados em arquivos para manter as informações após o encerramento do programa.

## 4. Conceitos de Programação Orientada a Objetos

O projeto utiliza os seguintes conceitos:

- **Abstração:** representação de entidades do mundo real, como animais, tutores e cuidados.
- **Encapsulamento:** utilização de atributos privados e métodos getters e setters.
- **Herança:** as classes `Cachorro` e `Gato` herdam características da classe `Animal`.
- **Polimorfismo:** implementação do método `emitirSom()` de formas diferentes nas classes `Cachorro` e `Gato`.
- **Interfaces:** utilização da interface `Identificavel` para padronizar a identificação dos objetos.
- **Relacionamentos entre classes:** associação entre tutores, animais e cuidados.


## 5. Persistência de dados

O sistema utiliza arquivos `.dat` para armazenar as informações de tutores, animais e cuidados.

Dessa forma, os dados podem ser recuperados quando o programa é executado novamente.

## 6. Como executar

1. Clone este repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Aguarde a configuração do projeto Java.
4. Localize a classe `Main.java`.
5. Execute o método `main()` para iniciar o sistema.

---

Desenvolvido por **Daniela Venturi, Ayme Adna, Carolina Vitória de Brum**  

Universidade da Região de Joinville – UNIVILLE
