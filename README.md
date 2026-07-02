# Gerenciador de Processos

### 📊 Status do Projeto
🚀 Concluído (Etapa 5)

---

### 🎯 Objetivo do Software
Sistema desenvolvido para o Projeto Integrador com foco no gerenciamento e rastreamento de ordens de serviços industriais e suas respectivas operações técnicas, além do controle de usuários por cargos.

---

### 📋 Funcionalidades do Sistema (Requisitos)

* **RF01 - Cadastro e Autenticação de Usuários:** O sistema deve permitir o cadastro de usuários contendo nome, e-mail, senha e cargo técnico (Técnico, Projetista ou Ferramenteiro).
* **RF02 - Gerenciamento de Ordens de Serviço:** O sistema deve permitir a abertura e o controle de Ordens com número identificador único, nome do projeto, data de início e status do processo.
* **RF03 - Vinculação de Operações Técnicas:** O sistema deve permitir cadastrar múltiplas operações (etapas de fabricação) amarradas diretamente a uma Ordem de Serviço principal.
* **RF04 - Exclusão em Cascata (ON DELETE CASCADE):** Caso uma Ordem de Serviço seja deletada, o sistema deve remover automaticamente todas as operações vinculadas a ela no banco de dados.
* 
---

### 🛠️ Tecnologias Aplicadas
* **Linguagem:** Java (Java SE)
* **Interface Gráfica:** Java Swing (JFrame, JTable, JTextField)
* **Banco de Dados:** MySQL (com sintaxe AUTO_INCREMENT)
* **Persistência de Dados:** Padrão DAO com driver JDBC nativo e consultas relacionais.
* **Versionamento:** Git e GitHub

---

### 👥 Time de Desenvolvedores
* **Marcelo Moreira** - Desenvolvedor Java / Aluno do Curso
