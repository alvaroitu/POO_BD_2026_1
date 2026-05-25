# Sistema CRUD Students

Projeto didático CEUNSP — 1º semestre 2026.
Integra as disciplinas **Programação Orientada a Objetos (Itu)** e **Banco de Dados (Salto)**.

---

## O que esse projeto demonstra

### POO
- Classe abstrata `EntidadeBase` (herança)
- Interface `IRepositorio<T>` (polimorfismo)
- `AbstractDAO<T>` com código comum
- `BaseServlet` herdada por todos os Servlets

### Banco de Dados
| Relatório | Cláusula SQL exercitada |
|---|---|
| R1 | INNER JOIN (3 tabelas) |
| R2 | LIKE + WHERE |
| R3 | WHERE + BETWEEN (decimal) |
| R4 | BETWEEN (datas) + JOIN |
| R5 | LEFT JOIN + GROUP BY + SUM |
| R6 | GROUP BY + HAVING (COUNT) |
| R7 | JOIN + GROUP BY + HAVING (SUM) |

---

## Pré-requisitos

- **JDK 17+**
- **MySQL 8** rodando em `127.0.0.1:3306`, usuário `root`, senha `root`
- IntelliJ IDEA (Community basta — Tomcat está **embutido** no projeto)
- Maven (já vem com o IntelliJ)

---

## Como executar (modo recomendado — IntelliJ)

### 1. Criar o database no MySQL (uma vez só)

No MySQL Workbench, conecte com `root`/`root` e execute:

```sql
CREATE DATABASE crudforstudents CHARACTER SET utf8mb4;
```

> Apenas o database. As tabelas e os 80 registros são criados automaticamente pelo Flyway no primeiro boot.

### 2. Abrir o projeto no IntelliJ

- **File → Open** → selecionar a pasta `sistema-crud-students` (a que tem o `pom.xml`)
- Aguardar o IntelliJ baixar as dependências Maven (canto inferior direito mostra o progresso)

### 3. Rodar

- Abrir o arquivo `src/main/java/Main.java`
- Clicar no **triângulo verde ▶** ao lado do `public static void main(...)`
- Pronto. O Tomcat embutido sobe, o Flyway popula o banco e o navegador abre em `http://localhost:8080/sistema-crud-students/`

### Para parar

- Clicar no botão **quadrado vermelho** no painel inferior do IntelliJ (ícone "Stop").

---

## Como executar (alternativa — linha de comando)

Se preferir não usar a IDE, na pasta do projeto:

```
mvn compile exec:java
```

---

## Como gerar o `.war` para produção (opcional)

```
mvn clean package
```

Gera `target/sistema-crud-students.war` para deploy em um Tomcat externo.

---

## Estrutura do projeto

```
sistema-crud-students/
├── pom.xml
├── README.md
└── src/main/
    ├── java/
    │   ├── Main.java                sobe Tomcat embutido
    │   ├── model/                   EntidadeBase, Cliente, Produto, Pedido
    │   ├── dao/                     IRepositorio, AbstractDAO, *DAO, RelatorioDAO
    │   ├── controller/              BaseServlet, *Servlet (forward para JSP)
    │   ├── util/                    ConexaoDB, MigrationRunner
    │   └── listener/                AppStartupListener
    ├── resources/db/migration/
    │   ├── V1__create_tables.sql
    │   └── V2__seed_data.sql
    └── webapp/
        ├── index.jsp                tela inicial (apresentação)
        ├── css/style.css            estilo global
        └── WEB-INF/
            ├── web.xml
            └── views/
                ├── _layout/         header.jsp + footer.jsp (compartilhados)
                ├── clientes/        lista.jsp + form.jsp
                ├── produtos/        lista.jsp + form.jsp
                ├── pedidos/         lista.jsp + form.jsp
                └── relatorios/      menu.jsp + r1.jsp ... r7.jsp + _tabela.jsp
```

---

## URLs do sistema (navegação)

### Páginas CRUD
| URL | O que faz |
|---|---|
| `/` | Tela inicial (apresentação) |
| `/clientes` | Lista de clientes (com botões Editar/Excluir) |
| `/clientes?acao=novo` | Formulário de novo cliente |
| `/clientes?acao=editar&id=5` | Formulário de edição |
| `/clientes` (POST) | Salva (criar ou atualizar) |
| `/clientes?acao=excluir&id=5` (POST) | Exclui |

Idem para `/produtos` e `/pedidos`.

### Relatórios
| URL | Relatório |
|---|---|
| `/relatorios` | Menu com os 7 relatórios |
| `/relatorios?r=1` | R1 - INNER JOIN |
| `/relatorios?r=2&nome=ana` | R2 - LIKE |
| `/relatorios?r=3&categoria=Informatica&precoMin=100&precoMax=1500` | R3 - BETWEEN (preço) |
| `/relatorios?r=4&inicio=2026-01-01&fim=2026-02-28` | R4 - BETWEEN (datas) |
| `/relatorios?r=5` | R5 - LEFT JOIN + GROUP BY |
| `/relatorios?r=6&minimo=8` | R6 - HAVING COUNT |
| `/relatorios?r=7&minimo=5000` | R7 - HAVING SUM |

---

## Roteiro de apresentação em aula

### Aula de POO (Itu)

1. Abrir `EntidadeBase.java` → mostrar `abstract` + método `validar()` abstrato
2. Abrir `Cliente.java`, `Produto.java`, `Pedido.java` → `extends EntidadeBase` (**herança**) e implementações distintas de `validar()` (**polimorfismo**)
3. Abrir `IRepositorio.java` → contrato comum
4. Abrir `AbstractDAO.java` → métodos genéricos herdados (`contar()`, `existePorId()`)
5. Abrir `ClienteDAO/ProdutoDAO/PedidoDAO` → mesma interface, comportamentos diferentes
6. Mostrar `BaseServlet` → `forward()` e tratamento comum reutilizados por 4 servlets
7. Mostrar um servlet (ex: `ClienteServlet`) → como `req.setAttribute(...)` + `forward()` faz o MVC fluir até o JSP

### Aula de BD (Salto)

1. Mostrar `V1__create_tables.sql` e `V2__seed_data.sql` — os mesmos dados da aula de 11/05/2026
2. Demonstrar o Flyway aplicando migrations no log do Tomcat embutido
3. Abrir o navegador no menu **Relatórios** e executar R1 → R7 em sequência
4. Em paralelo, abrir `RelatorioDAO.java` mostrando o SQL exato de cada relatório
5. Discutir o porquê de cada cláusula (ex: R5 usa `LEFT JOIN` para incluir Isabela e João, que não fizeram pedidos)

---

## Solução de problemas

**`Communications link failure` no boot**
→ Verifique se o MySQL está rodando em `127.0.0.1:3306` e se o database `crudforstudents` existe.

**`Pasta nao encontrada: target/classes`** ao rodar `Main`
→ Vá em **Build → Build Project** (Ctrl+F9) antes de clicar em Run pela primeira vez.

**`Address already in use: bind` na porta 8080**
→ Outra aplicação ocupa a 8080. Encerre-a ou troque a constante `PORTA` em `Main.java`.

**Flyway falha em "Schema is empty but baseline not set"**
→ Apague a tabela `flyway_schema_history` no banco e suba novamente.

**Excluir cliente/produto mostra mensagem em vermelho**
→ Comportamento esperado: existem pedidos vinculados. Exclua os pedidos antes (mensagem flash exibida no topo da listagem).
