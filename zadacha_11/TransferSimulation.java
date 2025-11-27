package zadacha_11;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TransferSimulation {

    public static void main(String[] args) throws InterruptedException {
        List<FootballPlayer> players = List.of(
                new FootballPlayer("Лионель Месси", 50),
                new FootballPlayer("Криштиану Роналду", 45),
                new FootballPlayer("Килиан Мбаппе", 180),
                new FootballPlayer("Эрлинг Холанн", 170),
                new FootballPlayer("Винисиус Жуниор", 120),
                new FootballPlayer("Кевин Де Брёйне", 80),
                new FootballPlayer("Мохаммед Салах", 90),
                new FootballPlayer("Роберт Левандовски", 60),
                new FootballPlayer("Неймар", 70),
                new FootballPlayer("Харри Кейн", 100)
        );

        TransferMarket market = new TransferMarket(players);

        List<FootballClub> clubs = List.of(
                new FootballClub("Реал Мадрид", 300, market),
                new FootballClub("Барселона", 200, market),
                new FootballClub("Манчестер Сити", 400, market),
                new FootballClub("ПСЖ", 250, market),
                new FootballClub("Бавария", 180, market),
                new FootballClub("Челси", 150, market)
        );

        ExecutorService executor = Executors.newFixedThreadPool(clubs.size());

        System.out.println("---  Трансферный рынок открыт!  ---\n");

        for (FootballClub club : clubs) {
            executor.submit(club);
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("\n---  Трансферный рынок закрыт! Итоги:  ---");
        for (FootballClub club : clubs) {
            System.out.println("\n-----------------");
            System.out.println("Клуб: " + club.getName());
            System.out.println("Оставшийся бюджет: " + club.getBudget());
            System.out.println("Приобретенные игроки:");
            System.out.println(club.getSquadAsString());
            System.out.println("-----------------");
        }
    }
}