public class IMSARaceTester {
   public static void main(String[] args) {
   
      IMSARace r1 = new IMSARace("WeatherTech Championship", 54, true, 600.57);
      System.out.println(r1);
      
       IMSARace r2 = new IMSARace();
      System.out.println(r2);

      IMSARace r3 = new IMSARace("Mobil 1 Twelve Hours of Sebring", 44);
      System.out.println(r3);

   }
}
/* constructors
   public void IMSARace() {
   }
   
   public void IMSARace(String raceName, int amountOfTeams, boolean finished, double raceTime) {
   }
   
   public void IMSARace(String raceName, int amountOfTeams) {
   }
*/
