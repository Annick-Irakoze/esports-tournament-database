/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author User
 */
public class DBDataSource {
    private Connection conn;

    public DBDataSource() {
    }

    public boolean connectDB() {
        try {
            conn = DriverManager.getConnection("jdbc: mysql://10.29.35.146", "yourID", "yourPassword");
            System.out.println("Connection established successfully.");
            return true;
        } catch (SQLException e) {
            System.out.println("I'm sorry, the syst mis not currently availabl .");
            System.out.println("Please try again later.");
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public void disConnectDB() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Connection closed successfully.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing the connection: " + e.getMessage());
        }
    }

    public Player getPlayer(String email) { //"johndoe@example.com"
        return new Player();
    }

    public ArrayList<Team> getTeams(String gameCode) {
        ArrayList<Team> teams = new ArrayList<Team>();

        try {
            Statement sqlStatement = conn.createStatement();

            ResultSet rSet = sqlStatement.executeQuery("select teamID,"
                    + " teamName, creationDate, gameCode"
                    + " from Team"
                    + " where gameCode = '" + gameCode + "';");

            while (rSet.next()) {
                teams.add(new Team(rSet.getInt("teamId"),
                        rSet.getString("teamName"),
                        rSet.getDate("creationDate"),
                        rSet.getString("gameCode")));
            }

        } catch (SQLException e) {
            System.out.print("Database fetch for Teams failed: ");
            System.out.println(e.getMessage());
        }
        return teams;
    }

        public ArrayList<Team> getAllTeams() {
        ArrayList<Team> teams = new ArrayList<Team>();

        try {
            Statement sqlStatement = conn.createStatement();

            ResultSet rSet = sqlStatement.executeQuery("select teamID,"
                    + " teamName, creationDate, gameCode"
                    + " from Team"
                    + ";");

            while (rSet.next()) {
                teams.add(new Team(rSet.getInt("teamId"),
                        rSet.getString("teamName"),
                        rSet.getDate("creationDate"),
                        rSet.getString("gameCode")));
            }

        } catch (SQLException e) {
            System.out.print("Database fetch for Teams failed: ");
            System.out.println(e.getMessage());
        }
        return teams;
    }

    public ArrayList<Game> getGames() {
        ArrayList<Game> games = new ArrayList<Game>();

        try {
            Statement sqlStatement = conn.createStatement();

            ResultSet rSet = sqlStatement.executeQuery("select gameCode,"
                    + " title, genreID, price, gameDesc"
                    + " from Game"
                    + " ;");

            while (rSet.next()) {
                games.add(new Game(rSet.getString("gameCode"),
                        rSet.getString("title"),
                        rSet.getInt("genreID"),
                        rSet.getDouble("price"),
                        rSet.getString("gameDesc")));
            }

        } catch (SQLException e) {
            System.out.print("Database fetch for Teams failed: ");
            System.out.println(e.getMessage());
        }
        return games;
    }

    
    int addItemToCart(Cart newItem) {
        //Create connection to database
        int rowsInserted = -1;
        //Build query
        PreparedStatement ps;
        try {
            ps = conn.prepareStatement("INSERT into Cart "
                    + "(gameQty, playerID, tournamentID) "
                    + "VALUES (?, ?, ?)");

            ps.setInt(1, newItem.getGameQty());
            ps.setInt(2, newItem.getPlayerID());
            ps.setInt(3, newItem.getTournamentID());

            rowsInserted = ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Database insert failed.");
            System.out.println(ex.getMessage());
        }

        return rowsInserted;
    }
    
    
    
    public int insertNewPlayer(Player newPlayer, PaymentMethod payMethod) {
        //Create connection to database
        int rowsInsertedPayment = -1;
        int rowsInsertedPlayer = -1;
        //Build queries
        PreparedStatement ps0;
        PreparedStatement ps1;
              
        try {
            
            // payment first because of ForeignKey relationship
            ps0 = conn.prepareStatement("INSERT into PaymentMethod "
                    + "(paymentDesc, paymentDetails, "
                     + "paidAmount) "
                    + "VALUES (?, ?, ?)");
            
            ps1 = conn.prepareStatement("INSERT into Player "
                    + "(firstName, lastName, dateOfBirth, "
                    + "country, email, password,"
                    + "paymentCode) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)");

            
            ps0.setString(1, payMethod.getPaymentDesc());
            ps0.setString(2, payMethod.getPaymentDetails());
            ps0.setDouble(3, payMethod.getPaidAmount());
            
            
            ps1.setString(1, newPlayer.getFirstName());
            ps1.setString(2, newPlayer.getLastName());
            ps1.setDate(3, newPlayer.getDateOfBirth());
            ps1.setString(4, newPlayer.getCountry());
            ps1.setString(5, newPlayer.getEmail());
            ps1.setString(6, newPlayer.getPassword());
            ps1.setInt(7, newPlayer.getPaymentCode());

            rowsInsertedPayment = ps0.executeUpdate();
            
            rowsInsertedPlayer = ps1.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Database insert failed.");
            System.out.println(ex.getMessage());
        }

        return rowsInsertedPlayer;

    }
    
        
    public ArrayList<TeamMembership> getTeamMemberships() {
        return new ArrayList<TeamMembership>();
    }
}
