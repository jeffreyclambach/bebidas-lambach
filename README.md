# Bebidas Lambach

## Tecnologias Utilizadas
- Java (aplicação desktop)
- Apache NetBeans IDE 25
- MySQL (banco de dados `bebidas`)
- JDBC (conexão Java ↔ MySQL)
- Swing (interfaces gráficas)
- Git e GitHub (versionamento)

## Desenvolvedor
- Jeffrey Lambach

## Objetivo do Software
O **Bebidas Lambach** é um sistema desktop para auxiliar no controle de:
- cadastro de clientes,
- catálogo de bebidas,
- registro de pedidos,
- acompanhamento de estoque,
voltado para distribuidores de bebidas e uso em eventos, festas e entregas em geral.

O sistema foi desenvolvido como parte de um Projeto Integrador (PI), com foco em orientação a objetos, persistência em banco de dados MySQL e boas práticas de usabilidade.

## Funcionalidades do Sistema (Requisitos)

### Funcionalidades Atuais

- **Cadastro de Clientes**
  - Registro de clientes com nome, e-mail e telefone.
  - Armazenamento em banco de dados (`clients`).

- **Catálogo de Bebidas**
  - Listagem das bebidas cadastradas no banco (`drinks`).
  - Exibição de nome, marca, tipo, preço e estoque.

- **Cadastro de Pedidos**
  - Seleção de cliente e bebida.
  - Definição de quantidade e forma de pagamento.
  - Cálculo automático do valor total do pedido.
  - Gravação do pedido na tabela `orders` e dos itens na tabela `order_items`.
  - Atualização automática do estoque de bebidas.

- **Tela de Agradecimento**
  - Exibe mensagem de confirmação e agradecimento após o registro do pedido.

### Requisitos Funcionais previstos (documentados)

- **RF001 – Cadastro de Pedido**  
  Permitir ao cliente realizar o cadastro de um novo pedido, informando:
  - itens desejados,
  - quantidades,
  - forma de pagamento.

- **RF002 – Gerenciamento de Entregas**  
  Permitir ao entregador visualizar pedidos atribuídos, registrar status:
  - em entrega,
  - entregue,
  com data e hora.

- **RF003 – Catálogo de Bebidas com Promoções**  
  Exibir catálogo de bebidas disponíveis, com destaque para promoções ativas e filtros por:
  - tipo,
  - marca,
  - preço.

- **RF004 – Catálogo de Combos**  
  Exibir catálogo de combos de bebidas, com base em:
  - preço,
  - estoque.

### Requisitos Não Funcionais (previstos)

- **RNF001 – Compatibilidade**  
  Sistema desktop em Java, com uso de MySQL como SGBD.

- **RNF002 – Backup**  
  Possibilidade de backup periódico do banco de dados.

- **RNF003 – Usabilidade**  
  Interface simples, com telas claras, botões bem espaçados e mensagens de feedback ao usuário.
