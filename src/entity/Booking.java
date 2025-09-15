package entity;

import java.util.List;

public class Booking {
    int bookingId;
    int userId;
    int showId;
    List<String> seatBooked;
    double total_price;

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public List<String> getSeatBooked() {
        return seatBooked;
    }

    public void setSeatBooked(List<String> seatBooked) {
        this.seatBooked = seatBooked;
    }

    public double getTotal_price() {
        return total_price;
    }

    public void setTotal_price(double total_price) {
        this.total_price = total_price;
    }

    public Booking(int bookingId, int userId, int showId, List<String> seatBooked, double total_price) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.showId = showId;
        this.seatBooked = seatBooked;
        this.total_price = total_price;
    }
}
