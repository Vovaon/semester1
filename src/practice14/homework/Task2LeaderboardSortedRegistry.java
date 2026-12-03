package practice14.homework;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

class LeaderboardRegistry {

    private final Map<String, Integer> playerScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.isBlank()) {
            throw new IllegalArgumentException("Нікнейм не може бути порожнім");
        }
        Integer oldScore = playerScores.get(nickname);
        if (oldScore != null) {
            rankedPlayers.remove(oldScore);
        }
        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }

    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }

    public void printTopPlayers(int limit) {
        int place = 1;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (place > limit) {
                break;
            }
            System.out.printf("    #%d | %-10s — %d балів%n", place, entry.getValue(), entry.getKey());
            place++;
        }
    }

    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return rankedPlayers.subMap(maxScore, true, minScore, true);
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }

    public Map.Entry<Integer, String> firstEntry() {
        return rankedPlayers.firstEntry();
    }

    public Map.Entry<Integer, String> lastEntry() {
        return rankedPlayers.lastEntry();
    }

    public String topPlayersAsString(int limit) {
        StringBuilder sb = new StringBuilder("[");
        int count = 0;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (count >= limit) {
                break;
            }
            if (count > 0) {
                sb.append(", ");
            }
            sb.append(entry.getValue()).append("=").append(entry.getKey());
            count++;
        }
        return sb.append("]").toString();
    }

    public void putIntoRankedPlayers(Integer score, String nickname) {
        rankedPlayers.put(score, nickname);
    }

    public int size() {
        return playerScores.size();
    }
}

public class Task2LeaderboardSortedRegistry {

    public static void main(String[] args) {
        System.out.println("=============== РЕЙТИНГОВА ТАБЛИЦЯ ГРАВЦІВ (HASHMAP + TREEMAP) ===============");

        LeaderboardRegistry registry = new LeaderboardRegistry();

        System.out.println("[1. РЕЄСТРАЦІЯ 6 ГРАВЦІВ ТА ОНОВЛЕННЯ РАХУНКУ]:");
        registry.registerOrUpdatePlayer("CyberWolf", 1450);
        registry.registerOrUpdatePlayer("NovaStar", 2100);
        registry.registerOrUpdatePlayer("ByteNinja", 1820);
        registry.registerOrUpdatePlayer("PixelQueen", 2480);
        registry.registerOrUpdatePlayer("ShadowFox", 1290);
        registry.registerOrUpdatePlayer("IronByte", 1960);
        System.out.println("  Додано 6 гравців у HashMap (O(1)) та TreeMap з reverseOrder (O(log n)).");

        int oldScore = registry.getScore("ByteNinja");
        registry.registerOrUpdatePlayer("ByteNinja", 2220);
        System.out.println("  ⬆️ Оновлено рахунок гравця 'ByteNinja': " + oldScore + " -> 2220 (старий ключ "
                + oldScore + " видалено з TreeMap)");

        System.out.println();
        System.out.println("[2. МИТТЄВИЙ ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (HASHMAP, O(1))]:");
        System.out.println("  Бали гравця 'NovaStar':    " + registry.getScore("NovaStar"));
        int ghost = registry.getScore("GhostPlayer");
        System.out.println("  Бали гравця 'GhostPlayer': " + ghost + (ghost == -1 ? " (гравця не знайдено)" : ""));

        System.out.println();
        System.out.println("[3. ВІДСОРТОВАНИЙ РЕЙТИНГ ТА НАВІГАЦІЯ (TREEMAP, O(log n))]:");
        System.out.println("  Повний рейтинг за спаданням (" + registry.size() + " гравців):");
        registry.printTopPlayers(registry.size());

        Map.Entry<Integer, String> first = registry.firstEntry();
        Map.Entry<Integer, String> last = registry.lastEntry();
        System.out.println("  🏆 Лідер турніру (firstEntry):   " + first.getValue() + " (" + first.getKey() + ")");
        System.out.println("  📉 Останнє місце (lastEntry):    " + last.getValue() + " (" + last.getKey() + ")");
        System.out.println("  🥇 ТОП-3 гравців:           " + registry.topPlayersAsString(3));

        Map<Integer, String> range = registry.getPlayersInScoreRange(2300, 1800);
        System.out.println("  📊 Діапазон балів [2300 .. 1800] (subMap): " + range + " (" + range.size() + " гравці)");

        System.out.println();
        System.out.println("[4. ПЕРЕВІРКА NULL-КЛЮЧА В TREEMAP ТА ЗАХИСНОЇ КОПІЇ]:");
        try {
            registry.putIntoRankedPlayers(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Спроба treeMap.put(null, \"Test\") перехоплена -> NullPointerException!");
        }

        System.out.println("  Спроба злому через getScoresSnapshot().put(\"HACKER\", 99999)...");
        registry.getScoresSnapshot().put("HACKER", 99999);
        System.out.println("  Чи з'явився 'HACKER' у реєстрі? getScore(\"HACKER\") = " + registry.getScore("HACKER")
                + " | Реальний розмір реєстру: " + registry.size() + " (Захисна копія працює!)");
        System.out.println("================================================================================");
    }
}
