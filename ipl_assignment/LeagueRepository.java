package oops.map.ipl_assignment;

import java.util.*;

public class LeagueRepository {

    Teams t1 = new Teams(1,"mumbai indians");
    Teams t2 = new Teams(2,"chennai super kings");
    Teams t3 = new Teams(3,"royal challengers banglore");
    Teams t4 = new Teams(4,"delhi capitals");

    Players p1 = new Players(1,"rohit sharma",420,t1);
    Players p2 = new Players(2,"surya kumar yadhav",310,t1);
    Players p3 = new Players(3,"ruturaj gaikwad",530,t2);
    Players p4 = new Players(4,"sanju samson",290,t2);
    Players p5 = new Players(5,"virat kholi",610,t3);
    Players p6 = new Players(6,"rajat patidar",180,t3);
    Players p7 = new Players(7,"will jacks",240,t1);

    List<Players> getAllPlayers(){
        return Arrays.asList(p1,p2,p3,p4,p5,p6,p7);
    }

    List<Teams> getAllTeams(){
        return Arrays.asList(t1,t2,t3,t3);
    }
}
