/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;
import java.sql.Date;
//import java.util.Date;
/**
 *
 * @author User
 */
public class TournamentDetails {
    private int tournamentID;
    private java.sql.Date tournamentStartDate;
    private java.sql.Date tournamentEndDate;
    private double prizePool;

    public TournamentDetails() {
    }
    
    public TournamentDetails(int tournamentID, Date tournamentStartDate, Date tournamentEndDate, double prizePool) {
        this.tournamentID = tournamentID;
        this.tournamentStartDate = tournamentStartDate;
        this.tournamentEndDate = tournamentEndDate;
        this.prizePool = prizePool;
    }

    public int getTournamentID() {
        return tournamentID;
    }

    public void setTournamentID(int tournamentID) {
        this.tournamentID = tournamentID;
    }

    public Date getTournamentStartDate() {
        return tournamentStartDate;
    }

    public void setTournamentStartDate(Date tournamentStartDate) {
        this.tournamentStartDate = tournamentStartDate;
    }

    public Date getTournamentEndDate() {
        return tournamentEndDate;
    }

    public void setTournamentEndDate(Date tournamentEndDate) {
        this.tournamentEndDate = tournamentEndDate;
    }

    public double getPrizePool() {
        return prizePool;
    }

    public void setPrizePool(double prizePool) {
        this.prizePool = prizePool;
    }

    @Override
    public String toString() {
        return "TournamentDetails{" + "tournamentID=" + tournamentID + ", tournamentStartDate=" + tournamentStartDate + ", tournamentEndDate=" + tournamentEndDate + ", prizePool=" + prizePool + '}';
    }


    
    
}


