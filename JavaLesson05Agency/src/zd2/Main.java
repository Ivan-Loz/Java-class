package zd2;

public class Main {
    public static void main(String[] args) {
        Scary[] participants = {
                new Ghost("Петя"),
                new OfficePrinter(),
                new MissingFood("Эчпочмак"),
                new MissingFood("Манты")
        };

        for (Scary participant : participants) {
            runPerformance(participant);
        }

    }

    public static void runPerformance(Scary participant) {
        participant.scare();
    }
}
