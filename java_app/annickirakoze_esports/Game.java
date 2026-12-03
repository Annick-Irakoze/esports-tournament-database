/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;

/**
 *
 * @author User
 */
public class Game {
    private String gameCode;
    private String title;
    private int genreID;
    private double price;
    private String gameDesc;

    public Game() {
    }

    public Game(String gameCode, String title, int genreID, double price, String gameDesc) {
        this.gameCode = gameCode;
        this.title = title;
        this.genreID = genreID;
        this.price = price;
        this.gameDesc = gameDesc;
    }

    public String getGameCode() {
        return gameCode;
    }

    public void setGameCode(String gameCode) {
        this.gameCode = gameCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGenreID() {
        return genreID;
    }

    public void setGenreID(int genreID) {
        this.genreID = genreID;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getGameDesc() {
        return gameDesc;
    }

    public void setGameDesc(String gameDesc) {
        this.gameDesc = gameDesc;
    }

    @Override
    public String toString() {
        return "Game{" + "gameCode=" + gameCode + ", title=" + title + ", genreID=" + genreID + ", price=" + price + ", gameDesc=" + gameDesc + '}';
    }
    
}
