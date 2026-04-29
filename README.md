# Camada de Persistência

Esta etapa implementa a camada de persistência da aplicação utilizando JPA e Spring Data.

## Entidades

A entidade principal do sistema é `Produto`, responsável por representar os dados de produtos cadastrados na aplicação.

Também foi criada a entidade `ProdutoHistorico`, responsável por registrar alterações realizadas nos produtos, permitindo rastreabilidade e auditoria.

## Repositórios

Foram criados repositórios utilizando Spring Data JPA:

- `ProdutoRepository`: responsável pelas operações de CRUD da entidade Produto.
- `ProdutoHistoricoRepository`: responsável por consultar os registros históricos de alterações.

## Histórico de Dados

Sempre que um produto é criado, atualizado ou excluído, um registro é salvo na tabela de histórico. Esse histórico armazena os dados anteriores do produto, a ação realizada e a data da alteração.

## Testes

Foram implementados testes automatizados com `@DataJpaTest` para validar a persistência dos dados e as consultas customizadas do repositório.

## Endpoints principais

- `POST /produtos`: cria um produto.
- `GET /produtos`: lista todos os produtos.
- `GET /produtos/{id}`: busca um produto por ID.
- `PUT /produtos/{id}`: atualiza um produto.
- `DELETE /produtos/{id}`: remove um produto.
- `GET /produtos/{id}/historico`: consulta o histórico de alterações do produto.