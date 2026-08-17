# Caixa Eletrônico

Aplicação desenvolvida em Java para simular o funcionamento de um Caixa Eletrônico (ATM), permitindo autenticação de usuários, consulta de saldo, depósitos, saques, troca de senha e gerenciamento de cédulas disponíveis.

## Status

✅ Projeto concluído

## Objetivo

Simular uma sessão de caixa eletrônico utilizando conceitos avançados de Programação Orientada a Objetos, autenticação, segurança e regras de negócio bancárias.

## Tecnologias Utilizadas

- Java
- Orientação a Objetos
- Collections Framework
- Enums
- Exceptions
- SHA-256
- Console Application

## Funcionalidades

### Autenticação

- Login por número da conta
- Login por PIN (senha)
- Controle de tentativas inválidas
- Bloqueio automático de conta
- Validação de credenciais

### Operações Bancárias

- Consulta de saldo
- Depósito
- Saque
- Troca de senha
- Encerramento de sessão

### Controle de Cédulas

- Estoque de notas configurável
- Cédulas de:
  - R$ 100
  - R$ 50
  - R$ 20
  - R$ 10
  - R$ 5
- Distribuição automática de notas
- Controle de disponibilidade
- Recusa de saques sem combinação válida

### Segurança

- Senhas armazenadas utilizando hash SHA-256
- Proteção contra múltiplas tentativas inválidas
- Conta bloqueada após limite de erros

## Estrutura do Projeto

```text
src/
├── model/
│   ├── Nota.java
│   ├── ContaBancaria.java
│   └── StatusAutenticacao.java
│
├── exception/
│   ├── ContaInexistenteException.java
│   ├── SenhaIncorretaException.java
│   ├── ContaBloqueadaException.java
│   ├── ValorInvalidoException.java
│   ├── SaldoInsuficienteException.java
│   └── CedulasIndisponiveisException.java
│
├── repository/
│   └── ContaRepository.java
│
├── service/
│   ├── AutenticacaoService.java
│   ├── DispensadorCedulas.java
│   └── CaixaEletronicoService.java
│
├── util/
│   ├── SenhaUtil.java
│   └── InputReader.java
│
└── Main.java
```

## Conceitos Aplicados

- Programação Orientada a Objetos
- Encapsulamento
- Repository Pattern
- Service Layer
- Tratamento de Exceções
- Hashing de Senhas
- Algoritmos Gulosos
- SOLID
- Separação de Responsabilidades
- Modelagem de Domínio

## Como Executar

1. Compile os arquivos Java:

```bash
javac src/**/*.java
```

2. Execute a aplicação:

```bash
java Main
```

## Fluxo da Aplicação

1. O usuário informa o número da conta.
2. O sistema solicita a senha.
3. A autenticação é validada.
4. Em caso de sucesso, o menu principal é apresentado.
5. O usuário pode:
   - Consultar saldo
   - Realizar depósitos
   - Realizar saques
   - Alterar senha
6. O sistema valida todas as regras de negócio.
7. Ao finalizar, a sessão é encerrada.

## Regras de Negócio

- Limite de 3 tentativas de senha.
- Contas podem ser bloqueadas.
- O saque exige saldo disponível.
- O saque depende da disponibilidade de cédulas.
- O valor deve ser compatível com as notas disponíveis.
- Existe limite operacional de saque por transação.
- Senhas nunca são armazenadas em texto puro.

## Aprendizados

Este projeto permitiu praticar:

- Desenvolvimento orientado a objetos
- Arquitetura em camadas
- Implementação de autenticação
- Utilização de hashing para senhas
- Manipulação de Collections
- Criação de exceções customizadas
- Implementação de algoritmos gulosos
- Aplicação de boas práticas de segurança
- Modelagem de regras de negócio complexas

## Melhorias Futuras

- Persistência em banco de dados
- Registro de transações
- Histórico de movimentações
- Interface gráfica
- API REST
- Uso de salt para fortalecimento do hash
- Múltiplos usuários simultâneos

## Autor

Danilo Barbosa