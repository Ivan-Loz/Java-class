package zd2;



public class MissingFood implements Scary {
   private String missingFood;
    MissingFood(String missingFood){
        this.missingFood = missingFood;
    }
    @Override
    public void scare() {
        System.out.println("Холодильник: Кто-то доел "+missingFood +"!");
    }
}