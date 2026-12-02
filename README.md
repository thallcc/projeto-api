# Projeto API - Controle de Encomendas e Pagamentos

API desenvolvida em Java com Spring Boot para a matéria de Back-End(UNIESP).

O objetivo do sistema é organizar o dia a dia de uma pequena empresa de produtos personalizados, evitando perda de pedidos, falta de controle na produção e entregas feitas antes do pagamento total.

## O que o sistema faz (MVP)
Foquei primeiro no fluxo do que o cliente precisava resolver:
Cadastro de clientes e registro de encomendas com descrição, quantidade, valor total, prazo de entrega e status ("AGUARDANDO_ARTE", "EM_PRODUCAO", "PRONTA", "ENTREGUE", "CANCELADA").
Registro de pagamentos parciais(parcelamentos) e consulta do saldo que falta pagar.
Validação na entrega: o sistema não deixa mudar o status da encomenda para "ENTREGUE" se o valor pago ainda for menor que o valor total. Também bloqueia pagamentos maiores que o que falta para quitar a dívida.

## Estrutura do Projeto
O código foi dividido em camadas:
* "model": Entidades JPA ("Cliente", "Encomenda", "Pagamento") e o enum "StatusEncomenda".
* "repository": Interfaces usando Spring Data JPA para salvar e buscar no MySQL.
* "service": Onde ficam as regras de negócio (cálculo de saldo e trava na entrega).
* "controller": Endpoints REST para receber e responder em JSON.

## Diagrama de Classes
![Diagrama de Classes](docs/diagrama-Projeto.png)


## Tecnologias
* Java 21
* Spring Boot 3 (Web, Data JPA, Validation)
* MySQL
* Maven

## Como rodar
1. Ter o MySQL rodando na porta "3306".
2. Colocar seu usuário e senha do banco no arquivo "src/main/resources/application.properties".
3. Rodar a classe "ProjetoApiApplication.java". O banco "personalizados_db" e as tabelas são criados automaticamente pelo Hibernate.

## Rotas da API
* "POST /api/clientes" - Cadastra cliente
* "GET /api/clientes" - Lista clientes
* "POST /api/encomendas/cliente/{clienteId}" - Cria encomenda para um cliente
* "GET /api/encomendas" - Lista encomendas (pode filtrar com "?status=EM_PRODUCAO")
* "PATCH /api/encomendas/{id}/status?status=ENTREGUE" - Atualiza status da encomenda
* "POST /api/pagamentos/encomenda/{encomendaId}" - Registra um pagamento
* "GET /api/pagamentos/encomenda/{encomendaId}/saldo" - Mostra quanto falta pagar
