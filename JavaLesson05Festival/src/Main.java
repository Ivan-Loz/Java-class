public class Main {
 public static void main(String[] args) {
 Scary[] mobs = {
 new AlarmClock("Будильник"),
 new Ghost("Петя")
 };
     runFestival(mobs);
     Scary[] mobs1 = {
       new Vampire("Гоша"),
             new Vampire("Дима")
     };
     runParad(mobs1);
 }
    public static void runFestival(Scary[] participants){
        for (Scary mobs : participants) {
            mobs.perform("Фестиваль");
        }
    }
    public static void runParad(Scary[] participants){
        for (Scary mobs : participants) {
            mobs.perform("Воздушный парад");
        }
    }
}
