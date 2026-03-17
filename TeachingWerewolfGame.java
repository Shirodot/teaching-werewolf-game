import java.util.Scanner;
import java.util.Random;

public class TeachingWerewolfGame { // 順手幫您修正了類別名稱的拼字

    static class Player {

        private int id;
        private String name; 
        private String role; 
        private String camp; // 【升級】新增陣營屬性 (Good, Bad, Neutral)
        private boolean alive;

        // 【升級】建構子新增 camp 參數
        public Player(int id, String role, String camp) { 
            this.id = id;
            this.role = role;
            this.camp = camp;
            this.alive = true;
        }

        public int getID() { return id; }
        public String getRole() { return role; }
        public String getCamp() { return camp; } // 【升級】取得陣營
        public boolean isAlive() { return alive; }
        public void kill() { alive = false; }

        public String getPublicInfo() { 
            if (alive) {
                return "Player" + id + " [Alive]";
            } else {
                return "Player" + id + " [Dead]";
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== Advanced Werewolf Game (Assignment 2) ===");
        System.out.println("Enter number of players (minimum 5): ");
        
        int n = sc.nextInt();
        sc.nextLine();

        while (n < 5) {
            System.out.println("Invalid number. Need at least 5 players.");
            n = sc.nextInt();
            sc.nextLine();
        }

        Player[] players = new Player[n];
        
        // 【升級】可設定的角色數量 (Configurable role counts)
        System.out.println("Enter number of Werewolves (1-" + (n-3) + "): ");
        int numWolves = sc.nextInt();
        while (numWolves < 1 || numWolves > n-3) {
            System.out.println("Invalid. Enter 1 to " + (n-3) + ": ");
            numWolves = sc.nextInt();
        }
        
        System.out.println("Enter number of Seers (0-" + (n - numWolves - 2) + "): ");
        int numSeers = sc.nextInt();
        while (numSeers < 0 || numSeers > n - numWolves - 2) {
            System.out.println("Invalid. Enter 0 to " + (n - numWolves - 2) + ": ");
            numSeers = sc.nextInt();
        }
        
        System.out.println("Enter number of Jesters (0-" + (n - numWolves - numSeers - 1) + "): ");
        int numJesters = sc.nextInt();
        while (numJesters < 0 || numJesters > n - numWolves - numSeers - 1) {
            System.out.println("Invalid. Enter 0 to " + (n - numWolves - numSeers - 1) + ": ");
            numJesters = sc.nextInt();
        }
        
        int numVillagers = n - numWolves - numSeers - numJesters;
        
        // 準備角色陣列來進行洗牌分配
        String[] roles = new String[n];
        int currentIndex = 0;
        
        for(int i = 0; i < numWolves; i++) roles[currentIndex++] = "Werewolf";
        for(int i = 0; i < numSeers; i++) roles[currentIndex++] = "Seer";
        for(int i = 0; i < numJesters; i++) roles[currentIndex++] = "Jester";
        while(currentIndex < n) roles[currentIndex++] = "Villager";

        // 簡單的陣列洗牌演算法
        for (int i = 0; i < n; i++) {
            int swapIdx = rand.nextInt(n);
            String temp = roles[i];
            roles[i] = roles[swapIdx];
            roles[swapIdx] = temp;
        }

        // 【升級】依據角色分配陣營 (Good / Bad / Neutral)
        for (int i = 0; i < n; i++) {
            String camp;
            if (roles[i].equals("Werewolf")) camp = "Bad";
            else if (roles[i].equals("Jester")) camp = "Neutral";
            else camp = "Good"; // Seer 和 Villager 都是好人

            players[i] = new Player(i + 1, roles[i], camp);
        }
        
        System.out.println("\nRole assignment start");
        for (int i = 0; i < n; i++) {
            System.out.println("Player " + (i + 1) + " Please Enter.");
            sc.nextLine();

            System.out.println("Your role is: " + players[i].getRole() + " (Camp: " + players[i].getCamp() + ")");
            System.out.println("#Please memorize your role.");
            sc.nextLine();

            for (int line = 0; line < 30; line++) System.out.println(); // 清空畫面
        }

        boolean gameOver = false;
        int round = 1;

        while (!gameOver) {

            System.out.println("========== Round " + round + " ==========");
            System.out.println("\nNight falls...");

            // --- 狼人階段 (保留您原本的邏輯) ---
            int[] aliveWereWolves = findAliveRoles(players, "Werewolf");
            
            if (aliveWereWolves.length > 0) {
                System.out.println("Werewolves, It's your turn. Here are the alive players: ");
                printAlivePlayer(players);
                
                // 收集所有狼人的投票
                int[] wolfVotes = new int[n];
                for (int wolfIdx : aliveWereWolves) {
                    System.out.println("Werewolf Player " + (wolfIdx + 1) + ", choose ONE player to kill:");
                    while (true) {
                        if (sc.hasNextInt()) {
                            int targetId = sc.nextInt();
                            if (isValidTarget(targetId, players, players[wolfIdx].getID())) {
                                wolfVotes[targetId - 1]++;
                                break;
                            } else {
                                System.out.println("Invalid target. Choose again:");
                            }
                        } else {
                            sc.next();
                        }
                    }
                }
                
                // 找出最高票的目標
                int maxWolfVotes = 0;
                for (int v : wolfVotes) maxWolfVotes = Math.max(maxWolfVotes, v);
                
                int[] killCandidates = new int[n];
                int killCount = 0;
                for (int i = 0; i < n; i++) {
                    if (wolfVotes[i] == maxWolfVotes) killCandidates[killCount++] = i;
                }
                
                int target = killCandidates[rand.nextInt(killCount)];
                players[target].kill();
                System.out.println("Werewolves killed Player " + (target + 1) + ".");
            } else {
                System.out.println("No werewolf alive. Skipping wolf phase.");
            }

            // --- 【升級】預言家階段 (Night Abilities) ---
            int[] aliveSeers = findAliveRoles(players, "Seer");
            if (aliveSeers.length > 0) {
                int aliveSeer = aliveSeers[0]; // 取第一個預言家
                System.out.println("\nSeer, It's your turn. Here are the alive players: ");
                printAlivePlayer(players);
                
                while (true) {
                    System.out.println("Choose ONE player to inspect:");
                    if (sc.hasNextInt()) {
                        int targetId = sc.nextInt();
                        if (isValidTarget(targetId, players, players[aliveSeer].getID())) {
                            System.out.println(">>> Result: Player " + targetId + " is in the [" + players[targetId - 1].getCamp() + "] camp.");
                            break;
                        } else {
                            System.out.println("Invalid target.");
                        }
                    } else { sc.next(); }
                }
            } else {
                System.out.println("Seer is dead. Skipping seer phase.");
            }

            // --- 白天與投票階段 ---
            System.out.println("\nDay breaks. Voting time.");
            
            // 每次死人後都要先檢查一次勝負
            if (checkWinCondition(players, n)) break;

            printAlivePlayer(players);
            
            // 收集所有存活玩家的投票
            int[] votes = new int[n];
            for (int i = 0; i < n; i++) {
                if (players[i].isAlive()) {
                    System.out.println("Player " + (i+1) + ", choose ONE player to vote out:");
                    while (true) {
                        if (sc.hasNextInt()) {
                            int voteId = sc.nextInt();
                            if (voteId >= 1 && voteId <= n && players[voteId - 1].isAlive()) {
                                votes[voteId - 1]++;
                                break;
                            } else {
                                System.out.println("Invalid target. Choose again:");
                            }
                        } else {
                            sc.next();
                        }
                    }
                }
            }
            
            // 找出最高票數
            int maxVotes = 0;
            for (int v : votes) maxVotes = Math.max(maxVotes, v);
            
            // 收集最高票的玩家
            int[] candidates = new int[n];
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (votes[i] == maxVotes) candidates[count++] = i;
            }
            
            // 如果有多人同票，隨機選一個
            int votedOut = candidates[rand.nextInt(count)];
            
            players[votedOut].kill();
            System.out.println("Player " + (votedOut + 1) + " was voted out with " + maxVotes + " votes.");
            
            // 【升級】小丑特殊獲勝條件 (Neutral Camp)
            if (players[votedOut].getRole().equals("Jester")) {
                System.out.println("\n*** JESTER WINS! The Neutral camp tricked the village! ***");
                gameOver = true;
                break;
            }

            // 白天投票完再次檢查勝負
            if (checkWinCondition(players, n)) {
                gameOver = true;
            }

            round++;
        }
    }

