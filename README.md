# Cadastro de Ninjas 👊🥷

Este projeto em Java demonstra o uso de **Generics**, **LinkedList** e **POO** através de um cadastro simples de Ninjas.  
O usuário pode adicionar, remover e listar ninjas em uma lista dinâmica pelo console.

---

## ✅ Funcionalidades

O sistema permite:

1. Cadastrar Ninja  
2. Remover Ninja por índice  
3. Listar todos os Ninjas cadastrados  
4. Acessar Ninja pelo índice  
5. Adicionar Ninja no início da lista  
0. Finalizar o programa  

---

## 📌 Estrutura do Projeto

### Classe Ninja
Representa um ninja com:

- Nome  
- Idade  
- Vila  

Inclui métodos getters/setters e sobrescrita de toString para exibição formatada.

### Classe Cadastro<T>
Classe genérica para manipulação da lista com LinkedList:

Métodos disponíveis:
- cadastrarObjeto(T objeto)
- removerObjeto(T objeto)
- removerPorIndice(int indice)
- listarObjeto()
- acessarPorIndice(int indice)
- adicionarNoInicio(T objeto)

### Classe Main
Interface via console utilizando Scanner para interação com o usuário.
