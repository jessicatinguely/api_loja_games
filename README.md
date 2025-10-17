# Projeto Loja de Games - Backend com Spring Boot
 
<br />
 
<div align="center">
<img src="https://i.imgur.com/w8tTOuT.png" title="source: imgur.com" /> 
</div>
 
<br />
 
<div align="center">
<img src="https://img.shields.io/github/languages/top/jessicatinguely/api_loja_games?style=flat-square" />
<img src="https://img.shields.io/github/repo-size/jessicatinguely/api_loja_games?style=flat-square" />
<img src="https://img.shields.io/github/languages/count/jessicatinguely/api_loja_games?style=flat-square" />
<img src="https://img.shields.io/github/last-commit/jessicatinguely/api_loja_games?style=flat-square" />
<img src="https://img.shields.io/github/issues/jessicatinguely/api_loja_games?style=flat-square" />
<img src="https://img.shields.io/github/issues-pr/jessicatinguely/api_loja_games?style=flat-square" />
<img src="https://img.shields.io/badge/status-construção-yellow" alt="Status: Em Construção">
</div>
 
<br />
 
## 1. Descrição
 
<br />
 
A **API Loja de Games** é uma aplicação backend que permite gerenciar **produtos** e **categorias**, simulando o funcionamento de uma loja virtual de games.  
O projeto foi desenvolvido com fins educacionais para praticar conceitos de **API RESTful**, **Spring Boot**, **JPA/Hibernate** e integração com o **MySQL**.
 
Entre os principais recursos que uma loja de games oferece, destacam-se:
 
1. Cadastro, listagem, atualização e exclusão de **produtos**
2. Cadastro e gerenciamento de **categorias**
3. Associação entre **produto** e **categoria** (relacionamento *One-to-Many*)
4. Consultas filtradas por **nome**, **plataforma**, **categoria** e **preço**
 
<br />
 
## 2. Sobre esta API
 
<br />
 
A API **Loja de Games** foi desenvolvida utilizando **Java 17** e o **framework Spring Boot 3**, seguindo os princípios da Arquitetura **MVC** e **REST**.  
Ela oferece endpoints para o gerenciamento dos recursos **Categoria** e **Produto**, com regras de validação e boas práticas de desenvolvimento.
 
<br />
 
### 2.1. Principais funcionalidades da API:
 
<br />
 
1. CRUD completo de **Categorias** e **Produtos**
2. Consultas filtradas por **nome**, **categoria**, **plataforma** e **preço**
3. Associação de produtos a categorias (One-to-Many)
4. Validação de dados com **Jakarta Validation**
 
<br />
 
## 3. Diagrama de Classes
 
<br />
 
O **Diagrama de Classes** é um modelo visual usado na programação orientada a objetos para representar a estrutura do sistema e seus relacionamentos.
 
<br />
 
```mermaid
classDiagram
class Categoria {
  - id : Long
  - tipo : String
  - descricao : String
  - produtos : List<Produto>
}

class Produto {
  - id : Long
  - nome : String
  - descricao : String
  - preco : BigDecimal
  - estoque : Integer
  - condicao : CondicaoProduto
  - plataforma : Plataforma
  - garantiaMeses : Integer
  - imagemUrl : String
  - categoria : Categoria
}

Categoria "1" --> "0..*" Produto : classifica
```
 
<br />
 
## 4. Diagrama Entidade-Relacionamento (DER)
 
<br />
 
O **DER (Diagrama Entidade-Relacionamento)** do projeto **Loja de Games** representa a estrutura do banco de dados relacional e os vínculos entre as tabelas.
 
<br />
 
```mermaid
erDiagram
    tb_categorias ||--o{ tb_produtos : classifica

    tb_categorias {
        bigint id PK
        varchar tipo
        varchar descricao
    }

    tb_produtos {
        bigint id PK
        varchar nome
        varchar descricao
        decimal preco
        int estoque
        varchar condicao
        varchar plataforma
        int garantia_meses
        varchar imagem_url
        bigint categoria_id FK
    }
```
 
