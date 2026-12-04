public class FantasyDodgeballTeam {
   //instance variables
   private String ownerName;
   private Player coach;
   private Player player1;
   private Player player2;
   private Player player3;
   private String teamName;
   private int teamPoints;
   private int teamRank;
   //static double totalMoneyPot;
   //static int totalTeams;
   private double teamWinnings;
   
   // constructors
   public FantasyDodgeballTeam(){
      teamName = "Grande Arm" + "\u00E9" + "e";
      ownerName = "French Empire";
      coach = new Player("Napoleon Bonaparte", 10);
      player1 = new Player("Joachim Murat", 7);
      player2 = new Player("Michel Ney", 8);
      player3 = new Player("André Masséna", 7);
      teamPoints = 420;
      teamRank = 3;
      teamWinnings = 67;
   }
   
   // creating a team before selecting players or coach
   public FantasyDodgeballTeam(String teamName, String ownerName){
      this.teamName = teamName;
      this.ownerName = ownerName;
   }
   
      public FantasyDodgeballTeam(Player coach, Player player1, Player player2, Player player3, 
                                 String teamName, String ownerName, int teamPoints, int teamRank, double teamWinnings){
      
      this.coach = coach;
      this.player1 = player1;
      this.player2 = player2;
      this.player3 = player3;
      this.teamName = teamName;
      this.ownerName = ownerName;
      this.teamPoints = teamPoints;
      this.teamWinnings = teamWinnings;
      this.teamRank = teamRank;
      }
      
      public FantasyDodgeballTeam(Player coach, Player player1, Player player2, Player player3, String teamName){
         this.coach = coach;
         this.player1 = player1;
         this.player2 = player2;
         this.player3 = player3;
         this.teamName = teamName;
         teamPoints = 420;
         teamRank = 3;
         teamWinnings = 67;
      }
      
      
   //methods
   public int rankTeam(int teamPoints){
   // will rank teams based on their points
      return 0;
   }
   public int getTeamPoints(){
   // will get the teamPoints variable
      return teamPoints;
   }
   public int addPoints(int addedPoints){
      teamPoints += addedPoints;
      return teamPoints;
   }
   public static int removePoints(){
   System.out.print("test");
   // will remove points to a team's teamPoints variable
      return 0;
   }
   public double rewardCash(){
   // will calculate how many winnings each team earns from the prize pool
   // teamWinnings = (totalMoneyPot * (1.5 - 1) * (Math.pow(1.5, (totalTeams - teamRank))))/(Math.pow(1.5, totalTeams) - 1);
      return 0;
   }
   public String toString()
    {
        return "Team Name: " + teamName + "\nOwner: " + ownerName + "\n\nTeam Coach: " + coach + 
                            "\n\nPlayer 1: " + player1 + "\n\nPlayer 2: " + player2 + "\n\nPlayer 3: " + player3;
    }
}