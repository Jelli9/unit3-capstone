public class SushiTester {
   public static void main(String[] args){
      Filling shrimp = new Filling("Shrimp");
      Filling crab = new Filling("Crab");
      Sushi baseRoll = new Sushi();
      Sushi allConstructor = new Sushi(8, "Shrimp Tempura Roll", false, 16.50, shrimp);
      Sushi partialConstructor = new Sushi("California Roll", 13.00, crab);
      
      System.out.println(baseRoll.toString());
      System.out.println(allConstructor.toString());
      System.out.println(partialConstructor.toString());
      
      System.out.println(allConstructor.getPieces());
      System.out.println(allConstructor.getName());
      System.out.println(allConstructor.getVegetarian());
      System.out.println(allConstructor.getPrice());
      System.out.println(allConstructor.getFilling());
      
      baseRoll.setName("Spider Roll");
      baseRoll.setPieces(8);
      baseRoll.setVegetarian(false);
      baseRoll.setPrice(18.50);
      baseRoll.setFilling(crab);
      
      System.out.println(baseRoll.toString());
      sushiCounter;    
      
      
   }
} 