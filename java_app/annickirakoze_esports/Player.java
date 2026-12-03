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
public class Player {
    private int playerID;
    private String firstName;
    private String lastName;
    private java.sql.Date dateOfBirth;
    private String country;
    private String email;
    private String password;
    private Integer paymentCode; // Nullable foreign key

    public Player() {
    }

    public Player(int playerID, String firstName, String lastName, Date dateOfBirth, String country, String email, String password, Integer paymentCode) {
        this.playerID = playerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.country = country;
        this.email = email;
        this.password = password;
        this.paymentCode = paymentCode;
    }

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getPaymentCode() {
        return paymentCode;
    }

    public void setPaymentCode(Integer paymentCode) {
        this.paymentCode = paymentCode;
    }

    @Override
    public String toString() {
        return "Player{" + "playerID=" + playerID + ", firstName=" + firstName + ", lastName=" + lastName + ", dateOfBirth=" + dateOfBirth + ", country=" + country + ", email=" + email + ", password=" + password + ", paymentCode=" + paymentCode + '}';
    }
    
}

