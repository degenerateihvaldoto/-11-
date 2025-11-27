package zadacha_11;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TransferMarket {
    private final List<FootballPlayer> availablePlayers;
    private final Lock lock = new ReentrantLock();

    public TransferMarket(List<FootballPlayer> players) {
        this.availablePlayers = new ArrayList<>(players);
    }

    public boolean attemptToBuyPlayer(FootballClub club) {
        lock.lock();
        try {
            for (int i = 0; i < availablePlayers.size(); i++) {
                FootballPlayer player = availablePlayers.get(i);
                if (club.getBudget() >= player.getPrice()) {
                    club.decreaseBudget(player.getPrice());
                    club.addPlayer(player);
                    availablePlayers.remove(i);

                    System.out.printf(" Трансфер: '%s' купил игрока '%s' за %d. Бюджет клуба: %d\n",
                            club.getName(), player.getName(), player.getPrice(), club.getBudget());

                    return true;
                }
            }
        } finally {
            lock.unlock();
        }
        return false;
    }
}