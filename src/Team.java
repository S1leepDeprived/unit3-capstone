public class Team {
   private String name;
   private String brand;
   
   public void Team(String name, String brand) {
      this.name = name;
      this.brand = brand;
   }
   public void Team() {
      this.name = "AO Racing";
      this.brand = "dinosaur";
   }
   
   public String toString () {
      return(name + " " + brand);
   }
}