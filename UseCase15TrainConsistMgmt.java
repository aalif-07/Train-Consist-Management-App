import java.util.*;

public class UseCase15TrainConsistMgmt {

    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    static class GoodsBogie {
        String shape;   
        String cargo;   

        GoodsBogie(String shape) {
            this.shape = shape;
        }

        void assignCargo(String cargo) {
            if (shape.equalsIgnoreCase("Rectangular") &&
                cargo.equalsIgnoreCase("Petroleum")) {

                throw new CargoSafetyException(
                    "Unsafe Cargo! Petroleum cannot be loaded in Rectangular bogie"
                );
            }

            this.cargo = cargo;
        }

        @Override
        public String toString() {
            return shape + " -> " + (cargo == null ? "No Cargo" : cargo);
        }
    }

    public static void main(String[] args) {

        System.out.println("===============================================");
        System.out.println(" UC15 - Cargo Safety Validation ");
        System.out.println("===============================================\n");

        List<GoodsBogie> bogies = new ArrayList<>();

        bogies.add(new GoodsBogie("Cylindrical"));
        bogies.add(new GoodsBogie("Rectangular"));
        bogies.add(new GoodsBogie("Cylindrical"));

        for (int i = 0; i < bogies.size(); i++) {
            GoodsBogie b = bogies.get(i);

            try {
                if (i == 0) {
            
                    b.assignCargo("Petroleum");
                    System.out.println("Safe Assignment Done: " + b);
                } else if (i == 1) {
                    b.assignCargo("Petroleum");
                    System.out.println("Assigned: " + b);
                } else {
  
                    b.assignCargo("Food");
                    System.out.println("Safe Assignment Done: " + b);
                }

            } catch (CargoSafetyException e) {

                System.out.println("Exception Caught: " + e.getMessage());
            } finally {
   
                System.out.println("Validation Completed for Bogie\n");
            }
        }

        System.out.println("Final Bogie Status:");
        for (GoodsBogie b : bogies) {
            System.out.println(b);
        }
    }
}