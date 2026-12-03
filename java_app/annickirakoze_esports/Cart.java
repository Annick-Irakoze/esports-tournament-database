/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;

/**
 *
 * @author User
 */
public class Cart {
    private int cartID;
    private int playerID;
    private int tournamentID;
    private int gameQty;

    public Cart() {
    }

    public Cart(int cartID, int playerID, int tournamentID, int gameQty) {
        this.cartID = cartID;
        this.playerID = playerID;
        this.tournamentID = tournamentID;
        this.gameQty = gameQty;
    }

    public int getCartID() {
        return cartID;
    }

    public void setCartID(int cartID) {
        this.cartID = cartID;
    }

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public int getTournamentID() {
        return tournamentID;
    }

    public void setTournamentID(int tournamentID) {
        this.tournamentID = tournamentID;
    }

    public int getGameQty() {
        return gameQty;
    }

    public void setGameQty(int gameQty) {
        this.gameQty = gameQty;
    }

    @Override
    public String toString() {
        return "Cart{" + "cartID=" + cartID + ", playerID=" + playerID + ", tournamentID=" + tournamentID + ", gameQty=" + gameQty + '}';
    }
}

