# 📒 Agenda de Contatos — Java e SQLite

Aplicação de terminal desenvolvida em Java para cadastrar e gerenciar contatos, com persistência de dados em um banco SQLite.

Projeto criado para praticar a integração entre Java e banco de dados utilizando JDBC e operações CRUD.

## ⚙️ Funcionalidades

- Cadastrar contatos com nome e telefone.
- Listar os contatos cadastrados.
- Excluir contatos pelo ID.
- Atualizar o telefone de um contato.
- Verificar se o ID existe antes de solicitar o novo telefone.
- Informar quando nenhum contato é encontrado para atualização ou exclusão.
- Manter os contatos salvos entre as execuções.

## 🛠️ Tecnologias utilizadas

- Java
- JDBC
- SQLite
- Driver JDBC para SQLite
- Scanner para entrada de dados pelo terminal

## 📚 Conceitos praticados

- **CRUD:** criação, leitura, atualização e exclusão de registros.
- **PreparedStatement:** utilização de parâmetros nas operações com os contatos.
- **ResultSet:** acesso aos resultados das consultas.
- **Métodos:** organização das operações em funções específicas.
- **Condicionais e repetição:** controle do menu com `switch`, `if` e `do/while`.
- **Tratamento de exceções:** captura de erros de banco com `SQLException`.
- **Try-with-resources:** fechamento automático de conexões, statements e resultados.

## 💻 Menu da aplicação

```text
Lista De contatos

1 - Adicionar um contato
2 - Ver Contatos
3 - Remover
4 - Atualizar Contato
5 - Sair
```

Na atualização, a aplicação consulta o ID informado. Se ele não existir, exibe uma mensagem e retorna ao menu sem pedir o novo telefone.

## 🗄️ Banco de dados

A conexão utiliza o arquivo SQLite:

```text
teste-banco.db
```

Como o caminho é relativo, a localização do arquivo depende do diretório em que a aplicação é executada.

A tabela utilizada pela agenda é `novosUsuarios`:

```sql
CREATE TABLE IF NOT EXISTS novosUsuarios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    telefone VARCHAR(20)
);
```

| Coluna | Descrição |
|---|---|
| `id` | Identificador único gerado automaticamente |
| `nome` | Nome do contato |
| `telefone` | Telefone armazenado como texto |

**Atenção:** a versão atual possui o método `criarTabela`, mas ele ainda não é chamado pelo programa. Antes de utilizar a agenda, crie a tabela com o SQL acima ou adicione esta chamada logo após abrir a conexão, antes de exibir o menu:

```java
criarTabela(conn, "novosUsuarios");
```

## ▶️ Como executar

1. Clone este repositório.
2. Abra o projeto em uma IDE com suporte a Java.
3. Configure o JDK e adicione o driver JDBC do SQLite (`org.xerial:sqlite-jdbc`) às dependências do projeto.
4. Prepare a tabela conforme as instruções da seção de banco de dados.
5. Execute a classe `App`, do pacote `br.exemplo`.
6. Utilize as opções do menu pelo terminal.

## 🚧 Ajustes e melhorias planejadas

- Mover o fechamento do `Scanner` para depois do `do/while`. Atualmente, ele está dentro do laço e impede novas leituras após a primeira operação.
- Inicializar a tabela automaticamente.
- Permitir nomes completos com espaços.
- Validar entradas não numéricas no menu e nos IDs.
- Validar nomes e telefones.
- Exibir uma mensagem quando a lista estiver vazia.
- Separar o menu e as operações de banco em classes específicas.

## 👨‍💻 Autor

Desenvolvido por **Nickolas Martins** como projeto de estudo em Java e SQL.

[Meu GitHub](https://github.com/niickolass11-stack)
