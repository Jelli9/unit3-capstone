public class Sushi {
   //instance variable
   private int pieces;
   private String name;
   private boolean vegetarian;
   private double price;
   private Filling filling;
   //object counter
   private static int sushiCounter = 0;
  
   //constructors
   public Sushi() {
      this.pieces = 6;
      this.name = "Maki Roll";
      this.vegetarian = false;
      this.price = 10.0;
      this.filling = filling;
      
      sushiCounter++;
   }
   
   public Sushi(int pieces, String name, boolean vegetarian, double price, Filling filling) {
      this.pieces = pieces;
      this.name = name;
      this.vegetarian = vegetarian;
      this.price = price;
      this.filling = filling;
      
      sushiCounter++;
   }
   
   public Sushi(String name, double price, Filling filling) {
      this.pieces = 6;
      this.name = name;
      this.vegetarian = false;
      this.price = price;
      this.filling = filling;
      
      sushiCounter++;
   }
   
   //getters
   public int getPieces() {
      return pieces;
   }
   
   public String getName() {
      return name;
   }
   
   public boolean getVegetarian() {
      return vegetarian;
   }
    
   public double getPrice() {
      return price;
   }
   
   public Filling getFilling() {
      return filling;
   }
   
   //setters
   public void setPieces(int pieces) {
      this.pieces = pieces;
   }
   
   public void setName(String name) {
      this.name = name;
   }
   
   public void setVegetarian(boolean vegetarian) {
      this.vegetarian = vegetarian;
   }
   
   public void setPrice(double price) {
      this.price = price;
   }
   
   public void setFilling(Filling filling) {
      this.filling = filling;
   }
   
   //toString method
   public String toString() {
      return name + ": " + pieces + " pieces, vegetarian: " + vegetarian + ", " + filling + ", $" + price;
   }

}