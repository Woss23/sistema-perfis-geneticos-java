#  Sistema de Cadastro e Análise de Perfis Genéticos

Projeto didático em **Java** para cadastro de pacientes e análise simplificada de DNA, desenvolvido para a disciplina de **Programação de Sistemas I**.

Cada paciente possui dados pessoais e uma sequência de DNA simplificada, formada apenas pelas bases **A** (Adenina), **C** (Citosina), **G** (Guanina) e **T** (Timina). O sistema permite gerenciar os pacientes (CRUD) e realizar análises genéticas, como contagem de bases, percentual de GC e comparação de similaridade entre sequências.

> O projeto roda no terminal (console), usa apenas a biblioteca padrão do Java e guarda tudo **em memória**: ao encerrar o programa, os dados são perdidos.

---

##  Funcionalidades

**Gerenciamento de pacientes (CRUD)**
- Cadastrar paciente (com código único e validação do DNA)
- Listar todos os pacientes
- Pesquisar paciente por código
- Pesquisar paciente por nome
- Alterar paciente
- Remover paciente

**Análise genética**
- Contar as bases A, C, G e T
- Mostrar o percentual de cada base
- Calcular o percentual de GC
- Comparar o DNA de dois pacientes (índice de similaridade)
- Classificar a similaridade
- Encontrar o paciente mais semelhante a um paciente de referência

---

##  Estrutura do projeto

```
.
├── Aplicacao.java            # Classe de aplicação (contém o main)
├── SistemaGenetico.java      # Menu, CRUD e vetor de pacientes
├── Pessoa.java               # Classe abstrata (código, nome, idade, sexo)
├── Paciente.java             # Herda de Pessoa e possui uma AmostraDNA
├── AmostraDNA.java           # Sequência de DNA, validação e contagem de bases
└── ComparadorGenetico.java   # Similaridade e classificação (métodos estáticos)
```

### Diagrama de classes

```mermaid
classDiagram
    class Pessoa {
        <<abstract>>
        #int codigo
        #String nome
        #int idade
        #String sexo
        +getTipoCadastro()* String
        +toString() String
    }
    class Paciente {
        -AmostraDNA amostraDNA
        +getTipoCadastro() String
        +toString() String
    }
    class AmostraDNA {
        -int identificador
        -String sequencia
        +validar() boolean
        +contarBase(char) int
        +percentualBase(char) double
        +percentualGC() double
    }
    class ComparadorGenetico {
        +calcularSimilaridade(AmostraDNA, AmostraDNA) double$
        +classificar(double) String$
        +encontrarMaisSemelhante(...) Paciente$
    }
    class SistemaGenetico {
        -Paciente[] pacientes
        -int quantidade
        +executar()$
    }
    class Aplicacao {
        +main(String[])$
    }

    Pessoa <|-- Paciente
    Paciente "1" *-- "1" AmostraDNA : composição
    SistemaGenetico "1" o-- "0..100" Paciente
    ComparadorGenetico ..> AmostraDNA : compara 2 ou mais
    Aplicacao ..> SistemaGenetico
```

---

##  Conceitos de Programação Orientada a Objetos aplicados

| Conceito | Onde aparece |
|---|---|
| Classe abstrata e método abstrato | `Pessoa` e `getTipoCadastro()` |
| Herança e `super` | `Paciente extends Pessoa` |
| Sobrescrita de métodos | `getTipoCadastro()` e `toString()` em `Paciente` |
| Polimorfismo | Listagem de pacientes usando referências do tipo `Pessoa` |
| Composição | `Paciente` possui exatamente uma `AmostraDNA` |
| Sobrecarga de métodos | `buscar(int codigo)` e `buscar(String nome)` |
| Métodos estáticos | `ComparadorGenetico` e métodos de `SistemaGenetico` |
| Vetor de objetos | `Paciente[] pacientes = new Paciente[100]` |
| Encapsulamento | Atributos privados/protegidos com getters e setters |

### Restrições do projeto
- Proibido usar banco de dados ou arquivos: tudo é guardado em memória.
- Proibido usar coleções (`ArrayList`, `LinkedList`, `HashMap`, `HashSet`): os pacientes ficam em um **vetor** de tamanho fixo (100).
- Ao remover um paciente, os objetos seguintes são deslocados uma posição para a esquerda no vetor.

---

##  Como executar

### Pré-requisito
- **JDK 8 ou superior** instalado (`javac -version` para conferir).

### Pelo terminal
Dentro da pasta do projeto:

```bash
javac *.java
java Aplicacao
```

### Por uma IDE
Abra a pasta do projeto no IntelliJ IDEA, Eclipse ou VS Code e execute a classe `Aplicacao`.

---

##  Menu

```
================================================
 SISTEMA DE PERFIS GENÉTICOS
 VERSÃO 2
================================================
1 - Cadastrar paciente
2 - Listar pacientes
3 - Pesquisar paciente por código
4 - Pesquisar paciente por nome
5 - Alterar paciente
6 - Remover paciente
--------- ANÁLISE GENÉTICA ----------------
7 - Contar bases A, C, G e T
8 - Mostrar percentuais das bases
9 - Calcular percentual GC
10 - Comparar DNA de dois pacientes
11 - Classificar similaridade
12 - Encontrar paciente mais semelhante
0 - Encerrar
```

---

##  Exemplos de análise

### Contagem de bases
```
DNA: AACGCGTTAA
A = 4 | C = 2 | G = 2 | T = 2
```

### Similaridade entre dois pacientes
```
Paciente A: ACGTTACGGA
Paciente B: ACGCTACGTA
```
Há 8 posições iguais em 10 comparadas:

```
Similaridade = (posições iguais / posições comparadas) × 100 = 80%
```

> As sequências comparadas precisam ter o **mesmo comprimento**.

### Classificação da similaridade

| Faixa | Classificação |
|---|---|
| 0% a 39,99% | Baixa similaridade |
| 40% a 69,99% | Similaridade moderada |
| 70% a 84,99% | Alta similaridade |
| 85% a 100% | Similaridade muito alta |

---

##  Validações

- **Número inteiro:** o programa repete o pedido enquanto o usuário digitar algo que não seja um número.
- **DNA:** só são aceitos os caracteres A, C, G e T (letras minúsculas são convertidas para maiúsculas) e a sequência não pode ser vazia.
- **Código único:** não é permitido cadastrar dois pacientes com o mesmo código.
- **Limite:** no máximo 100 pacientes cadastrados.

---

##  Autor

- Rafael Henrique Woss

**Disciplina:** Programação de Sistemas I
**Instituição:** Universidade Presbiteriana Mackenzie

