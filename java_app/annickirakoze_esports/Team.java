/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;

import java.sql.Date;
/**
 *
 * @author User
 */
public class Team {
    private int teamID;
    private String teamName;
    private java.sql.Date creationDate;
    private String gameCode;
    
    public Team() {
    }

    public Team(int teamID, String teamName, Date creationDate, String gameCode) {
        this.teamID = teamID;
        this.teamName = teamName;
        this.creationDate = creationDate;
        this.gameCode = gameCode;
    }


    public int getTeamID() {
        return teamID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public String getGameCode() {
        return gameCode;
    }

    public void setGameCode(String gameCode) {
        this.gameCode = gameCode;
    }

    @Override
    public String toString() {
        return "Team{" + "teamID=" + teamID + ", teamName=" + teamName + ", creationDate=" + creationDate + ", gameCode=" + gameCode + '}';
    }
    
    
}

