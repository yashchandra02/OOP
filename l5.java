import java.util.*;
class InvalidSeatNumber extends Exception{
    public InvalidSeatNumber(String msg){
        super(msg);
    }
}
class SeatAlreadyBookedException extends Exception{
    public SeatAlreadyBookedException(String msg){
        super(msg);
    }
}
class Reservation{
    boolean[] seatNum=new boolean[100];    
    public void SeatBook(int x) throws InvalidSeatNumber,SeatAlreadyBookedException{
        if(x<1 || x>100){
            throw new InvalidSeatNumber("Seat numbers only from 1 to 100");
        }
        else if(seatNum[(x-1)]==true){
            throw new SeatAlreadyBookedException("Seat is already booked");
        }
        else{
            seatNum[(x-1)]=true;
            System.out.println("Seat Booked");
        }
    }
}
public class l5{
    public static void main(String[] args) {
        Reservation r=new Reservation();
        Scanner sc=new Scanner(System.in);    
        String choice;
        do{
            System.out.println("Press y to Book the seat\nPress x to exit");
            choice=sc.nextLine().trim().toLowerCase();
            if(choice.equals("y")){
                try{
                    System.out.println("Enter the seat number to book");
                    int seatnum=sc.nextInt();      
                    sc.nextLine();                 
                    r.SeatBook(seatnum);
                }
                catch(InvalidSeatNumber e){
                    System.out.println("Cant't Book:"+e.getMessage());
                }
                catch(SeatAlreadyBookedException e){
                    System.out.println("Can't Book:"+e.getMessage());
                }
                catch(InputMismatchException e){
                    System.out.println("Can't Book: enter a number");
                    sc.nextLine();                
                }
                finally{
                    System.out.println("Transaction completed");
                }
            }
            else if(!choice.equals("x")){
                System.out.println("Invalid Option");
            }
        }while(!choice.equals("x"));

        System.out.println();
        System.out.println("Submitted by: Yash Chandra");
        System.out.println("USN: 1BM25CS318");
    }
}