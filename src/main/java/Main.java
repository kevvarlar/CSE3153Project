
import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // unmodified (i noted unmodified for the parts i didn't change)
        SqlServerConnector sqlConnector = new SqlServerConnector();
        // unmodified
        Connection connection = sqlConnector.connectToSqlServer();
        // added this if it errors and returns safely
        if(connection==null) {
            System.out.println("Check for Database errors.");
            System.out.println("Error message.");
            return;
        }

        // added this to read user input from console
        Scanner scanner = new Scanner(System.in);
        // unmodified
        String readPlayers =
                "SELECT * FROM game_data.players;";
    String createPlayer =
        "INSERT INTO game_data.players (username, player_level, class_id) SELECT ?, 1, class_id"
            + " FROM game_data.classes WHERE class_name=?;";
         String updatePlayer = "UPDATE game_data.players SET player_level += ? WHERE username = ?;";
        String deletePlayer =
                "DELETE FROM game_data.players WHERE username = ?;";
    String detailedPlayerInfo =
        "SELECT c.class_name, COUNT(p.player_id) AS total_players, AVG(p.player_level) AS"
            + " average_level FROM game_data.classes c JOIN game_data.players p ON c.class_id ="
            + " p.class_id GROUP BY c.class_name"; // Average level of each class
        // added
        int choice = 0;
        // added switch menu
        while (choice != 6) {

            System.out.println("----------------------------");
            System.out.println("RPG MENU for Database");
            System.out.println("1. Add a new player (INSERT)");
            System.out.println("2. View players (SELECT)");
            System.out.println("3. Level up a player (UPDATE)");
            System.out.println("4. Delete a player (DELETE)");
            System.out.println("5. View class stats (JOIN)");
            System.out.println("6. Exit");
            System.out.println("----------------------------");
            System.out.print("Enter: ");
            
                choice = Integer.parseInt(scanner.nextLine());


                switch (choice) {
                    case 1:
                        // user inputs
                        System.out.print("Enter the new player's USERNAME: ");
                        String username = scanner.nextLine();
                        System.out.println("Classes: Rogue, Mage, Archer");
                        System.out.print("Enter class: ");
                        String player_class = scanner.nextLine();
                        // unmodified
                        sqlConnector.createNewPlayer(
                                createPlayer,
                                connection,
                                username,
                                player_class
                        );
                        break;

                    case 2:
                        // unmodified
                        sqlConnector.getPlayers(readPlayers, connection);
                        break;

                    case 3:
                        // added 3rd user input and fixed dupe variable issue
                        System.out.print("Level up who? Enter user: ");
                        String updateUsername = scanner.nextLine();
                        System.out.print("How many levels?");
                        int level_up_by = Integer.parseInt(scanner.nextLine());
                        sqlConnector.levelUp(
                                updatePlayer,
                                connection,
                                level_up_by,
                                updateUsername
                        );
                        break;
                    case 4:
                        // added 4th user input, fixed dupe variable issue
                        System.out.print("Enter the user you want to delete: ");
                        String deleteUsername= scanner.nextLine();
                        sqlConnector.deletePlayer(
                                deletePlayer,
                                connection,
                                deleteUsername
                        );
                        break;
                    case 5:
                        sqlConnector.getAverageLevels(
                                detailedPlayerInfo,
                                connection
                        );
                        break;

                    case 6:
                        // exit case
                        System.out.println("Exiting..");
                        break;
                }

            }
                        
        sqlConnector.endConnection(connection);
        scanner.close();
    }
}


