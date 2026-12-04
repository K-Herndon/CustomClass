public class FantasyDodgeballTeamTester{
   public static void main(String[] args){
      FantasyDodgeballTeam testNoArgument = new FantasyDodgeballTeam();
      
      FantasyDodgeballTeam testFullArgument = new FantasyDodgeballTeam(new Player("coach", 8), 
                                                new Player("player1", 0), new Player("player2", 0), new Player("player3", 0),
                                                "team name", "owner name", 0, 0, 0);
      FantasyDodgeballTeam testPartialArgument = new FantasyDodgeballTeam(new Player("Grand Admiral Thrawn", 70), 
                                                                           new Player("Captain Palleon", 35), 
                                                                           new Player("Joruus C'baoth", 45), 
                                                                           new Player("Rukh", 30), 
                                                                           "Imperial Remnant (9ABY)");
      System.out.println(testNoArgument);
      System.out.println("\n\n" + testFullArgument);
      System.out.println("\n\n" + testPartialArgument);
     }
}