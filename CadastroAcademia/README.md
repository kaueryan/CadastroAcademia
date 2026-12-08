# CadastroAcademia

Projeto acadêmico em Java Swing, JDBC e MySQL para cadastro de alunos de academia.

## Requisitos
- JDK 17 ou superior
- IntelliJ IDEA
- MySQL Server (e MySQL Workbench, opcional)

## 1. Criar o banco
Abra o MySQL Workbench ou outro cliente MySQL e execute todo o conteúdo de `banco/academia.sql`.

## 2. Configurar o acesso ao MySQL
Abra:
`src/main/java/br/com/academia/database/Conexao.java`

Altere:
- `USUARIO` para seu usuário do MySQL (por padrão, `root`)
- `SENHA` para a senha configurada no seu MySQL

A URL está configurada para MySQL local na porta 3306 e banco `academia`.

## 3. Abrir no IntelliJ IDEA
1. Extraia o arquivo ZIP.
2. No IntelliJ, escolha **File > Open** e selecione a pasta `CadastroAcademia` (a pasta que contém `pom.xml`).
3. Aguarde o Maven carregar as dependências.
4. Configure o Project SDK como JDK 17 ou superior.
5. Abra `src/main/java/br/com/academia/Main.java`.
6. Clique no triângulo verde ao lado do método `main` e escolha **Run 'Main.main()'**.

## Funcionalidades
- Incluir: insere o aluno no MySQL por meio de `PreparedStatement`.
- Limpar: limpa todos os campos.
- Apresenta Dados: mostra os valores da tela em JSON dentro de um `JOptionPane`.
- Sair: solicita confirmação e fecha a janela.

## Observações
- O programa espera idade como número inteiro.
- Peso e altura aceitam ponto ou vírgula como separador decimal.
- O botão Apresenta Dados converte o conteúdo atual da tela para JSON; não consulta o banco.
- A tabela possui um ID auto incremental adicional para identificar cada registro.
