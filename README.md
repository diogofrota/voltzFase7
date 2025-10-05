# 🪙 AtivFase6 — Sistema de Investimentos em Criptomoedas

## 📘 Descrição Geral

O **AtivFase6** é um sistema em **Java** desenvolvido como projeto acadêmico na **FIAP**, com o objetivo de simular uma aplicação de **investimentos em criptomoedas**.  
O sistema permite o **cadastro, listagem, atualização e exclusão** de usuários, criptomoedas e aplicações financeiras, utilizando o padrão **DAO (Data Access Object)** e conexão com banco de dados via **JDBC**.

A aplicação foi estruturada seguindo boas práticas de **modularização**, **camadas separadas por responsabilidade** e **organização por pacotes**.

---

## 🧩 Funcionalidades Principais

### 👤 Usuário
- Criar novo usuário  
- Listar usuários cadastrados  
- Atualizar telefone de um usuário existente  
- Excluir usuário  

### 💰 Criptomoeda
- Cadastrar nova criptomoeda  
- Listar criptomoedas disponíveis  
- Atualizar valor de uma criptomoeda  
- Excluir criptomoeda  

### 📊 Aplicação
- Criar nova aplicação de investimento (associando usuário e criptomoeda)  
- Listar aplicações realizadas  
- Excluir uma aplicação existente  

---

## 🏗️ Estrutura do Projeto

```
ativFase6/
 ├── src/
 │   ├── ConectDb/
 │   │   └── ConnectionFactory.java        # Classe de conexão com o banco de dados
 │   │
 │   ├── DAO/
 │   │   ├── AplicaDAO.java               # CRUD de Aplicações
 │   │   ├── CriptoDAO.java               # CRUD de Criptomoedas
 │   │   └── UsuariDAO.java               # CRUD de Usuários
 │   │
 │   ├── model/
 │   │   ├── Aplicacao.java               # Classe modelo de Aplicação
 │   │   ├── Criptomoeda.java             # Classe modelo de Criptomoeda
 │   │   ├── Usuario.java                 # Classe modelo de Usuário
 │   │   └── Main.java                    # Menu principal (console)
 │
 ├── db/                                  # Scripts SQL (opcional)
 ├── pom.xml                              # Configurações Maven
 ├── readme.md                            # Este arquivo
 └── .gitignore
```

---

## ⚙️ Tecnologias Utilizadas

- **Java 17+**
- **JDBC (Java Database Connectivity)**
- **Oracle Database (compatível com 12c+)**
- **Maven**
- **IntelliJ IDEA**
- **Padrão DAO (Data Access Object)**

---

## 🧠 Conceitos Aplicados

- **Programação Orientada a Objetos (POO)**
  - Encapsulamento  
  - Composição entre classes  
  - Reuso de código  

- **Acesso a Banco de Dados com JDBC**
  - Conexão e execução de queries SQL  
  - Manipulação de dados em tabelas de Usuário, Criptomoeda e Aplicação  

- **Estrutura em Camadas**
  - `model` → Representa as entidades  
  - `DAO` → Manipula dados no banco  
  - `ConectDb` → Cria a conexão  
  - `Main` → Interface de interação via terminal  

---

## 🧪 Execução

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/diogofrota/ativFase6.git
   cd ativFase6
   ```

2. **Abra o projeto no IntelliJ IDEA (ou outra IDE compatível).**

3. **Configure o banco de dados Oracle:**
   - Crie as tabelas conforme o script SQL fornecido na pasta `db/`
   - Ajuste as credenciais no arquivo `ConnectionFactory.java`

4. **Compile e execute:**
   ```bash
   mvn compile
   mvn exec:java
   ```

5. O sistema abrirá um menu interativo no console com as opções de **Usuário**, **Criptomoeda** e **Aplicação**.

---

## 🧱 Exemplo de Menu

```
==== MENU PRINCIPAL ====
1) Usuário
2) Criptomoeda
3) Aplicação
0) Sair
Escolha:
```

Cada módulo possui suas próprias opções de CRUD e retorna automaticamente ao menu principal.

---

## 📚 Objetivo Educacional

Este projeto foi desenvolvido como parte da **Fase 6 do curso de Engenharia de Software da FIAP**, com o objetivo de integrar os conceitos de **JDBC**, **DAO**, e **Programação Orientada a Objetos**, simulando um cenário real de controle de investimentos em criptomoedas.

---

## 👨‍💻 Autor

**Major Diogo Frota**  
📍 Polícia Militar do Estado do Rio de Janeiro  
🎓 FIAP — Engenharia de Software & Defesa Cibernética  
💻 Projetos em Java, Cibersegurança e Inovação Tecnológica  
🔗 [LinkedIn](https://www.linkedin.com/in/diogofrota)
