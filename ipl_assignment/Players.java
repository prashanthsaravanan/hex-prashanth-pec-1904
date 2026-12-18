package oops.map.ipl_assignment;

public class Players {
    private long id;
    private String name;
    private long runs;
    private Teams team;

    public Players() {
    }

    public Players(long id, String name, long runs, Teams team) {
        this.id = id;
        this.name = name;
        this.runs = runs;
        this.team = team;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getRuns() {
        return runs;
    }

    public void setRuns(long runs) {
        this.runs = runs;
    }

    public Teams getTeam() {
        return team;
    }

    public void setTeam(Teams team) {
        this.team = team;
    }

    @Override
    public String toString() {
        return "Players{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", runs=" + runs +
                ", team=" + team +
                '}';
    }
}
