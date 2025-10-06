    class Racer {
        String name;
        int lapsCompleted;
    
       
        public Racer(String name) {
            this.name = name;
            this.lapsCompleted = 0;
        }
    
        public void completeLap() {
            lapsCompleted++;
            System.out.println(name + " completed lap " + lapsCompleted + ".");
        }
    
       
        public void rest() {
            System.out.println(name + " is resting for 2 seconds after lap " + lapsCompleted + ".");
            try {
                Thread.sleep(2000);  
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public class car{
    
        public static void main(String[] args) {
        
            Racer[] racers = {
                new Racer("Car 1"),
                new Racer("Car 2"),
                new Racer("Car 3"),
                new Racer("Car 4")
            };
    
            int totalLaps = 5;
    
            for (int lap = 1; lap <= totalLaps; lap++) {
                System.out.println("\n--- Lap " + lap + " ---");
                for (Racer racer : racers) {
                    racer.completeLap();  
                    racer.rest(); 
                }
            }
        }
    }
    

