/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;

/**
 *
 * @author User
 */
public class Tournament {
    private int tournamentID;
    private String tournamentName;
    private String gameCode;
    
    public Tournament() {
    }

    public Tournament(int tournamentID, String tournamentName, String gameCode) {
        this.tournamentID = tournamentID;
        this.tournamentName = tournamentName;
        this.gameCode = gameCode;
    }

    public int getTournamentID() {
        return tournamentID;
    }

    public void setTournamentID(int tournamentID) {
        this.tournamentID = tournamentID;
    }

    public String getTournamentName() {
        return tournamentName;
    }

    public void setTournamentName(String tournamentName) {
        this.tournamentName = tournamentName;
    }

    public String getGameCode() {
        return gameCode;
    }

    public void setGameCode(String gameCode) {
        this.gameCode = gameCode;
    }

    @Override
    public String toString() {
        return "Tournament{" + "tournamentID=" + tournamentID + ", tournamentName=" + tournamentName + ", gameCode=" + gameCode + '}';
    }
}
