package oops.map.ipl_assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class LeagueDaoImpl implements LeagueDoa{
    @Override
    public List<Players> getPlayersByTeam(List<Players> pList, long teamId) {
        List<Players> filteredList = new ArrayList<>();
        for(Players p : pList){
            if(p.getTeam().getId() == teamId)
                filteredList.add(p);
        }
        return filteredList;
    }

    @Override
    public Map<Long, List<Players>> groupPlayersByTeam(List<Teams> tList, List<Players> pList) {
        Map<Long, List<Players>> map = new HashMap<>();
        for(Teams t : tList){
            map.put(t.getId(),getPlayersByTeam(pList,t.getId()));
        }
        return map;
    }

    @Override
    public Map<String, Integer> totalRunsByTeam(List<Teams> tList, List<Players> pList) {
        Map<String, Integer> map = new HashMap<>();
        for(Teams t : tList){
            int sum = 0;
            for(Players p : pList){
                if(p.getTeam().getId() == t.getId()) sum += (int)p.getRuns();
            }
            map.put(t.getName(),sum);
        }
        return map;
    }

    @Override
    public Players getTopScorer(List<Players> pList) {
        Players max = pList.get(0);
        for(Players p : pList){
            if(p.getRuns() > max.getRuns()){
                max = p;
            }
        }
        return max;
    }

    @Override
    public String getWinningTeam(Map<String, Integer> totals) {
        String winner = null;
        int maxRuns = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : totals.entrySet()) {

            if (entry.getValue() > maxRuns) {
                maxRuns = entry.getValue();
                winner = entry.getKey();
            }
        }

        return winner;
    }
}
