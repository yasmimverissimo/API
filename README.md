 🏗️ API de Gerenciamento de Obras

Esta é uma API REST desenvolvida em Java para o gerenciamento completo de obras, clientes, insumos e custos de construção. A aplicação permite rastrear o progresso financeiro e material de diferentes projetos de construção civil.

🚀 Tecnologias Utilizadas

Java (Linguagem principal)
Spring Boot (Framework para construção da API)
Maven (Gerenciador de dependências e automação de escopo)
Spring Data JPA (Persistência de dados)

📁 Estrutura de Entidades (Arquitetura)

A API possui os seguintes módulos de controle principais:
Clientes: Cadastro e dados das pessoas físicas ou jurídicas responsáveis pela obra.
Obras: Registro das construções em andamento e seus respectivos detalhes.
Materiais:Catálogo de insumos disponíveis para utilização nas construções (cimento, tijolos, fiação, etc.).
Gastos / Recursos: Vínculo de despesas e alocação de materiais específicos para cada obra.

🛠️ Funcionalidades e Endpoints principais

A API segue os padrões REST. Abaixo estão as rotas base configuradas no sistema:

| Funcionalidade | Endpoint Base | Operações Disponíveis |
| :--- | :--- | :--- |
| Clientes | `/clientes` | Cadastro, listagem, atualização e deleção |
| Obras | `/obras` | Gerenciamento de projetos de construção |
| Materiais | `/materiais` | Controle de estoque e catálogo de itens |
| Gastos | `/gastos-material` | Registro de saídas financeiras e consumo |

⚙️ Como Executar o Projeto Localmente

Pré-requisitos
* Java JDK instalado (versão recomendada para o seu projeto)
* Maven instalado

Passo a Passo

1. Clone o repositório:
   ```bash
   git clone https://github.com/yasmimverissimo/API.git
   ```

2. Navegue até a pasta do projeto:
   ```bash
   cd API/obra
   ```

3. Configure o banco de dados:
   Abra o arquivo `src/main/resources/application.properties` e ajuste as credenciais do seu banco de dados local (MySQL, PostgreSQL, H2, etc.).

4. Execute a aplicação via Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(No Windows, utilize `mvnw.cmd spring-boot:run`)*

⚠️ Tratamento de Erros

A API possui um gerenciador global de exceções (`GlobalExceptionHandler`), garantindo que erros de validação de regras de negócio (`BusinessException`) ou recursos não encontrados (`ResourceNotFoundException`) retornem respostas claras e padronizadas no formato JSON.
