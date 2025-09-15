package service;

import Config.DataBaseConfig;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class BookMyMovieSys {
    Scanner sc=new Scanner(System.in);
            public void displayMovies(){
                try{
                    Connection con = DataBaseConfig.getConnection();
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("select * from movies");
                    System.out.println("----------AVAILABLE MOVIES----------");
                    while(rs.next()){
                        System.out.println(rs.getInt("movie_id")+"."+
                                rs.getString("title")
                        +"("+rs.getString("genre")+")"
                        );
                    }
                } catch(Exception e){
                    e.printStackTrace();
                }

            }

            public void displayTheaters(String city){
                try{
                    Connection con=DataBaseConfig.getConnection();
                    PreparedStatement stmt=con.prepareStatement("Select * from theaters where city = ?");
                    stmt.setString(1,city);
                    ResultSet rs = stmt.executeQuery();
                    System.out.println("Theaters iN :"+city+";");
                    while(rs.next()){
                        System.out.println(rs.getInt("theater_id")+". "+rs.getString("name"));
                    }

                } catch(SQLException e){
                    e.printStackTrace();;
                }
            }

            public void displauShows(int moveId,int theaterId){
                try{
                    Connection con=DataBaseConfig.getConnection();
                    PreparedStatement stmt = con.prepareStatement("select * from shows where movie_id= ? AND theater_id=?");
                    stmt.setInt(1,moveId);
                    stmt.setInt(2,theaterId);
                    ResultSet rs = stmt.executeQuery();
                    System.out.println("Available Shows");
                    while(rs.next()){
                        System.out.println(rs.getInt("show_id")+"."+rs.getString("timing")
                        +"- Seats Available "+rs.getString("available_seat"));
                    }


                } catch(SQLException e){
                    e.printStackTrace();
                }
            }


            public void bookticket(int userId, int showId, List<String> selectedSeats) {
                try {
                    Connection con = DataBaseConfig.getConnection();
                    con.setAutoCommit(false);

                    boolean alreadybookedSeat=false;
                    for(String seat:selectedSeats){
                        PreparedStatement stmt = con.prepareStatement("select * from seat where seat_number =? and show_id=?");
                   stmt.setString(1,seat);
                   stmt.setInt(2,showId);
                  ResultSet rs= stmt.executeQuery();
                  if(rs.next() &&  rs.getBoolean("is_booked")){
                      alreadybookedSeat=true;
                      System.out.println("seat"+seat+"is alreday Booked.Choose another Seat");
                  }
                    }
                    if(alreadybookedSeat){
                        System.out.println("Bookings Failed . some seats are already Booked");
                        con.rollback();
                        return;
                    }
                    for(String seat:selectedSeats){

                        PreparedStatement stmt = con.prepareStatement("update seat set is_booked=TRUE where seat_number =? AND show_id=?");
                        stmt.setString(1,seat);
                        stmt.setInt(2,showId);
                        stmt.executeUpdate();

                    }
                    double tp=selectedSeats.size()*200.00;
                    PreparedStatement stmt = con.prepareStatement("insert into bookings (user_id,show_id,seats_booked,total_price) values(?,?,?,?)");
                       stmt.setInt(1,userId);
                       stmt.setInt(2,showId);
                       stmt.setString(3,String.join(",",selectedSeats));
                       stmt.setDouble(4,tp);
                       stmt.executeUpdate();
                       con.commit();
                    System.out.println("Booking  Sucessfull"+selectedSeats+"| Total Prices :"+tp);


                } catch(SQLException e){
                    e.printStackTrace();
                }
            }
}
