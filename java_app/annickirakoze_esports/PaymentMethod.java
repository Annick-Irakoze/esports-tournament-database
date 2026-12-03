/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package annickirakoze_esports;

/**
 *
 * @author User
 */
public class PaymentMethod {
    private int paymentCode;
    private String paymentDesc;
    private String paymentDetails;
    private double paidAmount;

    public PaymentMethod() {
    }

    public PaymentMethod(int paymentCode, String paymentDesc, String paymentDetails, double paidAmount) {
        this.paymentCode = paymentCode;
        this.paymentDesc = paymentDesc;
        this.paymentDetails = paymentDetails;
        this.paidAmount = paidAmount;
    }

    public int getPaymentCode() {
        return paymentCode;
    }

    public void setPaymentCode(int paymentCode) {
        this.paymentCode = paymentCode;
    }

    public String getPaymentDesc() {
        return paymentDesc;
    }

    public void setPaymentDesc(String paymentDesc) {
        this.paymentDesc = paymentDesc;
    }

    public String getPaymentDetails() {
        return paymentDetails;
    }

    public void setPaymentDetails(String paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    @Override
    public String toString() {
        return "PaymentMethod{" + "paymentCode=" + paymentCode + ", paymentDesc=" + paymentDesc + ", paymentDetails=" + paymentDetails + ", paidAmount=" + paidAmount + '}';
    }
    
    
}
