package oops.map.ipl_assignment;

import java.util.*;

public interface LeagueDoa {
    List<Players> getPlayersByTeam(List<Players> pList,long teamId);
    Map<Long, List<Players>> groupPlayersByTeam(List<Teams> tList, List<Players> pList);
    Map<String, Integer> totalRunsByTeam(List<Teams> tList, List<Players> pList);
    Players getTopScorer(List<Players> pList);
    String getWinningTeam(Map<String, Integer> totals);
}
