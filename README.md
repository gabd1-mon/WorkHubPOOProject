# WorkHub

Sistema de console em Java para gerenciar um coworking: clientes, espaços e reservas. Projeto final da disciplina de Programação Orientada a Objetos (IFMA, Sistemas de Informação).

## Funcionalidades

- **Clientes:** cadastro e listagem. O CPF é único.
- **Espaços:** cadastro de estações de trabalho, salas de reunião, salas privadas e auditórios, cada um com valor por hora.
- **Reservas:** criação com verificação de conflito de horário no mesmo espaço, e cancelamento.
- **Serviços adicionais:** café premium (cobrado por pessoa) e armário (cobrado por dia), somados à reserva.
- **Cálculo do valor:** horas × valor por hora + serviços. Reservas de menos de 1 hora são cobradas como 1 hora.
- **Relatórios:** faturamento total, histórico de reservas por cliente (por CPF) e ocupação de cada espaço.
- **Persistência:** os dados são salvos em `clientes.dat`, `espacos.dat` e `reservas.dat` por serialização Java, e carregados ao iniciar o sistema.

## Conceitos de POO aplicados

- **Herança e classe abstrata:** `Espaco` é abstrata. `EstacaoTrabalho`, `SalaReuniao`, `SalaPrivada` e `Auditorio` estendem ela e implementam `getTipo()` e `getDescricaoCompleta()`.
- **Interface e polimorfismo:** `ServicoAdicional` é implementada por `CafePremium` e `Armario`. A reserva soma os valores dos serviços sem precisar saber qual é cada um.
- **Camadas separadas:** `entidades` (modelo), `controle` (regras de negócio e repositórios) e `fronteira` (menus de console).
- **Exceções próprias:** `EspacoIndisponivelException`, `ClienteJaCadastradoException`, `ClienteNaoEncontradoException`, entre outras.

## Estrutura

```
Workhub/src/
├── entidades/   Espaco e subclasses, Cliente, Reserva, ServicoAdicional
├── controle/    AdministradorSistema e repositórios (persistência)
├── fronteira/   Main e menus de console
└── excecoes/    Exceções do domínio
POO-ProjetoFinal.pdf   Enunciado do trabalho
```

## Como executar

1. Tenha um JDK instalado.
2. Abra a pasta `Workhub` em uma IDE Java (o projeto tem arquivos do IntelliJ).
3. Execute a classe `fronteira.Main`.

No menu principal: `1` Clientes, `2` Espaços, `3` Nova reserva, `4` Relatórios, `0` Sair. Os arquivos `.dat` são criados na pasta de execução.

## Autor

Gabriel Davi Monteiro Pinheiro
