import java.util.*;
abstract class EnergySource{
    int SourceID;
    String SourceName;
    double EnergyGenerated;
    public EnergySource(int sid,String sn,double eg){
        this.SourceID=sid;
        this.SourceName=sn;
        this.EnergyGenerated=eg;
    }
    abstract void Efficiency();
    public void details(){
        System.out.println("Source ID:"+SourceID);
        System.out.println("Source Name:"+SourceName);
        System.out.println("Energy Generated:"+EnergyGenerated+" kWh");
    }
}
class SolarEnergy extends EnergySource{
    public SolarEnergy(int sid,String sn,double eg){
        super(sid, sn, eg);
    }
    @Override
    void Efficiency(){
        double eff=(EnergyGenerated/5000)*100;
        System.out.println("Efficiency: "+eff+"%");
    }
}
class WindEnergy extends EnergySource{
    public WindEnergy(int sid,String sn,double eg){
        super(sid,sn,eg);
    }
    @Override
    void Efficiency(){
        double eff=(EnergyGenerated/8000)*100;
        System.out.println("Efficiency: "+eff+"%");
    }
}
public class l3a{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Solar Energy");
        System.out.println("Enter Source ID:");
        int sid1=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Source Name:");
        String sn1=sc.nextLine();
        System.out.println("Enter Energy Generated (kWh):");
        double eg1=sc.nextDouble();
        System.out.println("Wind Energy");
        System.out.println("Enter Source ID:");
        int sid2=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Source Name:");
        String sn2=sc.nextLine();
        System.out.println("Enter Energy Generated (kWh):");
        double eg2=sc.nextDouble();
        EnergySource e1=new SolarEnergy(sid1,sn1,eg1);
        EnergySource e2=new WindEnergy(sid2,sn2,eg2);
        e1.details();
        e1.Efficiency();    
        e2.details();
        e2.Efficiency();    
        System.out.println();
        System.out.println("Submitted by: Yash Chandra");
        System.out.println("USN: 1BM25CS318");
    }
}