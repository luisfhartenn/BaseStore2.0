# BaseStore 2.0 - Harten Supplements

## Status do projeto
Concluído (Etapa 5) / Em aprimoramento contínuo ⚙️

## Tecnologias Aplicadas
* **Linguagem:** Java (Orientação a Objetos)
* **Interface Gráfica:** Java Swing (Aplicações Desktop)
* **Banco de Dados:** MySQL (Modelagem Relacional, Normalização 3FN)
* **Integração de Dados:** JDBC (Java Database Connectivity)
* **Cibersegurança e Validação:** Expressões Regulares (Regex) e Prevenção contra SQL Injection (Prepared Statements)
* **Gerenciamento de Configuração:** Git e GitHub

## Time de Desenvolvedores
* **Luís Filipe Harten:** Desenvolvedor de Sistemas com foco primário em Administração de Banco de Dados (DBA) e Cibersegurança. Trazendo uma forte base em gestão de projetos, visão sistêmica e inteligência emocional de experiências prévias com Arqueologia, aplicando essas competências transferíveis para a estruturação lógica, segura e resiliente de sistemas de TI.

## Objetivo do software
O BaseStore 2.0 é um sistema *desktop* desenvolvido para automatizar e assegurar o gerenciamento comercial de uma loja de suplementos. O objetivo principal é fornecer uma infraestrutura robusta de frente de caixa e retaguarda, integrando operações de vendas com o controle de estoque e clientes. O sistema foi arquitetado com foco extremo em **Integridade de Dados e Segurança**, utilizando controle transacional (Commit/Rollback) e normalização relacional para garantir a precisão e a blindagem das operações diárias.

## Funcionalidades do sistema (Requisitos)
* **Dashboard Central:** Interface principal para navegação rápida e visualização das matrizes de dados.
* **Módulo de Clientes:** Cadastro e listagem de clientes com validação estrita de formatos (CPF, E-mail) e normalização de dados de contato (endereços e telefones).
* **Módulo de Fornecedores:** Controle de parceiros comerciais e registros empresariais integrados, com validação de unicidade de CNPJ.
* **Módulo de Produtos:** Controle de itens de estoque vinculados aos seus respectivos fornecedores através de chaves estrangeiras (Foreign Keys), com formatação de precisão monetária.
* **Módulo de Vendas (Frente de Caixa):** Registro de transações comerciais normalizado (separação entre Capa da Venda e Itens da Venda). Inclui sistema de carrinho para múltiplos produtos, com cálculo automático de subtotais e totais, garantindo a atomicidade da transação no banco de dados.
