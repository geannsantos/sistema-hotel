# Sistema de Hotel

Sistema simples de gerenciamento de quartos de hotel, feito em Java e executado pelo terminal. Permite cadastrar quartos, listar, reservar e cancelar reservas.

## Funcionalidades

- Cadastrar quarto (número e tipo: Simples, Duplo ou Luxo)
- Listar todos os quartos com a disponibilidade
- Reservar um quarto pelo número
- Cancelar a reserva de um quarto pelo número

## Estrutura do projeto

```
src/
├── Main.java    # Menu principal e interação com o usuário
├── Hotel.java   # Regras de negócio (adicionar, listar, reservar, cancelar)
└── Quarto.java  # Modelo do quarto (número, tipo, disponibilidade)
```

### Classes

| Classe | Responsabilidade |
|--------|------------------|
| `Quarto` | Guarda `numero`, `tipo` e `disponibilidade`. Todo quarto novo começa disponível. |
| `Hotel` | Mantém uma lista (`ArrayList`) de quartos e contém os métodos `adicionarQuarto`, `listarQuarto`, `reservarQuarto` e `cancelarReserva`. |
| `Main` | Exibe o menu em loop e chama os métodos do `Hotel` conforme a opção escolhida. |

## Como executar

Pré-requisito: JDK 8 ou superior instalado.

```bash
# Compilar
javac *.java

# Executar
java Main
```

Se os arquivos estiverem dentro de uma pasta `src`, rode os comandos dentro dela.

## Como usar

Ao iniciar, o menu é exibido:

```
==========================
     SISTEMA DE HOTEL
==========================
[1] - Cadastrar Quarto
[2] - Listar Quarto
[3] - Reservar Quarto
[4] - Cancelar Quarto
[0] - Sair
```

1. **Cadastrar Quarto**: informe o número e escolha o tipo (1 = Simples, 2 = Duplo, 3 = Luxo).
2. **Listar Quarto**: mostra número, tipo e se está disponível ou indisponível.
3. **Reservar Quarto**: informe o número do quarto. Se já estiver reservado, o sistema avisa.
4. **Cancelar Quarto**: informe o número do quarto reservado para liberá-lo novamente.
0. **Sair**: encerra o programa.

## Mensagens do sistema

| Mensagem | Significado |
|----------|-------------|
| `Quarto reservado` | Reserva feita com sucesso |
| `Quarto indisponivel` | O quarto já estava reservado |
| `Reserva cancelada` | Reserva removida com sucesso |
| `Quarto nao estava reservado` | Tentativa de cancelar um quarto livre |
| `Quarto nao encontrado` | Não existe quarto com esse número |
