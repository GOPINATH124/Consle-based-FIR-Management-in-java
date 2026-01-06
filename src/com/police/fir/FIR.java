package com.police.fir;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * FIR (First Information Report) Model Class
 */
public class FIR {
    private int firId;
    private String firNumber;
    private String complainantName;
    private String complainantContact;
    private String complainantAddress;
    private String accusedName;
    private String accusedAddress;
    private String crimeType;
    private String crimeDescription;
    private String crimeLocation;
    private LocalDateTime crimeDate;
    private LocalDateTime registeredDate;
    private String investigatingOfficer;
    private String policeStation;
    private String status;

    // DateTimeFormatter for display
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Constructors
    public FIR() {
        this.status = "Registered";
        this.registeredDate = LocalDateTime.now();
    }

    public FIR(String firNumber, String complainantName, String complainantContact, 
               String complainantAddress, String accusedName, String accusedAddress,
               String crimeType, String crimeDescription, String crimeLocation,
               LocalDateTime crimeDate, String investigatingOfficer, String policeStation) {
        this();
        this.firNumber = firNumber;
        this.complainantName = complainantName;
        this.complainantContact = complainantContact;
        this.complainantAddress = complainantAddress;
        this.accusedName = accusedName;
        this.accusedAddress = accusedAddress;
        this.crimeType = crimeType;
        this.crimeDescription = crimeDescription;
        this.crimeLocation = crimeLocation;
        this.crimeDate = crimeDate;
        this.investigatingOfficer = investigatingOfficer;
        this.policeStation = policeStation;
    }

    // Getters and Setters
    public int getFirId() { return firId; }
    public void setFirId(int firId) { this.firId = firId; }

    public String getFirNumber() { return firNumber; }
    public void setFirNumber(String firNumber) { this.firNumber = firNumber; }

    public String getComplainantName() { return complainantName; }
    public void setComplainantName(String complainantName) { this.complainantName = complainantName; }

    public String getComplainantContact() { return complainantContact; }
    public void setComplainantContact(String complainantContact) { this.complainantContact = complainantContact; }

    public String getComplainantAddress() { return complainantAddress; }
    public void setComplainantAddress(String complainantAddress) { this.complainantAddress = complainantAddress; }

    public String getAccusedName() { return accusedName; }
    public void setAccusedName(String accusedName) { this.accusedName = accusedName; }

    public String getAccusedAddress() { return accusedAddress; }
    public void setAccusedAddress(String accusedAddress) { this.accusedAddress = accusedAddress; }

    public String getCrimeType() { return crimeType; }
    public void setCrimeType(String crimeType) { this.crimeType = crimeType; }

    public String getCrimeDescription() { return crimeDescription; }
    public void setCrimeDescription(String crimeDescription) { this.crimeDescription = crimeDescription; }

    public String getCrimeLocation() { return crimeLocation; }
    public void setCrimeLocation(String crimeLocation) { this.crimeLocation = crimeLocation; }

    public LocalDateTime getCrimeDate() { return crimeDate; }
    public void setCrimeDate(LocalDateTime crimeDate) { this.crimeDate = crimeDate; }

    public LocalDateTime getRegisteredDate() { return registeredDate; }
    public void setRegisteredDate(LocalDateTime registeredDate) { this.registeredDate = registeredDate; }

    public String getInvestigatingOfficer() { return investigatingOfficer; }
    public void setInvestigatingOfficer(String investigatingOfficer) { this.investigatingOfficer = investigatingOfficer; }

    public String getPoliceStation() { return policeStation; }
    public void setPoliceStation(String policeStation) { this.policeStation = policeStation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "\n" + "=".repeat(80) + "\n" +
               "FIR NUMBER: " + firNumber + "\n" +
               "=".repeat(80) + "\n" +
               "Status: " + status + "\n" +
               "Registered Date: " + (registeredDate != null ? registeredDate.format(formatter) : "N/A") + "\n\n" +
               "COMPLAINANT DETAILS:\n" +
               "-".repeat(80) + "\n" +
               "Name: " + complainantName + "\n" +
               "Contact: " + complainantContact + "\n" +
               "Address: " + complainantAddress + "\n\n" +
               "ACCUSED DETAILS:\n" +
               "-".repeat(80) + "\n" +
               "Name: " + (accusedName != null ? accusedName : "Unknown") + "\n" +
               "Address: " + (accusedAddress != null ? accusedAddress : "Unknown") + "\n\n" +
               "CRIME DETAILS:\n" +
               "-".repeat(80) + "\n" +
               "Type: " + crimeType + "\n" +
               "Description: " + crimeDescription + "\n" +
               "Location: " + crimeLocation + "\n" +
               "Date & Time: " + (crimeDate != null ? crimeDate.format(formatter) : "N/A") + "\n\n" +
               "INVESTIGATION DETAILS:\n" +
               "-".repeat(80) + "\n" +
               "Investigating Officer: " + (investigatingOfficer != null ? investigatingOfficer : "Not Assigned") + "\n" +
               "Police Station: " + policeStation + "\n" +
               "=".repeat(80);
    }
}
