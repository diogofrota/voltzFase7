# Projeto Voltz – Sprint 7
Sistema de gerenciamento com menus, submenus e integração com banco de dados.

## 🗂️ Estrutura Geral do Sistema
O projeto foi desenvolvido em Java seguindo o padrão de organização em pacotes, separando responsabilidades em camadas distintas. A estrutura contempla:

- **ConectDb** – contém a classe de conexão com o banco de dados.
- **DAO** – concentra todas as operações de acesso aos dados (CRUD).
- **model** – representa as entidades do sistema: Usuário, Criptomoeda e Aplicação.
- **Validador** – inclui regras de validação necessárias antes de gravar ou ler do banco.
- **Main** – ponto central do sistema, responsável pelos menus e execução do fluxo principal.
- **db** (ddl/dml) – scripts de criação e manipulação do banco de dados.

---

## 📌 Requisitos Atendidos (exigência do professor)

### ✔️ Classe Main como programa principal
A classe `Main` é responsável por iniciar o sistema, exibir o menu principal e direcionar o usuário para os submenus.

### ✔️ Sistema com menus e submenus
O programa apresenta um **menu principal**, que contém três módulos:

1. Usuário
2. Criptomoeda
3. Aplicação

Cada módulo possui um submenu próprio contendo opções de:

- **Incluir**
- **Listar**
- **Atualizar** (quando aplicável)
- **Excluir**
- **Buscar por chave única (CPF ou Sigla)**
- **Voltar**

Esse fluxo permite navegar entre os módulos facilmente, dando acesso completo às funcionalidades de CRUD.

---

## 📁 Submenus Implementados

### 🔹 Submenu de Usuário
Permite:
- Criar um novo usuário
- Listar todos os usuários
- Atualizar telefone
- Remover usuário
- Buscar usuário pelo CPF

---

### 🔹 Submenu de Criptomoeda
Permite:
- Criar criptomoeda
- Listar todas
- Atualizar preço
- Remover criptomoeda
- Buscar pela sigla

---

### 🔹 Submenu de Aplicação
Permite:
- Criar aplicação
- Listar aplicações realizadas
- Remover aplicação

---

## 🧠 Uso de ArrayList (Collections)
Antes de ler os dados no banco, os objetos podem ser manipulados em memória utilizando listas.  
Isso facilita validações e verificações antes da persistência.

---

## 🔍 Validações do Sistema
O pacote **Validador** foi criado para garantir:

- Dados obrigatórios preenchidos
- CPF válido para usuários
- Sigla válida e única para criptomoedas
- Preços e valores numéricos dentro das regras
- Evitar duplicações via consultas prévias ao BD

---

## 🗄️ Integração com Banco de Dados
O projeto realiza leitura e gravação utilizando:

- **ConnectionFactory** para abrir conexões
- **DAOs especializados** para cada entidade
- Insert, update, delete e select implementados individualmente
- Scripts DDL/DML incluídos dentro da pasta `db`

---

## 🏛️ Estrutura do Projeto (árvore do código)

- **src/**
    - **ConectDb/**
        - ConnectionFactory
    - **DAO/**
        - AplicaDAO
        - CriptoDAO
        - UsuariDAO
    - **model/**
        - Aplicacao
        - Criptomoeda
        - Usuario
    - **Validador/**
        - Validador
    - Main
- **db/**
    - ddl/
    - dml/
- pom.xml
- README.md

---

## 🚀 Conclusão
O sistema atende integralmente às exigências:

- Contém menus e submenus completos
- Executa CRUD para todas as entidades
- Aplica validações
- Integra com banco de dados
- Utiliza estrutura organizada com pacotes
- Possui scripts de banco e DAO para cada módulo

O projeto está pronto para entrega da Sprint.  
