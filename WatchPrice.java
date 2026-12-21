class Watch{
    private String Brand;
    private String Model;
    public int Batterycapacity;
    public  int price;
     
    Watch(String Brand,String Model,int Batterycapacity,int price){
        this.Brand=Brand;
        this.Model=Model;
        this.Batterycapacity=Batterycapacity;
        this.price=price;
    }
     
    void display(){
        System.out.println("Brand:"+Brand);
        System.out.println("Model:"+Model);
        System.out.println("Battery Capacity: "+Batterycapacity);
        System.out.println("Price: "+price);
    }
    
}
    
    public class WatchPrice {
        public static void main(String[] args){
            Watch w1=new Watch("boat", "xyyz", 500, 2000);
            Watch w2=new Watch("apple", "ultra", 700, 75000);
            Watch w3=new Watch("samsung", "galaxy", 600, 10000);

            Watch[] Watches={w1,w2,w3};
            Watch max=Watches[0];
            for(int i=1;i<Watches.length;i++){
                if(Watches[i].price>max.price){
                    max=Watches[i];
                }
            }
            System.out.println("highest price:");
            max.display();
            System.out.println();

            Watch maxbattery=Watches[0];
            for(int j=1;j<Watches.length;j++){
                if(Watches[j].Batterycapacity>maxbattery.Batterycapacity){
                    maxbattery=Watches[j];
                }
            }
            System.out.println("highest battery capacity:");
            maxbattery.display();
        }

    }                                                                                                                                                                                                                                                     