<br />
 
## 5. Tecnologias utilizadas
 
<br />
 
| Item                          | Descrição       |
| ----------------------------- | --------------- |
| **Servidor**                  | Tomcat (Spring Boot) |
| **Linguagem de programação**  | Java 17 |
| **Framework**                 | Spring Boot 3 |
| **ORM**                       | JPA + Hibernate |
| **Banco de dados Relacional** | MySQL |
| **Validação**                 | Jakarta Validation |
| **Testes e consumo da API**   | Insomnia |
 
<br />
 
## 6. Requisitos
 
<br />
 
Para executar o projeto localmente, você precisará:
 
- [Java JDK 17+](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- Banco de dados [MySQL](https://dev.mysql.com/downloads/)
- [Spring Tool Suite (STS)](https://spring.io/tools)
- [Insomnia](https://insomnia.rest/download)
 
<br />
 
## 7. Como Executar o projeto no STS
 
<br />
 
### 7.1. Importando o Projeto
 
1. Clone o repositório do Projeto [Loja de Games](https://github.com/jessicatinguely/api_loja_games) dentro da pasta do *Workspace* do STS:
 
```bash
git clone https://github.com/jessicatinguely/api_loja_games.git
```
 
2. **Abra o STS** e selecione a pasta do *Workspace* onde você clonou o repositório
3. No menu superior do STS, clique na opção: **File 🡲 Import...**
4. Na janela **Import**, selecione: **General 🡲 Existing Projects into Workspace** e clique em **Next**
5. No item **Select root directory**, clique em **Browse...** e selecione a pasta do Workspace onde você clonou o projeto
6. O STS reconhecerá o projeto automaticamente
7. Marque o projeto **api_loja_games** e clique em **Finish**
 
<br />
 
### 7.2. Executando o projeto
 
1. Na Guia **Boot Dashboard**, localize o  **Projeto Loja de Games**
2. Selecione o projeto e clique no botão **Start or Restart** <img src="https://i.imgur.com/wdoZqWP.png" width="4%"/>
3. Acompanhe a inicialização no console do STS
4. Verifique se o banco de dados `db_lojagames` foi criado e as tabelas geradas
5. Utilize o **Insomnia** para testar os endpoints
 
<br />
 
> [!TIP]
> O script SQL completo está disponível em: **[/sql/loja_games_script.sql](./sql/loja_games_script.sql)**
 
<br />
 
## 8. Como Executar os Testes (Insomnia)
 
A coleção de requisições está disponível em **[/insomnia/LojaGames_Insomnia.yaml](./insomnia/LojaGames_Insomnia.yaml)**.  
A organização das requisições está assim:
 
### 📂 Categorias
- **POST** Criar categoria
- **GET** Listar todas
- **GET** Buscar por ID
- **GET** Buscar por tipo
- **DEL** Deletar categoria
- **PUT** Atualizar categoria
 
### 🕹️ Produtos
- **POST** Criar produto
- **GET** Listar todos
- **GET** Buscar por ID
- **GET** Buscar por nome
- **GET** Filtrar por categoria
- **GET** Filtrar por plataforma
- **GET** Buscar por preço >
- **GET** Buscar por preço <
- **PUT** Atualizar produto
- **DEL** Deletar produto
 
<br />
 
## 9. Contribuição
 
<br />
 
Este repositório é parte de um projeto educacional, mas contribuições são sempre bem-vindas! Caso tenha sugestões, correções ou melhorias, fique à vontade para:
 
- Criar uma **issue**
- Enviar um **pull request**
- Compartilhar com colegas que estejam aprendendo Java!
 
<br />
 
## 10. Contato
 
<br />
 
Desenvolvido por [**Jessica**](https://github.com/jessicatinguely)  
Para dúvidas, sugestões ou colaborações, entre em contato via GitHub ou abra uma issue!
