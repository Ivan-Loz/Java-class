public class TeamCalculation {
public static void main(String[] args) {
 int students = 23;
 int teamSize = 4;
 int fullTeams = students / teamSize;
 int remainingStudents = students % teamSize;
 double averagePerTeam = (double) students / 6;

 System.out.println("Полных команд: " + fullTeams);
 System.out.println("Осталось студентов: " + remainingStudents);
 System.out.println("Среднее для 6 команд: " + averagePerTeam);
}
}