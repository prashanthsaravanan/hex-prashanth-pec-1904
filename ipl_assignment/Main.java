package oops.map.ipl_assignment;

import java.util.*;

public class Main {
    void main() {
        // 1. Create Repository object
        LeagueRepository repo = new LeagueRepository();

        // 2. Get all teams and players
        List<Teams> tList = repo.getAllTeams();
        List<Players> pList = repo.getAllPlayers();

        // 3. Create DAO implementation object
        LeagueDoa dao = new LeagueDaoImpl();


        // TASK 1: Map Team ID to Players
        Map<Long, List<Players>> playerMap =
                dao.groupPlayersByTeam(tList, pList);

        IO.println("TEAM ID TO PLAYERS");

        for (Long id : playerMap.keySet()) {
            IO.println("Team ID: " + id);

            for (Players p : playerMap.get(id)) {
                IO.println(p.getName());
            }
        }


        // TASK 2: Map Team Name to Total Runs
        Map<String, Integer> runsMap =
                dao.totalRunsByTeam(tList, pList);

        IO.println("\nTEAM NAME TO TOTAL RUNS");

        for (String name : runsMap.keySet()) {
            IO.println(name + " : " + runsMap.get(name));
        }


        // TASK 3: Print Top Scorer
        Players topScorer = dao.getTopScorer(pList);

        IO.println("\nTOP SCORER");
        IO.println(topScorer.getName() + " - " + topScorer.getRuns());


        // TASK 4: Print Team with Highest Total Runs
        String winner = dao.getWinningTeam(runsMap);

        IO.println("\nTEAM WITH HIGHEST TOTAL RUNS");
        IO.println(winner);


        // TASK 5: Print Teams Having No Players
        IO.println("\nTEAMS WITH NO PLAYERS");

        for (Long id : playerMap.keySet()) {

            if (playerMap.get(id).isEmpty()) {

                for (Teams t : tList) {
                    if (t.getId() == id) {
                        IO.println(t.getName());
                    }
                }
            }
        }
    }
}
