/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;

/**
 *
 * @author User
 */
public class TeamMembership {
     private int membershipID;
    private int teamID;
    private int playerID;

    public TeamMembership() {
    }

    public TeamMembership(int membershipID, int teamID, int playerID) {
        this.membershipID = membershipID;
        this.teamID = teamID;
        this.playerID = playerID;
    }

    public int getMembershipID() {
        return membershipID;
    }

    public void setMembershipID(int membershipID) {
        this.membershipID = membershipID;
    }

    public int getTeamID() {
        return teamID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    @Override
    public String toString() {
        return "TeamMembership{" + "membershipID=" + membershipID + ", teamID=" + teamID + ", playerID=" + playerID + '}';
    }
    
}
