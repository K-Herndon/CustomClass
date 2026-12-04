public class Player{
   private String playerName;
   private int playerLevel;
   
   public Player(){
      playerName = null;
      playerLevel = 0;
   }
   
   public Player(String playerName, int playerLevel){
      this.playerName = playerName;
      this.playerLevel = playerLevel;
   }
   public String toString()
    {
        return playerName + "\nLevel: " + playerLevel;
    }



}

