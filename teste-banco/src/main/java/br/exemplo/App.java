package br.exemplo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;




public class App 
{
    public static void main( String[] args )
    {
        String caminho = "jdbc:sqlite:teste-banco.db";

        Scanner scanner = new Scanner(System.in);
        
        // Variaveis Do Projeto
        
        int opcao;
        boolean on = true;
        
        int idDoUser;
        String newPhone;
        String phoneUser;
        String nomeUser;
        
        
        // Menu Da Lista De Contatos
        do {

            try (Connection conn = DriverManager.getConnection(caminho)) {

            


            System.out.println("Lista De contatos");

            System.out.println("1 - Adicionar um contato");
            System.out.println("2 - Ver Contatos");
            System.out.println("3 - Remover");
            System.out.println("4 - Atualizar Contato");
            System.out.println("5 - Sair");

            System.out.println("Selecione a opçao desejada: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome que deseja adicionar: ");
                    nomeUser = scanner.next().toUpperCase();

                    System.out.println("Insira o telefone: ");
                    phoneUser = scanner.next().toUpperCase();

                    adicionarUsuario(conn, nomeUser, phoneUser);
                    
                    break;
                
                case 2:
                    
                    vizualizarTable(conn);
                    break;

                case 3: 

                    vizualizarTable(conn);

                    System.out.println("-----------------------------------------------");
                    System.out.println("Digite o ID do usuario que deseja excluir: ");
                    idDoUser = scanner.nextInt();

                    deletarUsuario(conn, idDoUser);
                    break;

                case 4:

                    vizualizarTable(conn);



                    System.out.println("Digite o ID do contato a ser atualizado: ");
                    idDoUser = scanner.nextInt();

                    if(!contatoExiste(conn, idDoUser)) {

                        System.out.println("Contato nao encontrado");
                        break;
                    } else {

                        System.out.println("Digite o novo telefone: ");
                        newPhone = scanner.next();

                        atualizarContato(conn, newPhone, idDoUser);
                        break;
                
            }
            
            case 5:

                System.out.println("Encerrando");
                on = false;
                break;
            
            default:

                System.out.println("Opçao invalida");
                break;
            }

        }
            catch (SQLException e) {

                System.err.println("Erro ao acessar o banco: " + e.getMessage());
            
        }

        scanner.close();
        
    }while(on);
    

}
                
            
                // Fim Da lista de Contatos

     
    // Funçoes Do Banco De Dados

    public static void criarTabela (Connection conn, String table) throws SQLException {

        try (Statement stmt = conn.createStatement()) {

            stmt.execute(

                "CREATE TABLE IF NOT EXISTS " + table + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "telefone VARCHAR(20))"
            );
        }
    }


    // Funçoes da Lista de contatos

    public static void adicionarUsuario(Connection conn, String nome, String phone) throws SQLException{

        // Todos os contatos vao ter letra maiucula usando o upperCase() para padronizar

        String sql = "INSERT INTO novosUsuarios (nome, telefone) VALUES (? , ?)";

        try (PreparedStatement insert = conn.prepareStatement(sql)) {

            insert.setString(1, nome);
            insert.setString(2, phone);
            insert.executeUpdate();

            System.out.println("O usuario " + nome + " com o " + phone + " foi aidcionado");
        }

    }

    public static boolean contatoExiste(Connection conn, int id)throws SQLException {

        String sql = "SELECT id FROM novosUsuarios WHERE id = ?";

        try(PreparedStatement consulta = conn.prepareStatement(sql)) {

            consulta.setInt(1, id);
        
        try(ResultSet resultado = consulta.executeQuery()) {

            return resultado.next();
        }
    }

    }

    public static void atualizarContato(Connection conn, String newPhone, int id) throws SQLException {

        // Se o nome do usuario nao estiver no banco de dados , a mensagem "usuario nao encontrado" aparece antes de adicionar um novo telefone

        String sql = "UPDATE novosUsuarios SET telefone = ? WHERE id = ?" ;

        try(PreparedStatement update = conn.prepareStatement(sql)) {

            update.setString(1, newPhone);
            update.setInt(2, id);

            
            
            
            int linhasAtualizadas = update.executeUpdate();

            

            if(linhasAtualizadas > 0

            ) {

                

                System.out.println("Telefone atualizado com sucesso !");
            }else {

                System.out.println("Contato não encontrado");
            }
        }

    }

    public static void vizualizarTable(Connection conn) throws SQLException {

        // Se o banco de dados estiver vazio a mensagem "Lista de contatos vazia" vai aparecer
        String sql = "SELECT id, nome, telefone FROM novosUsuarios";

        try (PreparedStatement select = conn.prepareStatement(sql);
        ResultSet rs = select.executeQuery()) {

            System.out.println("Exibindo Lista de Contatos");
            System.out.println("--------------------------------------");
            while (rs.next()) {

                System.out.println("ID: " + rs.getString("id") +  " | Nome: " + rs.getString("nome") + " | Telefone: " + rs.getString("telefone"));
                System.out.println("----------------------------------");
            }
        }


    }
    
    public static void deletarUsuario(Connection conn, int id) throws SQLException {
        // podem existir varios contatos com o mesmo nome, entao o id vai ser o quem o usuario escolhe para deletar o contato

        String sql = "DELETE FROM novosUsuarios WHERE id = ?";

        try (PreparedStatement delete = conn.prepareStatement(sql)) {

             delete.setInt(1, id);
            

        
int linhasAfetadas = delete.executeUpdate();




    if (linhasAfetadas > 0) {
    
    

    System.out.println("Contato excluido com sucesso");
    } else {

        System.out.println("Nenhum contato encontrado");
    }

        };
   

    }
    
}
            

   




