package zadacha_11;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FootballClub implements Runnable {
    private final String name;
    private int budget;
    private final TransferMarket market;
    private final List<FootballPlayer> squad = new ArrayList<>();

    public FootballClub(String name, int budget, TransferMarket market) {
        this.name = name;
        this.budget = budget;
        this.market = market;
    }

    @Override
    public void run() {
        System.out.printf("Клуб '%s' выходит на трансферный рынок с бюджетом %d\n", name, budget);

        while (market.attemptToBuyPlayer(this)) {
            try {
                Thread.sleep((long) (Math.random() * 150));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Поток для клуба '" + name + "' был прерван.");
                break;
            }
        }
        System.out.printf("Клуб '%s' завершил трансферную кампанию.\n", name);
    }

    public String getName() { return name; }
    public int getBudget() { return budget; }
    public void decreaseBudget(int amount) { this.budget -= amount; }
    public void addPlayer(FootballPlayer player) { this.squad.add(player); }

    public String getSquadAsString() {
        if (squad.isEmpty()) {
            return "  - Никого не купил";
        }
        return squad.stream()
                .map(p -> String.format("  - %s (%d)", p.getName(), p.getPrice()))
                .collect(Collectors.joining("\n"));
    }
}