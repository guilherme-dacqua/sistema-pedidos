# Sistema de Pedidos

Sistema desktop para controle de estoque e vendas.

## Funcionalidades
- Login de usuários, com senha armazenada em hash
- Cadastro de clientes, classes de produtos e produtos
- Pedidos com itens, edição e finalização com baixa no estoque
- Consulta de pedidos por situação, cliente e período

## Tecnologias
Java, Swing, PostgreSQL, Maven, padrões DAO e Factory, arquitetura em camadas

## Estrutura
- `SistemaPedidos`: aplicação principal
- `Framework`: login
- `Barsa`: biblioteca base da disciplina (Prof. Mouriac Diemer)

## Como executar
1. Crie o banco no PostgreSQL e execute o `schema.sql`
2. Ajuste a senha da conexão no código
3. No NetBeans, faça o build de Barsa, Framework e SistemaPedidos, nessa ordem
4. Execute o SistemaPedidos