    // --- 【升級】通用的尋找所有存活角色方法 ---
    public static int[] findAliveRoles(Player[] players, String targetRole) {
        int count = 0;
        for (int i = 0; i < players.length; i++) {
            if (players[i].isAlive() && players[i].getRole().equals(targetRole)) {
                count++;
            }
        }
        int[] indices = new int[count];
        int idx = 0;
        for (int i = 0; i < players.length; i++) {
            if (players[i].isAlive() && players[i].getRole().equals(targetRole)) {
                indices[idx++] = i;
            }
        }
        return indices;
    }

    public static void printAlivePlayer(Player[] players) {
        for (int i = 0; i < players.length; i++) {
            if (players[i].isAlive()) {
                System.out.println(players[i].getPublicInfo()); 
            }
        }
    }

    public static boolean isValidTarget(int targetId, Player[] players, int selfId) {
        if (targetId >= 1 && targetId <= players.length) {
            return players[targetId - 1].isAlive() && targetId != selfId;
        }
        return false;
    }

    // --- 【升級】抽出勝負判定邏輯，讓主迴圈更乾淨 ---
    public static boolean checkWinCondition(Player[] players, int n) {
        int badCount = 0;
        int goodCount = 0;
        for (int i = 0; i < n; i++) {
            if (players[i].isAlive()) {
                if (players[i].getCamp().equals("Bad")) badCount++;
                else if (players[i].getCamp().equals("Good")) goodCount++;
            }
        }

        if (badCount == 0) {
            System.out.println("\n*** VILLAGERS WIN! All werewolves are dead. ***");
            return true;
        } else if (badCount >= goodCount) {
            System.out.println("\n*** WEREWOLVES WIN! They overrun the village. ***");
            return true;
        }
        return false;
    }
}