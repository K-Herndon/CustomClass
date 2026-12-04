public class TeamCreator
{
   public static void main(String[] args){
      FantasyDodgeballTeam noArgument = new FantasyDodgeballTeam();
      System.out.println(noArgument.getTeamPoints());
      System.out.println(noArgument.addPoints(15));
      
      FantasyDodgeballTeam testArgument = new FantasyDodgeballTeam(new Player("fdgae", 8), 
                                                new Player("fgeg", 7), new Player("fgeg", 7), new Player("fgeg", 7),
                                                "reG", 8, 8, 8.7);
      
      System.out.println(noArgument);
     }



}