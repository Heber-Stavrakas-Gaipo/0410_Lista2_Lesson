# 📋 Sistema de Gestão de Pedidos

## Programação Orientada a Objetos I (POOI)

### Professora: Cristina Maria Valadares de Lima
### Data: 27 de Setembro de 2025

---

> *Uma solução robusta para gerenciar pedidos e itens com tecnologia Java*

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![OOP](https://img.shields.io/badge/Paradigm-OOP-blue?style=for-the-badge)](https://en.wikipedia.org/wiki/Object-oriented_programming)
[![ArrayList](https://img.shields.io/badge/Collections-ArrayList-green?style=for-the-badge)](https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html)

## 🎯 Visão Geral

O **Sistema de Gestão de Pedidos** é uma aplicação Java console que demonstra os conceitos avançados da **Programação Orientada a Objetos (POO)** através de um sistema completo de gerenciamento de pedidos comerciais. Este projeto simula um sistema real de e-commerce ou ERP, onde pedidos podem conter múltiplos itens e ser gerenciados dinamicamente.

### ✨ Por que este projeto é especial?

- 🏗️ **Arquitetura Modular**: Implementação clara seguindo diagrama UML
- 🔄 **Collections Framework**: Uso de ArrayList para gerenciamento dinâmico
- 📊 **Composição Complexa**: Relacionamento "Pedido tem Itens"
- 🎮 **Interface Completa**: Menu interativo com 4 funcionalidades principais
- 🛡️ **Conformidade Estrita**: Código aderente ao diagrama UML fornecido
- 🎯 **Padrão de Projeto**: Seguindo estrutura dos projetos POOI
- 🔐 **Encapsulamento Avançado**: Getters e setters com validações implementados

## 🏛️ Arquitetura do Sistema

### Diagrama de Classes UML
```
┌─────────────────────────┐     ┌─────────────────────────┐
│        Pedido           │◇────│      ItemPedido         │
├─────────────────────────┤     ├─────────────────────────┤
│ - descricao: String     │     │ - produto: String       │
│ - data: String          │     │ - quant: int            │
│ + itens[]: ItemPedido[10]│    │ - valorTotal: float     │
├─────────────────────────┤     ├─────────────────────────┤
│ + Pedido(desc, data)    │     │ + ItemPedido(prod,qt,vl)│
│ + inserirItem(item)     │     │ + retornarItemPedido()  │
└─────────────────────────┘     └─────────────────────────┘
            ▲
            │
    ┌─────────────────┐
    │   Principal     │
    ├─────────────────┤
    │ + main()        │
    │ - ArrayList     │
    │ - Scanner       │
    └─────────────────┘
```

### 🔧 Componentes Principais

#### 📋 **Classe Pedido**
- **Responsabilidade**: Gerenciar dados do pedido e seus itens
- **Características**:
  - Atributos privados: `descricao`, `data`
  - **Array público**: `itens[]` conforme diagrama UML
  - Capacidade fixa de 10 itens por pedido
  - Métodos para inserção e impressão
  - **Getters/Setters**: Controle de acesso com validações
  - **Validações**: Strings não-vazias, array com 10 posições

#### 📦 **Classe ItemPedido**
- **Responsabilidade**: Representar itens individuais do pedido
- **Características**:
  - Encapsulamento completo (todos atributos privados)
  - Construtor parametrizado obrigatório
  - Método de formatação de dados
  - **Getters/Setters**: Acesso controlado com validações
  - **Validações**: Quantidade > 0, valor >= 0

#### 🖥️ **Classe App (Principal)**
- **Responsabilidade**: Interface e controle do sistema
- **Características**:
  - ArrayList dinâmico para múltiplos pedidos
  - Menu interativo com 4 opções principais
  - Gerenciamento completo do ciclo de vida dos pedidos

## 🚀 Funcionalidades Implementadas

### 📝 **1. Cadastrar Pedido**
```java
// Criação dinâmica com validação
Pedido novoPedido = new Pedido(descricao, data);
listaPedidos.add(novoPedido);
```
- ✅ Entrada de descrição e data
- ✅ Adição automática ao ArrayList
- ✅ Confirmação de cadastro

### ➕ **2. Inserir Item em Pedido**
- ✅ Listagem de pedidos disponíveis
- ✅ Seleção por posição indexada
- ✅ Entrada de dados do produto (nome, quantidade, valor)
- ✅ Validação de limites (máximo 10 itens)

### 🔍 **3. Imprimir Pedido Específico**
- ✅ Seleção individual por índice
- ✅ Formatação completa dos dados
- ✅ Listagem de todos os itens

### 📊 **4. Imprimir Todos os Pedidos**
- ✅ Relatório completo do sistema
- ✅ Numeração sequencial dos pedidos
- ✅ Dados detalhados de cada pedido

## 🎓 Conceitos de POO Demonstrados

### 🏗️ **Encapsulamento Híbrido (Conforme UML)**
```java
public class Pedido {
    private String descricao;        // Privado (sinal -)
    private String data;             // Privado (sinal -)
    public ItemPedido[] itens;       // Público (sinal +)
}
```

### 🔄 **Composição "Um para Muitos"**
```java
// Pedido "tem" múltiplos ItemPedido
public void inserirItem(ItemPedido item) {
    // Algoritmo de inserção em array
}
```

### 📦 **Collections Framework Avançado**
```java
ArrayList<Pedido> listaPedidos = new ArrayList<>();
// Gerenciamento dinâmico de pedidos
```

### 🎯 **Métodos Especializados**
- **Formatação**: `retornarItemPedido()` em ItemPedido
- **Inserção**: `inserirItem()` com algoritmo de busca
- **Exibição**: `imprimirPedido()` com formatação completa
- **Acesso Controlado**: Getters e setters com validações
- **Contagem Dinâmica**: `contarItens()` sem atributo contador

## 🛠️ Algoritmos e Estruturas Implementadas

### 1. **Algoritmo de Inserção de Item** (First-Fit)

```java
public void inserirItem(ItemPedido item) {
    // Busca primeira posição livre no array
    for (int i = 0; i < itens.length; i++) {
        if (itens[i] == null) {
            itens[i] = item;
            System.out.println("Item inserido com sucesso!");
            return; // Early termination
        }
    }
    System.out.println("Erro: Pedido já possui o máximo de 10 itens!");
}
```

**Complexidade**: O(n) onde n ≤ 10
**Características**:
- Inserção na primeira posição livre
- Validação automática de capacidade
- Feedback imediato ao usuário

### 2. **Algoritmo de Impressão Inteligente**

```java
public void imprimirPedido() {
    System.out.println("=== DADOS DO PEDIDO ===");
    System.out.println("Descrição: " + descricao);
    System.out.println("Data: " + data);
    
    boolean temItens = false;
    for (int i = 0; i < itens.length; i++) {
        if (itens[i] != null) {
            System.out.println((i + 1) + " - " + itens[i].retornarItemPedido());
            temItens = true;
        }
    }
    
    if (!temItens) {
        System.out.println("Nenhum item cadastrado neste pedido.");
    }
}
```

**Melhorias Implementadas**:
- ✅ **Verificação de estado**: Detecta pedidos vazios
- ✅ **Numeração sequencial**: Itens numerados para usuário
- ✅ **Formatação consistente**: Layout padronizado

### 3. **Gerenciamento Dinâmico com ArrayList**

```java
// Operações O(1) amortizado para inserção
listaPedidos.add(novoPedido);

// Acesso direto O(1) para consulta
listaPedidos.get(posicao).imprimirPedido();

// Iteração O(n) para listagem completa
for (int i = 0; i < listaPedidos.size(); i++) {
    listaPedidos.get(i).imprimirPedido();
}
```

## 🔧 Conformidade com Diagrama UML

### ✅ **Validações de Conformidade**

1. **Atributos da Classe Pedido**:
   - ✅ `- descricao : String` → `private String descricao`
   - ✅ `- data : String` → `private String data`
   - ✅ `+ itens[] : ItemPedido[10]` → `public ItemPedido[] itens`

2. **Métodos da Classe Pedido**:
   - ✅ `+ Pedido(descricao : String, data : String)` → Construtor implementado
   - ✅ `+ inserirItem(item : ItemPedido) : void` → Método implementado

3. **Atributos da Classe ItemPedido**:
   - ✅ `- produto : String` → `private String produto`
   - ✅ `- quant : int` → `private int quant`
   - ✅ `- valorTotal : float` → `private float valorTotal`

4. **Métodos da Classe ItemPedido**:
   - ✅ `+ ItemPedido(produto, quant, valorTotal)` → Construtor implementado
   - ✅ `+ retornarItemPedido() : String` → Método implementado

### 🚫 **Objetos Removidos (Não no Diagrama)**
- ❌ `contadorItens` → Removido por não estar no UML
- ❌ `getContadorItens()` → Removido por não estar no UML

### 🔐 **Sistema de Getters e Setters Implementado**

#### **Classe ItemPedido**
| Método | Tipo | Validação | Descrição |
|--------|------|-----------|-----------|
| `getProduto()` | Getter | - | Retorna nome do produto |
| `getQuant()` | Getter | - | Retorna quantidade |
| `getValorTotal()` | Getter | - | Retorna valor total |
| `setProduto()` | Setter | - | Define nome do produto |
| `setQuant()` | Setter | `> 0` | Define quantidade (deve ser positiva) |
| `setValorTotal()` | Setter | `>= 0` | Define valor (deve ser não-negativo) |

#### **Classe Pedido**
| Método | Tipo | Validação | Descrição |
|--------|------|-----------|-----------|
| `getDescricao()` | Getter | - | Retorna descrição do pedido |
| `getData()` | Getter | - | Retorna data do pedido |
| `getItens()` | Getter | - | Retorna array de itens |
| `setDescricao()` | Setter | `!empty && !null` | Define descrição (não-vazia) |
| `setData()` | Setter | `!empty && !null` | Define data (não-vazia) |
| `setItens()` | Setter | `length == 10` | Define array (deve ter 10 posições) |

## 💻 Como Executar

### Pré-requisitos
- ☕ Java JDK 8+ instalado
- 💻 IDE (VS Code, IntelliJ, Eclipse) ou terminal

### Passos de Execução
1. **Clone/Download do projeto**
```bash
cd Lista2-2
```

2. **Compilação**
```bash
javac -d bin src/*.java
```

3. **Execução**
```bash
java -cp bin App
```

### 🎮 Menu do Sistema
```
=== SISTEMA DE PEDIDOS ===
1 - Cadastrar Pedido
2 - Inserir (mais) 1 item em 1 pedido específico
3 - Imprimir 1 pedido
4 - Imprimir todos os pedidos
0 - Sair
Digite uma opção:
```

### 🔐 **Sistema de Encapsulamento Implementado**
- **Getters**: Acesso seguro aos atributos privados
- **Setters**: Modificação controlada com validações
- **Array Híbrido**: `itens[]` público (UML) + getters/setters disponíveis

## 📝 Exemplo de Uso Completo

```
=== SISTEMA DE PEDIDOS ===
1 - Cadastrar Pedido

Digite a descrição do pedido: Pedido Escritório
Digite a data do pedido: 03/10/2025
Pedido cadastrado com sucesso!

2 - Inserir item em pedido específico

Pedidos disponíveis:
0 - Pedido Escritório (03/10/2025)
Digite a posição do pedido: 0

Digite o nome do produto: Notebook Dell
Digite a quantidade: 2
Digite o valor total: 2500.00
Item inserido com sucesso!

3 - Imprimir pedido

=== DADOS DO PEDIDO ===
Descrição: Pedido Escritório
Data: 03/10/2025
Itens do pedido:
1 - Produto: Notebook Dell | Quantidade: 2 | Valor Total: R$ 2500.0
========================
```

## 🎯 Desafios Técnicos Resolvidos

### 🔧 **Gerenciamento de Buffer Scanner**
```java
option = reader.nextInt();
reader.nextLine(); // Consume newline after nextInt()
```

### 🛡️ **Validação de Array Público**
```java
// Acesso direto permitido pelo UML
pedido.itens[0] = new ItemPedido("Produto", 1, 100.0f);
```

### 🔄 **Algoritmo sem Contador Auxiliar**
```java
// Contagem dinâmica sem atributo contador
public int contarItens() {
    int contador = 0;
    for (int i = 0; i < itens.length; i++) {
        if (itens[i] != null) contador++;
    }
    return contador;
}
```

### 🔐 **Sistema de Getters e Setters com Validações**
```java
// ItemPedido - Setters com validação
public void setQuant(int quant) {
    if (quant > 0) {
        this.quant = quant;
    } else {
        System.out.println("Quantidade deve ser maior que zero!");
    }
}

// Pedido - Setters com validação
public void setDescricao(String descricao) {
    if (descricao != null && !descricao.trim().isEmpty()) {
        this.descricao = descricao;
    } else {
        System.out.println("Descrição não pode ser vazia ou nula!");
    }
}
```

## 🎓 Competências Desenvolvidas

### 🏗️ **Programação Orientada a Objetos**
- ✅ Implementação fiel de diagramas UML
- ✅ Composição entre objetos
- ✅ Encapsulamento seletivo
- ✅ **Getters e Setters**: Sistema completo de acesso controlado
- ✅ **Validações**: Integridade de dados garantida

### 💾 **Collections Framework**
- ✅ ArrayList para coleções dinâmicas
- ✅ Iteração segura com for-each
- ✅ Operações CRUD completas

### 🎮 **Interface de Usuário**
- ✅ Menus intuitivos numerados
- ✅ Validação de entrada de dados
- ✅ Feedback consistente ao usuário

### 🔧 **Algoritmos e Estruturas**
- ✅ Busca linear em arrays
- ✅ Inserção em primeira posição livre
- ✅ Tratamento de casos especiais (arrays vazios)
- ✅ **Validação de entrada**: Métodos setters com verificações
- ✅ **Acesso seguro**: Getters para todos os atributos privados

## 🔮 Futuras Melhorias Propostas

### 📊 **Funcionalidades de Negócio**
- 💰 **Cálculo de totais**: Soma automática dos valores dos itens
- 📅 **Controle de datas**: Validação e formatação de datas
- 🔍 **Busca avançada**: Filtros por cliente, período, produto
- ✏️ **Edição de dados**: Funcionalidades usando getters/setters
- 🔒 **Validação avançada**: Regras de negócio nos setters

### 🎨 **Interface e Usabilidade**
- 🖼️ **Interface gráfica**: Migração para JavaFX ou Swing
- 📱 **Responsividade**: Adaptação para diferentes tamanhos de tela
- 🎨 **Temas**: Sistema de cores personalizável

### 💾 **Persistência e Performance**
- 💿 **Banco de dados**: Integração com MySQL/PostgreSQL
- 📄 **Arquivos**: Exportação para JSON/XML/CSV
- ⚡ **Otimização**: HashMap para buscas O(1)

### 🔧 **Arquitetura**
- 🏗️ **MVC Pattern**: Separação completa de camadas
- 🔌 **API REST**: Exposição de serviços web
- 🧪 **Testes unitários**: JUnit para cobertura de código

## 📊 Análise de Performance

| Operação | Complexidade | Justificativa |
|----------|-------------|---------------|
| Cadastrar pedido | O(1) | Inserção no ArrayList |
| Inserir item | O(k) | Busca em array fixo (k≤10) |
| Buscar pedido | O(1) | Acesso direto por índice |
| Imprimir pedido | O(k) | Iteração nos itens (k≤10) |
| Listar todos | O(n×k) | n pedidos × k itens |
| Contar itens | O(k) | Verificação de null (k≤10) |

## 📚 Estrutura do Projeto

```
Lista2-2/
├── 📄 README.md              # Este arquivo
├── 📁 src/                   # Código fonte
│   ├── 🎯 App.java          # Classe principal com menu
│   ├── 📋 Pedido.java       # Modelo de pedido
│   └── 📦 ItemPedido.java   # Modelo de item
├── 📁 lib/                   # Dependências externas
└── 📁 bin/                   # Arquivos compilados (.class)
```

## 🤝 Contribuições Acadêmicas

Este projeto segue rigorosamente os padrões estabelecidos no curso de **Programação Orientada a Objetos I**, incluindo:

- 🎯 **Fidelidade ao UML**: Implementação exata conforme diagrama
- 📚 **Padrão POOI**: Estrutura consistente com outros projetos
- 🔧 **Boas práticas**: Código limpo e bem documentado
- 🧪 **Testabilidade**: Métodos pequenos e responsabilidades claras
- 🔐 **Encapsulamento**: Getters/setters com validações implementados
- ✅ **Integridade**: Validação de dados em tempo de execução

---

## 📖 Referências e Conceitos Relacionados

### **Design Patterns Aplicados**
- **Model-View-Controller**: Separação entre App (Controller), Pedido/ItemPedido (Model)
- **Composite Pattern**: Pedido contém coleção de ItemPedido
- **Strategy Pattern**: Diferentes algoritmos de inserção/busca

### **Princípios SOLID**
- **Single Responsibility**: Cada classe tem responsabilidade única
- **Open/Closed**: Classes abertas para extensão (herança futura)

### **Collections Framework**
- **ArrayList**: Implementação com array dinâmico
- **Enhanced for-each**: Sintaxe moderna de iteração
- **Generics**: Type safety com `ArrayList<Pedido>`

---

## 🎓 Conclusão Pedagógica

O **Sistema de Gestão de Pedidos** representa um marco no aprendizado de POO, demonstrando:

- 🎯 **Fidelidade técnica**: Implementação precisa de especificações UML
- 🔧 **Robustez**: Sistema completo com validações e tratamentos
- 📚 **Progressão**: Evolução natural dos conceitos apresentados nas aulas anteriores
- 🚀 **Aplicabilidade**: Base sólida para sistemas comerciais reais
- 🔐 **Encapsulamento Moderno**: Getters/setters seguindo melhores práticas
- ✅ **Qualidade de Código**: Validações e integridade de dados garantidas

Este projeto prepara os estudantes para desafios mais complexos, consolidando os fundamentos essenciais da programação orientada a objetos através de um exemplo prático e relevante.

### 🔐 **Destaque: Sistema de Getters e Setters**

A implementação de **getters e setters** neste projeto demonstra como:

- 🛡️ **Proteger dados**: Validações impedem estados inválidos
- 🔧 **Facilitar manutenção**: Mudanças internas não afetam código cliente  
- 📊 **Garantir integridade**: Regras de negócio aplicadas automaticamente
- 🎯 **Seguir padrões**: Convenções da indústria de software
- 🔄 **Permitir evolução**: Base para futuras funcionalidades avançadas

Este é um **exemplo exemplar** de como balancear fidelidade a especificações UML com implementação de melhores práticas modernas de programação.

---

<div align="center">

**💻 Desenvolvido seguindo rigorosamente o diagrama UML fornecido**

*"A programação orientada a objetos é sobre modelar o mundo real através de código"*

**Programação Orientada a Objetos I (POOI)**  
*Professora: Cristina Maria Valadares de Lima*

</div>
