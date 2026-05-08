# 🎓 Sistema de Gestão Escolar - CRUD Alunos (JavaFX)

Este projeto consiste em uma aplicação desktop para gerenciamento de registros de alunos, desenvolvida em **JavaFX**. O
objetivo principal é demonstrar a implementação do padrão de arquitetura **BCE (Boundary, Control, Entity)** e o uso de
**Data Binding** para sincronizar a interface gráfica com o modelo de dados.

## 🏗️ Arquitetura do Projeto (BCE)

A aplicação está dividida em três camadas principais para garantir a organização e facilidade de manutenção:

* **Boundary (Fronteira):** Implementada com JavaFX. Define a interface do usuário (labels, campos de texto e botões) e
  lida com a entrada de dados.
* **Control (Controle):** Gerencia as regras de negócio, a lista de alunos e a lógica de persistência em memória. Faz a
  ponte entre a interface e os dados.
* **Entity (Entidade):** A classe `Aluno`, que representa o objeto de negócio com suas propriedades.

---

## 🛠️ Funcionalidades

* **Cadastro:** Adicionar novos alunos com validação de campos.
* **Consulta:** Visualização em tempo real dos alunos cadastrados em uma `TableView`.
* **Data Binding:** Uso de `Property` do JavaFX para vincular os `TextFields` diretamente aos atributos da entidade.

---

## 📋 Especificações da Entidade (Model)

Cada aluno possui os seguintes atributos:

| Campo          | Tipo        | Descrição                    |
|----------------|-------------|------------------------------|
| **ID**         | `long`      | Identificador único do aluno |
| **RA**         | `String`    | Registro Acadêmico           |
| **Nome**       | `String`    | Nome completo do estudante   |
| **Nascimento** | `LocalDate` | Data de nascimento           |

---

## 🚀 Como Executar

1. **Pré-requisitos:**

* Java JDK 21 ou superior.

2. **Clonar o repositório:**

```bash
git clone https://github.com/seu-usuario/nome-do-repositorio.git

```

3. **Execução via Terminal:**

   Utilize o comando correspondente ao seu sistema operacional na raiz do projeto:

- Windows (PowerShell ou Prompt):

```bash

.\gradlew.bat run

```

- **Linux / macOS:**

```bash

./gradlew run

```

---

## 🖥️ Layout da Interface

O design da aplicação segue o padrão de formulário superior para entrada de dados e uma tabela inferior para exibição:

```text
+-------------------------------------------------------+
|  ID: [          ]                                     |
|  RA: [          ]                                     | 
|  Nome: [                              ]               |
|  Nascimento: [ dd/mm/aaaa ]                           |
|                                                       |
|  [ Adicionar ]  [ Pesquisar ]                         |
+-------------------------------------------------------+
|  ID   |   RA   |      Nome      |    Nascimento       |
|-------|--------|----------------|---------------------|
|  1    | 12345  | João Silva     |    10/05/2000       |
+-------------------------------------------------------+

```

---

### 📝 Licença

Este projeto foi desenvolvido para fins didáticos. Sinta-se à vontade para utilizar e estudar!
