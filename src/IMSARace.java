public class IMSARace {
   private String raceName;
   private int amountOfTeams;
   private boolean finished;
   private double raceTime;
   private Team team;
   private static int objectcount = 0;
   
   //constructors
   public void IMSARace() {
      this.raceName = "Motul Petit Le Mans";
      this.amountOfTeams = 54;
      this.finished = true;
      this.raceTime = 609.56;
      objectcount++;
   }
   
   public void IMSARace(String raceName, int amountOfTeams, boolean finished, double raceTime) {
      this.raceName = raceName;
      this.amountOfTeams = amountOfTeams;
      this.finished = finished;
      this.raceTime = raceTime;
      objectcount++;
   }
   
   public void IMSARace(String raceName, int amountOfTeams) {
      this.raceName = raceName;
      this.amountOfTeams = amountOfTeams;
      objectcount++;
   }
   
   //setters
   public void setraceName(String raceName) {
      this.raceName = raceName;
   }
     public void setamountOfTeams(int amountOfTeams) {
      this.amountOfTeams =amountOfTeams;
   }
     public void setfinished(boolean finished) {
      this.finished =finished;
   }
     public void setraceTime(double raceTime) {
      this.raceTime =raceTime;
   }
   
   //getters
   public String getraceName() {
      return raceName;
   }
     public int getamountOfTeams() {
      return amountOfTeams;
   }
     public boolean getfinished() {
      return finished;
   }
     public double getraceTime() {
      return raceTime;
   }
   
   //other methods
   public String toString() { 
      return(raceName + " " + amountOfTeams + " " + finished + " " + raceTime);
   }
   public static int getobjectcount() {
      return objectcount;
   }

}