# Projeto Loja de Games - Backend com Spring Boot
 
<br />
 
<div align="center">
<img src="https://i.imgur.com/w8tTOuT.png" title="banner" /> 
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
 
A **API Loja de Games** é uma aplicação backend que permite gerenciar **produtos** classificados por **categorias**, típica de um e-commerce de games. Este projeto foi desenvolvido com fins educacionais para praticar conceitos de **API RESTful** com **Java** e **Spring Boot**, aplicando as camadas **Model, Repository e Controller**.
 
Entre os principais recursos da aplicação, destacam-se:
 
1. CRUD completo de **Categorias** e **Produtos**
2. Associação de **Produtos** a **Categorias** (Relacionamento *One-to-Many*)
3. Consultas filtradas por **nome**, **plataforma**, **categoria** e **preço**
4. Validação de dados com **Jakarta Validation**
5. Integração com **MySQL** via **Spring Data JPA**
 
<br />
 
## 2. Sobre esta API
 
<br />
 
A API foi desenvolvida em **Java 17** com **Spring Boot 3**, seguindo os princípios da Arquitetura **MVC** e **REST**. Ela disponibiliza endpoints para gerenciamento de **Categoria** e **Produto**, garantindo boas práticas de mapeamento de entidades e consistência nas respostas HTTP.
 
<br />
 
### 2.1. Principais funcionalidades da API:
 
<br />
 
1. Cadastro, listagem, atualização e remoção de **Categorias**
2. Cadastro, listagem, atualização e remoção de **Produtos**
3. Busca de produtos por **nome** (*contém*), **plataforma**, **categoria** e por **faixa de preço** (maior/menor que)
4. Retorno padronizado com `ResponseEntity` e validações com `@Valid`
 
<br />
 
## 3. Diagrama de Classes
 
<br />
 
O **Diagrama de Classes** abaixo representa as entidades e seus relacionamentos no domínio da aplicação.
 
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
 
O **DER (Diagrama Entidade-Relacionamento)** representa de forma visual a estrutura do banco relacional e os relacionamentos.
 
<br />
 
```mermaid
erDiagram
    tb_categorias ||--o{ tb_produtos : classifica
 
    tb_categorias {
        bigint id PK
        varchar(100) tipo
        varchar(1000) descricao
    }
 
    tb_produtos {
        bigint id PK
        varchar(100) nome
        varchar(1000) descricao
        decimal(10,2) preco
        int estoque
        varchar(20) condicao
        varchar(20) plataforma
        int garantia_meses
        varchar(500) imagem_url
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
| **Documentação/Testes**       | Insomnia |
 
<br />
 
## 6. Requisitos
 
<br />
 
Para executar o projeto localmente, você precisará:
 
- [Java JDK 17+](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- Banco de dados [MySQL](https://dev.mysql.com/downloads/)
- [STS](https://spring.io/tools) ou qualquer IDE compatível
- [Insomnia](https://insomnia.rest/download) (ou Postman)
 
<br />
 
## 7. Como Executar o projeto no STS
 
<br />
 
### 7.1. Importando o Projeto
 
1. Clone o repositório do Projeto **api_loja_games** para a pasta do *Workspace* do STS
 
```bash
git clone https://github.com/jessicatinguely/api_loja_games.git
```
 
2. **Abra o STS** e selecione a pasta do *Workspace* onde você clonou o repositório
3. No menu superior do STS, clique em **File 🡲 Import...**
4. Em **General**, selecione **Existing Projects into Workspace** e clique **Next**
5. Em **Select root directory**, clique **Browse...** e selecione a pasta do projeto
6. O STS reconhecerá o projeto automaticamente
7. Marque o projeto **api_loja_games** em **Projects** e clique **Finish**
 
<br />
 
### 7.2. Executando o projeto
 
1. Na guia **Boot Dashboard**, localize o **Projeto api_loja_games**
2. Selecione o projeto e clique em **Start or Restart** <img src="https://i.imgur.com/wdoZqWP.png" width="4%"/>
3. Acompanhe a inicialização no console do STS
4. Verifique se o banco `db_lojagames` foi criado e se as tabelas foram geradas
5. Utilize o **Insomnia** para testar os endpoints
 
<br />
 
> [!TIP]
> Caso utilize **SpringDoc OpenAPI/Swagger** no futuro, a interface poderá ser acessada em:
> `http://localhost:8080/swagger-ui/index.html`
 
<br />
 
## 8. Como Testar a API no Insomnia
 
- A coleção com todos os endpoints está na pasta: **[/insomnia/LojaGames_Insomnia.yaml](./insomnia/LojaGames_Insomnia.yaml)**
- Recomenda-se a seguinte ordem de testes:
  1. Criar categorias (`POST /categorias`)
  2. Listar categorias (`GET /categorias`)
  3. Criar produtos (`POST /produtos`) – referenciando o `id` da categoria
  4. Consultas por nome, preço, categoria e plataforma
  5. Atualização e exclusão de registros
 
<br />
 
## 9. Scripts SQL
 
- O script SQL completo (criação e carga inicial) está disponível em: **[/sql/loja_games_script.sql](./sql/loja_games_script.sql)**
- Banco de dados configurado no `application.properties` para `db_lojagames`
 
<br />
 
## 10. Endpoints Principais
 
**Categorias**
- `POST /categorias` – criar
- `GET /categorias` – listar
- `GET /categorias/{id}` – buscar por id
- `GET /categorias/tipo/{tipo}` – buscar por tipo (**contém**)
- `PUT /categorias` – atualizar
- `DELETE /categorias/{id}` – excluir
 
**Produtos**
- `POST /produtos` – criar
- `GET /produtos` – listar
- `GET /produtos/{id}` – buscar por id
- `GET /produtos/nome/{nome}` – buscar por nome (**contém**)
- `PUT /produtos` – atualizar
- `DELETE /produtos/{id}` – excluir
- `GET /produtos/categoria/{categoriaId}` – filtrar por categoria
- `GET /produtos/plataforma/{plataforma}` – filtrar por plataforma
- `GET /produtos/preco_maior/{preco}` – preço acima de
- `GET /produtos/preco_menor/{preco}` – preço abaixo de
 
<br />
 
## 11. Contribuição
 
<br />
 
Este repositório é parte de um projeto educacional, mas contribuições são bem-vindas! Caso tenha sugestões, correções ou melhorias, fique à vontade para:
 
- Criar uma **issue**
- Enviar um **pull request**
- Compartilhar com colegas que estejam aprendendo Java!
 
<br />
 
## 12. Contato
 
<br />
 
Desenvolvido por [**Jessica**](https://github.com/jessicatinguely).  
Dúvidas, sugestões ou colaborações? Abra uma **issue** neste repositório ou entre em contato pelo GitHub.
