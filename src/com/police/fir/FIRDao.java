package com.police.fir;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

/**
 * FIR Data Access Object - Handles all MongoDB operations for FIR
 */
public class FIRDao {
    private MongoDatabase database;
    private MongoCollection<Document> firCollection;

    public FIRDao() {
        this.database = DatabaseConnection.getDatabase();
        this.firCollection = database.getCollection("fir");
    }

    /**
     * Register a new FIR
     */
    public boolean registerFIR(FIR fir) {
        try {
            Document doc = new Document("firNumber", fir.getFirNumber())
                    .append("complainantName", fir.getComplainantName())
                    .append("complainantContact", fir.getComplainantContact())
                    .append("complainantAddress", fir.getComplainantAddress())
                    .append("accusedName", fir.getAccusedName())
                    .append("accusedAddress", fir.getAccusedAddress())
                    .append("crimeType", fir.getCrimeType())
                    .append("crimeDescription", fir.getCrimeDescription())
                    .append("crimeLocation", fir.getCrimeLocation())
                    .append("crimeDate", localDateTimeToDate(fir.getCrimeDate()))
                    .append("registeredDate", localDateTimeToDate(fir.getRegisteredDate()))
                    .append("investigatingOfficer", fir.getInvestigatingOfficer())
                    .append("policeStation", fir.getPoliceStation())
                    .append("status", fir.getStatus())
                    .append("createdAt", new Date())
                    .append("updatedAt", new Date());
            
            firCollection.insertOne(doc);
            return true;
        } catch (Exception e) {
            System.err.println("Error registering FIR: " + e.getMessage());
            return false;
        }
    }

    /**
     * Search FIR by FIR number
     */
    public FIR searchByFIRNumber(String firNumber) {
        try {
            Document doc = firCollection.find(Filters.eq("firNumber", firNumber)).first();
            if (doc != null) {
                return documentToFIR(doc);
            }
        } catch (Exception e) {
            System.err.println("Error searching FIR: " + e.getMessage());
        }
        return null;
    }

    /**
     * Search FIRs by complainant name
     */
    public List<FIR> searchByComplainantName(String name) {
        List<FIR> firs = new ArrayList<>();
        try {
            Pattern pattern = Pattern.compile(name, Pattern.CASE_INSENSITIVE);
            Bson filter = Filters.regex("complainantName", pattern);
            
            for (Document doc : firCollection.find(filter)) {
                firs.add(documentToFIR(doc));
            }
        } catch (Exception e) {
            System.err.println("Error searching FIRs: " + e.getMessage());
        }
        return firs;
    }

    /**
     * Get all FIRs
     */
    public List<FIR> getAllFIRs() {
        List<FIR> firs = new ArrayList<>();
        try {
            for (Document doc : firCollection.find().sort(new Document("registeredDate", -1))) {
                firs.add(documentToFIR(doc));
            }
        } catch (Exception e) {
            System.err.println("Error retrieving FIRs: " + e.getMessage());
        }
        return firs;
    }

    /**
     * Update FIR status
     */
    public boolean updateStatus(String firNumber, String newStatus) {
        try {
            Bson filter = Filters.eq("firNumber", firNumber);
            Bson update = Updates.combine(
                Updates.set("status", newStatus),
                Updates.set("updatedAt", new Date())
            );
            
            return firCollection.updateOne(filter, update).getModifiedCount() > 0;
        } catch (Exception e) {
            System.err.println("Error updating FIR status: " + e.getMessage());
            return false;
        }
    }

    /**
     * Update investigating officer
     */
    public boolean updateInvestigatingOfficer(String firNumber, String officerName) {
        try {
            Bson filter = Filters.eq("firNumber", firNumber);
            Bson update = Updates.combine(
                Updates.set("investigatingOfficer", officerName),
                Updates.set("updatedAt", new Date())
            );
            
            return firCollection.updateOne(filter, update).getModifiedCount() > 0;
        } catch (Exception e) {
            System.err.println("Error updating investigating officer: " + e.getMessage());
            return false;
        }
    }

    /**
     * Delete FIR
     */
    public boolean deleteFIR(String firNumber) {
        try {
            Bson filter = Filters.eq("firNumber", firNumber);
            return firCollection.deleteOne(filter).getDeletedCount() > 0;
        } catch (Exception e) {
            System.err.println("Error deleting FIR: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get FIRs by status
     */
    public List<FIR> getFIRsByStatus(String status) {
        List<FIR> firs = new ArrayList<>();
        try {
            Bson filter = Filters.eq("status", status);
            for (Document doc : firCollection.find(filter).sort(new Document("registeredDate", -1))) {
                firs.add(documentToFIR(doc));
            }
        } catch (Exception e) {
            System.err.println("Error retrieving FIRs by status: " + e.getMessage());
        }
        return firs;
    }

    /**
     * Convert MongoDB Document to FIR object
     */
    private FIR documentToFIR(Document doc) {
        FIR fir = new FIR();
        fir.setFirNumber(doc.getString("firNumber"));
        fir.setComplainantName(doc.getString("complainantName"));
        fir.setComplainantContact(doc.getString("complainantContact"));
        fir.setComplainantAddress(doc.getString("complainantAddress"));
        fir.setAccusedName(doc.getString("accusedName"));
        fir.setAccusedAddress(doc.getString("accusedAddress"));
        fir.setCrimeType(doc.getString("crimeType"));
        fir.setCrimeDescription(doc.getString("crimeDescription"));
        fir.setCrimeLocation(doc.getString("crimeLocation"));
        
        Date crimeDate = doc.getDate("crimeDate");
        if (crimeDate != null) {
            fir.setCrimeDate(dateToLocalDateTime(crimeDate));
        }
        
        Date registeredDate = doc.getDate("registeredDate");
        if (registeredDate != null) {
            fir.setRegisteredDate(dateToLocalDateTime(registeredDate));
        }
        
        fir.setInvestigatingOfficer(doc.getString("investigatingOfficer"));
        fir.setPoliceStation(doc.getString("policeStation"));
        fir.setStatus(doc.getString("status"));
        
        return fir;
    }
    
    /**
     * Convert LocalDateTime to Date for MongoDB
     */
    private Date localDateTimeToDate(LocalDateTime localDateTime) {
        if (localDateTime == null) return null;
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }
    
    /**
     * Convert Date from MongoDB to LocalDateTime
     */
    private LocalDateTime dateToLocalDateTime(Date date) {
        if (date == null) return null;
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }
}
