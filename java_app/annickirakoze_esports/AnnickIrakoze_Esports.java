/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package annickirakoze_esports;
import java.util.ArrayList;
import java.sql.Date;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class AnnickIrakoze_Esports {
    
    static DBDataSource ds;
    static Player currentPlayer;
    static Scanner input = new Scanner(System.in);
    static ArrayList<Tournament> tournaments = new ArrayList<>();
    static ArrayList<TournamentDetails> tournament = new ArrayList<>();
    static ArrayList<Cart> cart = new ArrayList<>();
    //static ArrayList<Player> player = new ArrayList<>();
    //static ArrayList<Team> team = new ArrayList<>();
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int userSelection = 0;

        String userString;

        ds = new DBDataSource();

        while (userSelection != 3) {
            displayLoginMenu();
            try {
                userString = input.nextLine();
                userSelection = Integer.parseInt(userString);
                switch (userSelection) {
                    case 1:
                        if (logInUser()) {
                            System.out.println("Welcome, " + currentPlayer.getFirstName());
                            gamerMenu();
                        } else {
                            System.out.println("No account found, please register.");
                        }
                        break;
                    case 2:
                        if (createNewPlayer()) {
                            System.out.println("Welcome new customer, " + currentPlayer.getFirstName());
                            System.out.println("Please log in.");
                        } else {
                            System.out.println("I'm sorry, the account could not be created.");
                        }
                        break;
                    case 3:
                        logUserOut();
                        break;
                    default:
                        System.out.println("Sorry, that is an invalid response. Try again.");
                        break;
                }
            } catch (NumberFormatException ex) {
                System.out.println("Please enter an integer value "
                        + "between 1 and 3");
            }
        }
    }

    private static void displayLoginMenu() {
        System.out.println("***********************************************************************");
        System.out.println("***                                                                 ***");
        System.out.println("***                     Welcome to ORU E-Sports                     ***");
        System.out.println("***                                                                 ***");
        System.out.println("***********************************************************************");

        System.out.println(" 1. Player Login");
        System.out.println(" 2. New Player Registration");
        System.out.println(" 3. Exit");
    }

    private static boolean logInUser() {
        String usersEmail;
        boolean loginSuccess = false;

        System.out.println("Welcome to ORU E-Sports");
        System.out.println("Please enter your email address: ");

        usersEmail = input.nextLine();

        if (ds.connectDB()) {
            currentPlayer = ds.getPlayer(usersEmail);
            ds.disConnectDB();
            if (currentPlayer != null) {
                loginSuccess = true;
            }
            ds.disConnectDB();
        } else {
            System.out.println("System not currently available.");
        }
        return loginSuccess;
    }

    private static void gamerMenu() {
        int userSelection = -1;
        String userString;

        while (userSelection != 6) {
            displayGamerMenu();
            try {
                userString = input.nextLine();
                userSelection = Integer.parseInt(userString);

                switch (userSelection) {
                    case 1:
                        browseByTeams();
                        break;
                    case 2:
                        searchForTournaments();
                        break;
                    case 3:
                        viewCart();
                        break;
                    case 4:
                        oneClickCheckOut();
                        break;
                    case 5:
                        viewPlayerInfoWithPayment();
                        break;
                    case 6:
                        System.out.println("Returning to previous memu.");
                        break;
                    default:
                        System.out.println("Sorry, that is an invalid response. Try again.");
                        break;
                }
            } catch (Exception ex) {
                System.out.println("Please enter an integer value between 1 and 6");
            }
        }

    }

    private static void displayGamerMenu() {
        System.out.println("***********************************************************************");
        System.out.println("***                                                                 ***");
        System.out.println("***                   ORU E-Sports Player Access                    ***");
        System.out.println("***                                                                 ***");
        System.out.println("***********************************************************************");

        System.out.println(" 1. Browse by Genre");
        System.out.println(" 2. Search Tournament name");
        System.out.println(" 3. View/Edit Cart");
        System.out.println(" 4. One Click Check Out");
        System.out.println(" 5. View Player Information/Payment");
        System.out.println(" 6. Return to previous menu");
    }

    private static boolean createNewPlayer() {
        String userEmail;
        boolean userAdded = false;
        Player newPlayer = new Player();

        System.out.print("Please Input your email address: ");
        userEmail = input.nextLine();

        if (ds.connectDB()) {
            if (ds.getPlayer(userEmail) != null) {
                System.out.println("Email is already registered.");

            } else {

                try {
                    //add user input checks
                    newPlayer.setEmail(userEmail);
                    System.out.print("\nPlease Input your first name (30 chars max): ");
                    newPlayer.setFirstName(input.nextLine());
                    System.out.print("\nPlease Input your last name (50 chars max): ");
                    newPlayer.setLastName(input.nextLine());
                    System.out.print("\nPlease Input your country (50 chars max): ");
                    newPlayer.setCountry(input.nextLine());
                    System.out.print("\nEnter your date of birth (yyyy-mm-dd): ");
                    String dateString = input.nextLine();
                    Date sqlDate = Date.valueOf(dateString);
                    newPlayer.setDateOfBirth(sqlDate);
                    System.out.print("\nPlease Input your password (20 chars max): ");
                    newPlayer.setPassword(input.nextLine());

                    PaymentMethod payMethod = new PaymentMethod();

                    System.out.print("\nPlease Input your credit card company (AMEX, MCRD, or VISA - 4 chars only): ");
                    payMethod.setPaymentDesc(input.nextLine());
                    System.out.print("\nPlease Input your credit card number (16 chars max): ");
                    payMethod.setPaymentDetails(input.nextLine());

                    userAdded = ds.insertNewPlayer(newPlayer, payMethod) > 0;
                    if (userAdded) {
                        currentPlayer = newPlayer;
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid date format. Please use yyyy-mm-dd.");
                }
            }
            ds.disConnectDB();
        } else {
            System.out.println("System not currently available.");
        }
        return userAdded;
    }

    private static boolean logUserOut() {
        System.out.print("Thank you for visiting. Good Bye!");
        if (currentPlayer != null) {
            System.out.println(", " + currentPlayer.getFirstName());
        }
        return true;
    }

    private static void browseByTeams() {
        int userSelection = -1;
        String userInput, teamSelection;
        ArrayList<Game> gameList;
        ArrayList<Team> teams;

        while (userSelection != 0) {
            listGames();
            System.out.println("Please enter the Game Code to browse teams or type 'exit' to quit:");

            userInput = input.nextLine();
            if (userInput.equalsIgnoreCase("exit")) {
                userSelection = 0;
                break;
            }

            String selectedGameCode = userInput.trim();

            if (!selectedGameCode.isEmpty()) {
                if (ds.connectDB()) {
                    teams = ds.getTeams(selectedGameCode);
                    ds.disConnectDB();

                    if (!teams.isEmpty()) {
                        for (Team team : teams) {
                            System.out.println("Team ID: " + team.getTeamID());
                            System.out.println("Team Name: " + team.getTeamName());
                            System.out.println("Creation Date: " + team.getCreationDate());
                            System.out.println("Game Code: " + team.getGameCode());
                            System.out.println();

                            System.out.println("Press Enter to continue browsing...");
                            input.nextLine();
                        }
                    } else {
                        System.out.println("No teams found for that Game Code.");
                    }
                } else {
                    System.out.println("Database connection failed.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid Game Code.");
            }
        }
    }

    private static void listTeams() {
        ArrayList<Team> teamList;

        System.out.println("Available Teams");
        if (ds.connectDB()) {
            teamList = ds.getAllTeams();
            if (!teamList.isEmpty()) {
                System.out.printf("%5s      %45s     %12s\n", "Team ID", "Name", "GameCode");
                for (int i = 0; i < teamList.size(); i++) {
                    System.out.printf("%5s      %45s     %12s\n",
                            teamList.get(i).getTeamID(),
                            teamList.get(i).getTeamName());
                    teamList.get(i).getGameCode();

                }
            } else {
                System.out.printf("No Teams available in the database!");
            }
            ds.disConnectDB();
        }
    }

    private static void listGames() {
        ArrayList<Game> gameList;

        System.out.println("Available Games");
        if (ds.connectDB()) {
            gameList = ds.getGames(); // Assumes this method exists and returns ArrayList<Game>
            if (!gameList.isEmpty()) {
                System.out.printf("%-12s %-30s %-10s %-10s %-50s\n",
                        "Game Code", "Title", "Genre ID", "Price", "Description");
                for (Game game : gameList) {
                    System.out.printf("%-12s %-30s %-10d %-10.2f %-50s\n",
                            game.getGameCode(),
                            game.getTitle(),
                            game.getGenreID(),
                            game.getPrice(),
                            game.getGameDesc());
                }
            } else {
                System.out.println("No Games available in the database!");
            }
            ds.disConnectDB();
        } else {
            System.out.println("Could not connect to the database.");
        }
    }

    private static boolean addTournamentToCart(Tournament tournamentAdded, int gameQty) {
        boolean addToCart = false;
        Cart newCartItem = new Cart();

        newCartItem.setGameQty(gameQty);
        newCartItem.setPlayerID(currentPlayer.getPlayerID());
        newCartItem.setTournamentID(tournamentAdded.getTournamentID());
        if (ds.connectDB()) {
            if (ds.addItemToCart(newCartItem) > 0) {
                addToCart = true;
            }
            ds.disConnectDB();
        }

        return addToCart;
    }

    private static void searchForTournaments() {
        System.out.println("In searchForBooks");
        System.out.println("\nSearch Tournaments by:");
        System.out.println("1. Name (supports wildcards like '*')");
        System.out.println("2. Date Range (YYYY-MM-DD)");
        System.out.print("Choose an option (1 or 2): ");

    int option = input.nextInt();
    input.nextLine(); // clear newline
    
    ArrayList<Tournament> result = new ArrayList<>();
    

    switch (option) {
        case 1: // Search by name
            System.out.print("Enter tournament name or pattern : ");
            String userString = input.nextLine().trim().toLowerCase();
            String regex = userString.replace("*", ".*"); // turn wildcard into regex

            for (Tournament t : tournaments) {
                if (t.getTournamentName().toLowerCase().matches(regex)) {
                    result.add(t);
                }
            }
            break;

        /*case 2: // Search by date range
            
            System.out.println("Start Date: " + tournamentStartDate);
            System.out.println("End Date: " + tournamentEndDate);
        
        // Comparing dates
        if (!tournamentStartDate.before(tournamentEndDate)) {
            System.out.println("Start date is after or equal to end date");
        } else {
            System.out.println("Start date is before end date");
        }
    
            break;*/

        default:
            System.out.println("Invalid option.");
            return;
    }

    // Show matched results
    if (result.isEmpty()) {
        System.out.println("No tournaments found.");
    } else {
        System.out.println("\nMatching Tournaments:");
        for (int i = 0; i < result.size(); i++) {
            System.out.println((i + 1) + ". " + result.get(i));
        }

        System.out.print("Enter the number of the tournament to add to cart (or 0 to cancel): ");
        int choice = input.nextInt();
        if (choice > 0 && choice <= result.size()) {
            Tournament selected = result.get(choice - 1);
            System.out.print("Enter quantity: ");
            int qty = input.nextInt();

            boolean success = addTournamentToCart(selected, qty);
            if (success) {
                System.out.println(" Tournament added to cart!");
            } else {
                System.out.println(" Failed to add to cart.");
            }
        }
    }
    }

    private static void viewCart() {
        System.out.println("In viewShoppingCart");
        if (cart.isEmpty()) {
        System.out.println("Your shopping cart is empty.");
        return;
    }

    System.out.println("Items in your shopping cart:");
    for (int i = 0; i < cart.size(); i++) {
        System.out.println((i + 1) + ". " + cart.get(i));
    }

    System.out.print("Enter the number of the item to remove (or 0 to cancel): ");
    int choice = input.nextInt();
    input.nextLine(); // consume leftover newline

    if (choice > 0 && choice <= cart.size()) {
        Cart removedItem = cart.remove(choice - 1);
        System.out.println(removedItem + " was removed from your cart.");
    } else if (choice == 0) {
        System.out.println("No items were removed.");
    } else {
        System.out.println("Invalid choice.");
    }
    }

    private static void oneClickCheckOut() {
        System.out.println("In oneClickCheckOut");
        Team team = new Team(); // Initializing team
        Player player = new Player(); // Initializing player
        int membershipID = 1;
        
        TeamMembership membership = new TeamMembership(membershipID, team.getTeamID(), player.getPlayerID());
         // Show Player Info
        System.out.println("Player Information:");
        System.out.println("Name: " + player.getFirstName());
        System.out.println("Team: " + team.getTeamName());
        System.out.println("Game: " + team.getGameCode()); // assuming team has a game
    //System.out.println("Tournament: " + team.getTournament().getTournamentName()); // assuming team has a tournament
    //System.out.println("Tournament: " + membershipID); // assuming team has a tournament

    // Display Invoice
        TournamentDetails tournament = new TournamentDetails(); 
        Tournament tournaments = new Tournament(); 

        System.out.println("\n--- Invoice ---");
        System.out.println("Tournament Name: " + tournaments.getTournamentName());
        System.out.println("Start Date: " + tournament.getTournamentStartDate());
        System.out.println("End Date: " + tournament.getTournamentEndDate());
    
    
    // Empty the cart 
        cart.clear(); 
        System.out.println("\nThank you for your purchase!");
        
    }

    private static void viewPlayerInfoWithPayment() {
        System.out.println("In viewPersonalInfo");
        Player player= new Player(); 
        TournamentParticipation participation = new TournamentParticipation();
        System.out.println("\n--- Player Information ---");
        System.out.println("Name: " + player.getFirstName() + " " + player.getLastName());
        System.out.println("Email: " + player.getEmail());

        System.out.println("\n--- Payment Information ---");
        System.out.println("Payment Code: " + participation.getPaymentCode());
    }
    
}
