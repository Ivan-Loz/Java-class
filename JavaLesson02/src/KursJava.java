public class KursJava {
    public static void main(String[] args) {
        //Блок переменных

        //Стринг для названия курса
        String NameK = "Java";

        //Инт studentCount написан для количество студентов
        int StudentCount = 18;

        //Инт MeetingDuration нужен для времени одной встречи в минутах
        int MeetingDuration = 150;

        //Инт CountMeetings нужен для количество встреч
        int CountMeetings = 4;

        //Булл FormatOnline нужен для указания формата
        boolean FormatOnline = true;

        //Константа инт MinutesAHour нужен для указания сколько в часе минут
        final int MinutesAHour = 60;

        //Инт MeetingDurationInMinutes нужен для подсчёта времени за все встречи в минутах
        int MeetingDurationInMinutes = CountMeetings * MeetingDuration;

        //Дабл MeetingDurationInHour нужен для подсчёта времени за все встречи в часах
        double MeetingDurationInHour = (double) MeetingDurationInMinutes / MinutesAHour;

        //Вывод количества встречь и из суммарного времени
        System.out.println("Для "+CountMeetings + " встреч - "+ MeetingDurationInMinutes + " минут" );
        System.out.println("Для "+CountMeetings + " встреч - "+ MeetingDurationInHour + " часах");

        //Изменение переменных для другого подсчёта
        CountMeetings--;
        MeetingDurationInMinutes = CountMeetings * MeetingDuration;
        MeetingDurationInHour = (double) MeetingDurationInMinutes / MinutesAHour;

        //Вывод количества встречь и из суммарного времени
        System.out.println("Для "+CountMeetings + " встреч - "+ MeetingDurationInMinutes + " минут" );
        System.out.println("Для "+CountMeetings + " встреч - "+ MeetingDurationInHour + " часах");

    }
}
