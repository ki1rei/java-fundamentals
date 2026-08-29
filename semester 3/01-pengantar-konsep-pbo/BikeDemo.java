public class BikeDemo{
    public static void main(String[] args){
        Bike mountainBike1 = new Bike();
        Bike mountainBike2 = new Bike();
        RoadBike roadBike1 = new RoadBike();

        mountainBike1.setBrand("Trek");
        mountainBike1.speedAcceleration(10);
        mountainBike1.gearChanges(2);
        mountainBike1.speedDeceleration(3);
        mountainBike1.checkSpeed();
        mountainBike1.printInfo();

        System.out.println();

        mountainBike2.setBrand("Giant");
        mountainBike2.speedAcceleration(20);
        mountainBike2.gearChanges(3);
        mountainBike2.speedDeceleration(5);
        mountainBike2.checkSpeed();
        mountainBike2.printInfo();

        System.out.println();

        roadBike1.setBrand("Specialized");
        roadBike1.setTireWidth(25);
        roadBike1.speedAcceleration(15);
        roadBike1.gearChanges(4);
        roadBike1.speedDeceleration(4);
        roadBike1.checkSpeed();
        roadBike1.printInfo();

        System.out.println();

        Bike bmxBike = new Bike();
        bmxBike.setBrand("Polygon");
        bmxBike.speedAcceleration(10);
        bmxBike.gearChanges(2);
        bmxBike.speedDeceleration(2);
        bmxBike.checkSpeed();
        bmxBike.printInfo();
    }
}

