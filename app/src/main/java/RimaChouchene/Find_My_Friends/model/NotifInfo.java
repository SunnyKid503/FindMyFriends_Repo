package RimaChouchene.Find_My_Friends.model;

import java.time.LocalDateTime;

public class NotifInfo {
    private int id;
    private String userPhoneNumber;
    private double longitude, latitude;
    private LocalDateTime receptionDate;

    public NotifInfo() {
    }

    public NotifInfo(int id, double latitude, double longitude, String userPhoneNumber, LocalDateTime receptionDate) {
        this.id = id;
        this.longitude = longitude;
        this.latitude = latitude;
        this.userPhoneNumber = userPhoneNumber;
        this.receptionDate = receptionDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public String getUserPhoneNumber() {
        return userPhoneNumber;
    }

    public void setUserPhoneNumber(String userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }

    public LocalDateTime getReceptionDate() {
        return receptionDate;
    }

    public void setReceptionDate(LocalDateTime receptionDate) {
        this.receptionDate = receptionDate;
    }
}
