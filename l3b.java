import java.util.*;
interface ParkingCharge{
    public int charge();
    public void details();
}
class vehicleParking{
    int vehicleNum;
    String vehicleType;
    int parkingHours;
    public vehicleParking(int vehicleNum,String vehicleType,int parkingHours){
        this.vehicleNum=vehicleNum;
        this.vehicleType=vehicleType;
        this.parkingHours=parkingHours;
    }
}
class twoWheeler extends vehicleParking implements ParkingCharge{
    public twoWheeler(int vehicleNum,String vehicleType,int parkingHours){
        super(vehicleNum, vehicleType, parkingHours);
    }
    public int charge(){
        if(parkingHours<=2){
            return (parkingHours*20);
        }
        else{
            return (40+(10*(parkingHours-2)));
        }
    }
    public void details(){
        System.out.println("Vehicle Number:"+vehicleNum);
        System.out.println("Vehicle Type:"+vehicleType);
        System.out.println("Parking Hours:"+(parkingHours));
        System.out.println("Parking Charge:"+charge());
    }
}
class fourWheeler extends vehicleParking implements ParkingCharge{
    public fourWheeler(int vehicleNum,String vehicleType,int parkingHours)    {
        super(vehicleNum, vehicleType, parkingHours);
    }
    public void details(){
        System.out.println("Vehicle Number:"+vehicleNum);
        System.out.println("Vehicle Type:"+vehicleType);
        System.out.println("Parking Hours:"+parkingHours);
        System.out.println("Parking Charge:"+charge());
    }
    public int charge(){
        if(parkingHours<=2){
            return (parkingHours*50);
        }
        else{
            return (100+(30*(parkingHours-2)));
        }
    }
}
public class l3b{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Two Wheeler");
        System.out.println("Enter vehicle number:");
        int num1=sc.nextInt();
        System.out.println("Enter parking hours:");
        int hrs1=sc.nextInt();
        System.out.println("Four Wheeler");
        System.out.println("Enter vehicle number:");
        int num2=sc.nextInt();
        System.out.println("Enter parking hours:");
        int hrs2=sc.nextInt();
        ParkingCharge v1=new twoWheeler(num1,"Two Wheeler",hrs1);
        ParkingCharge v2=new fourWheeler(num2,"Four Wheeler",hrs2);
        v1.details();    
        v2.details();    
        System.out.println();
        System.out.println("Submitted by: Yash Chandra");
        System.out.println("USN: 1BM25CS318");
    }
}