package Ipl_Team;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Player {

    @Id
    int pid;
    String playerName;
    String teamName;
    String category;
    int score;
    int catches;
    int wickets;

    public Player() {
    }

    public Player(int pid, String playerName, String teamName,
                  String category, int score,
                  int catches, int wickets) {

        this.pid = pid;
        this.playerName = playerName;
        this.teamName = teamName;
        this.category = category;
        this.score = score;
        this.catches = catches;
        this.wickets = wickets;
    }

    @Override
    public String toString() {
        return pid + " " + playerName + " " + teamName + " "
                + category + " " + score + " "
                + catches + " " + wickets;
    }
}
