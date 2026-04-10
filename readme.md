# Projeto de Análise de Estruturas de Dados (TADs)

Este projeto contém implementações, testes de desempenho e aplicações práticas de diversas Estruturas de Dados desenvolvidas em Java.

> **AVISO** > Para garantir que o projeto execute sem erros de compilação ou de pacotes, siga as instruções de configuração via IDE abaixo.

---

## Instruções de Configuração (Recomendado)

Para uma execução segura e correta, recomenda-se o uso do **IntelliJ IDEA** (ou Eclipse).
1. **Baixar JDK:** Certifique-se que você tem a JDK 21 instalada corretamente em sua máquina, pois essa foi utilizada no desenvolvimento do projeto.
2. **Criar Projeto:** Abra sua IDE e crie um novo "Java Project" vazio, certificando-se de que Build system (IntelliJ) esteja marcado como "IntelliJ" e JDK como "21".  
3. **Importar Fontes:** Substitue a pasta `src` deste projeto pela pasta `src` disponibilizada.

---

## Como Executar

O projeto não possui um `Main` único. A execução deve ser feita abrindo a classe desejada e executando, caso ela tenha, o seu método `main` (geralmente clicando no ícone de "Play" ao lado do nome da classe na IDE).

### 1. Comparações de Desempenho (TAD vs TAD)
Localizadas em: `src/analiseComparativa/comparacoes/`
* **Listas:** `EstaticaVsDuplaEncadeada.java` ou `EstaticaVsSimplesEncadeada.java`
* **Pilhas:** `EstaticaVsDinamica.java`

### 2. Testes Individuais (Geração de Dados)
Localizadas em: `src/analiseComparativa/individuais/`
* **Fila:** `FilaEstaticaDados.java` ou `FilaDinamicaDados.java`
* **Pilha:** `PilhaEstaticaDados.java` ou `PilhaDinamicaDados.java`
* **Listas:** Localizadas nas subpastas `encadeadas` ou `estaticas`.

### 3. Aplicações Práticas
Localizadas em: `src/aplicacoes/`
* **Escalonador de Processos:** `EscolonadorDeProcessos.java`
* **Simulação de Atendimento:** `SimulacaoAtendimento.java`
* **Gerenciador de Histórico:** `GerenciadorDeHistorico.java`
* **Manipulação Recursiva Listas:** `DuplamenteEncadeadaRecursiva.java` e `SimplesmenteEncadeadaRecursiva.java`. Não possui main e apenas modifica os métodos para que usem recursividade

---

## Aviso Importante

 Algumas classes dentro de `aplicacoes` foram projetadas para demonstrar comportamentos específicos (como recursividade em listas), conforme detalhado no relatório.

---