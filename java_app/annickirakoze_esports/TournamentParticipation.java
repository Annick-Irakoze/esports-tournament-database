/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;

/**
 *
 * @author User
 */
public class TournamentParticipation {
     private int playerID;
    private int tournamentID;
    private int rankNo;
    private int paymentCode;
    private double prizeWon;

    public TournamentParticipation() {
    }

    public TournamentParticipation(int playerID, int tournamentID, int rankNo, int paymentCode, double prizeWon) {
        this.playerID = playerID;
        this.tournamentID = tournamentID;
        this.rankNo = rankNo;
        this.paymentCode = paymentCode;
        this.prizeWon = prizeWon;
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

    public int getRankNo() {
        return rankNo;
    }

    public void setRankNo(int rankNo) {
        this.rankNo = rankNo;
    }

    public int getPaymentCode() {
        return paymentCode;
    }

    public void setPaymentCode(int paymentCode) {
        this.paymentCode = paymentCode;
    }

    public double getPrizeWon() {
        return prizeWon;
    }

    public void setPrizeWon(double prizeWon) {
        this.prizeWon = prizeWon;
    }

    @Override
    public String toString() {
        return "TournamentParticipation{" + "playerID=" + playerID + ", tournamentID=" + tournamentID + ", rankNo=" + rankNo + ", paymentCode=" + paymentCode + ", prizeWon=" + prizeWon + '}';
    }

}
