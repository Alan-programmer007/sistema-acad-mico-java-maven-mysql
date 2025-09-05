# 🎓 Sistema Acadêmico - CRUD de Alunos

Aplicação em **Java** com **Maven** e **MySQL** que implementa um sistema CRUD (Create, Read, Update, Delete) para gerenciamento de alunos.  
O projeto segue boas práticas de programação e utiliza **DAO (Data Access Object)** para separar a lógica de persistência do banco de dados.

---

## 📌 Descrição

O **Sistema Acadêmico** é um projeto simples em linha de comando que permite:

- 📥 Cadastrar alunos
- 📋 Listar alunos
- 🔍 Buscar aluno pelo nome
- ✏️ Atualizar informações de um aluno
- ❌ Deletar aluno

Ele utiliza **MySQL** para persistência de dados e **JDBC** para comunicação entre a aplicação e o banco.

---

## 🧪 Tipo do Projeto

**Projeto Back-end (Console Application)**  
- Desenvolvido em **Java**  
- Gerenciado com **Maven**  
- Persistência em **MySQL**

---

## 🛠️ Tecnologias Utilizadas

- **Java 21** (compatível também com versões anteriores estáveis)  
- **Maven** (gerenciador de dependências e build)  
- **MySQL** (banco de dados relacional)  
- **JDBC** (para conexão ao banco)  

---

## 🚀 Funcionalidades

- ➕ **Cadastrar Aluno** (nome e e-mail)  
- 📖 **Listar Alunos** (todos os registros do banco)  
- 🔎 **Buscar Aluno** pelo nome  
- 📝 **Atualizar Aluno** (nome e e-mail)  
- 🗑️ **Deletar Aluno** pelo ID  

---

## 📂 Estrutura de Pastas

```bash
src/
├── main/java/
│   ├── conexao/         # Classe responsável pela conexão com o banco (Conexao.java)
│   ├── DAO/             # Classe DAO para operações no banco (AlunoDAO.java)
│   ├── entiny/          # Classe de modelo (Aluno.java)
│   └── br/com/main/     # Classe principal com o menu e execução do programa (App.java)
│
└── main/resources/      # Arquivos de configuração (se necessário)
```

---

## ⚙️ Configuração e Execução

### 1. Configurar a conexão
No arquivo `Conexao.java`, preencha com suas credenciais:
```java
private static final String url = "jdbc:mysql://localhost:3306/sistema_academico";
private static final String user = "seu_usuario";
private static final String passoword = "sua_senha";
```

### 2. Executar a aplicação
Compile e rode o projeto com o Maven ou pela sua IDE (Eclipse, IntelliJ, VS Code, etc.).

---

## 🎮 Uso

Ao executar, o menu principal será exibido:

```
------ SISTEMA ACADÊMICO ------
1- Cadastrar aluno
2- Listar todos os alunos
3- Buscar por um aluno
4- Atualizar um aluno
5- Deletar um aluno
6- Sair
```

Basta selecionar a opção desejada e seguir as instruções no terminal.

---

## 👨‍💻 Autor

Desenvolvido por **Alan Silva**  
🔗 GitHub: [@Alan-programmer007](https://github.com/Alan-programmer007)

---

## 📄 Licença

Este projeto está sob a licença MIT.  
Sinta-se livre para usar, modificar e compartilhar.
