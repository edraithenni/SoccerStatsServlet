package DTO;

import java.io.Serializable;

public class SearchState implements Serializable {
    private String team;
    private String start;
    private String end;

    public SearchState() {}

    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }
    public String getStart() { return start; }
    public void setStart(String start) { this.start = start; }
    public String getEnd() { return end; }
    public void setEnd(String end) { this.end = end; }

    public boolean isComplete() {
        return team != null && !team.isBlank()
                && start != null && !start.isBlank()
                && end != null && !end.isBlank();
    }
}