package dayFourr;

public class Car {



        String brand;
        String model;
        int year;

        public Car() {
        }


        public Car(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
        }


        public void printDetails() {
            System.out.println("Brand: " + brand);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);

        }
    }

