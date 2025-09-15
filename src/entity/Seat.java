package entity;

public class Seat {
    int seatid;
    int showid;
    String seatNumber;
    boolean iS_booked;

    public int getSeatid() {
        return seatid;
    }

    public void setSeatid(int seatid) {
        this.seatid = seatid;
    }

    public int getShowid() {
        return showid;
    }

    public void setShowid(int showid) {
        this.showid = showid;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isiS_booked() {
        return iS_booked;
    }

    public void setiS_booked(boolean iS_booked) {
        this.iS_booked = iS_booked;
    }

    public Seat(int seatid, int showid, String seatNumber, boolean iS_booked) {
        this.seatid = seatid;
        this.showid = showid;
        this.seatNumber = seatNumber;
        this.iS_booked = iS_booked;
    }
}
