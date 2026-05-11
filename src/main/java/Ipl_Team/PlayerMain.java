package Ipl_Team;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class PlayerMain {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Player.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT PLAYERS
        Player p1 = new Player(1, "Virat", "RCB",
                "Batsman", 9000, 100, 5);

        Player p2 = new Player(2, "Bumrah", "MI",
                "Bowler", 500, 40, 250);

        Player p3 = new Player(3, "Dhoni", "CSK",
                "WicketKeeper", 7000, 150, 10);

        Player p4 = new Player(4, "Rohit", "MI",
                "Batsman", 8000, 120, 15);

        Player p5 = new Player(5, "Shami", "GT",
                "Bowler", 300, 20, 180);

        session.save(p1);
        session.save(p2);
        session.save(p3);
        session.save(p4);
        session.save(p5);

        System.out.println("Players Added");



        // 1. DISPLAY ALL PLAYERS
        List<Player> allPlayers =
                session.createQuery("from Player", Player.class).list();

        System.out.println("\nAll Players");

        for (Player p : allPlayers) {
            System.out.println(p);
        }



        // 2. DISPLAY ALL BATSMAN
        List<Player> batsmanList =
                session.createQuery(
                        "from Player where category='Batsman'",
                        Player.class).list();

        System.out.println("\nBatsman Players");

        for (Player p : batsmanList) {
            System.out.println(p);
        }



        // 3. DISPLAY ALL BOWLERS
        List<Player> bowlerList =
                session.createQuery(
                        "from Player where category='Bowler'",
                        Player.class).list();

        System.out.println("\nBowler Players");

        for (Player p : bowlerList) {
            System.out.println(p);
        }



        // 4. DISPLAY PLAYER BY ID
        Player playerById = session.get(Player.class, 1);

        System.out.println("\nPlayer By ID");
        System.out.println(playerById);



        // 5. DISPLAY PLAYERS BY TEAM
        List<Player> miPlayers =
                session.createQuery(
                        "from Player where teamName='MI'",
                        Player.class).list();

        System.out.println("\nMI Players");

        for (Player p : miPlayers) {
            System.out.println(p);
        }



        // 6. PLAYER WITH HIGHEST SCORE
        Player highScorePlayer =
                session.createQuery(
                        "from Player order by score desc",
                        Player.class)
                        .setMaxResults(1)
                        .uniqueResult();

        System.out.println("\nHighest Score Player");
        System.out.println(highScorePlayer);



        // 7. PLAYER WITH MAXIMUM WICKETS
        Player maxWicketPlayer =
                session.createQuery(
                        "from Player order by wickets desc",
                        Player.class)
                        .setMaxResults(1)
                        .uniqueResult();

        System.out.println("\nMaximum Wickets Player");
        System.out.println(maxWicketPlayer);



        // 8. TOP 5 PLAYERS BY SCORE
        List<Player> top5Players =
                session.createQuery(
                        "from Player order by score desc",
                        Player.class)
                        .setMaxResults(5)
                        .list();

        System.out.println("\nTop 5 Players");

        for (Player p : top5Players) {
            System.out.println(p);
        }



        // 9. UPDATE SCORE USING ID
        Player updateScorePlayer =
                session.get(Player.class, 1);

        updateScorePlayer.score = 10000;

        session.update(updateScorePlayer);

        System.out.println("\nPlayer Score Updated");



        // 10. UPDATE COMPLETE PLAYER DETAILS
        Player updatePlayer =
                session.get(Player.class, 2);

        updatePlayer.playerName = "Jasprit Bumrah";
        updatePlayer.teamName = "MI";
        updatePlayer.category = "Bowler";
        updatePlayer.score = 700;
        updatePlayer.catches = 50;
        updatePlayer.wickets = 300;

        session.update(updatePlayer);

        System.out.println("\nComplete Player Updated");



        // 11. DELETE PLAYER USING ID
        Player deletePlayer =
                session.get(Player.class, 5);

        session.delete(deletePlayer);

        System.out.println("\nPlayer Deleted");



        // 12. CREATE NEW PLAYER RECORD
        Player newPlayer =
                new Player(6, "Gill", "GT",
                        "Batsman", 6000, 60, 5);

        session.save(newPlayer);

        System.out.println("\nNew Player Added");



        // 13. SORT PLAYERS BY NAME ASC
        List<Player> sortByName =
                session.createQuery(
                        "from Player order by playerName asc",
                        Player.class).list();

        System.out.println("\nPlayers Sorted By Name");

        for (Player p : sortByName) {
            System.out.println(p);
        }



        // 14. SORT PLAYERS BY SCORE DESC
        List<Player> sortByScore =
                session.createQuery(
                        "from Player order by score desc",
                        Player.class).list();

        System.out.println("\nPlayers Sorted By Score");

        for (Player p : sortByScore) {
            System.out.println(p);
        }



        // 15. PLAYERS BY TEAM AND CATEGORY
        List<Player> teamAndCategory =
                session.createQuery(
                        "from Player where teamName='MI' and category='Batsman'",
                        Player.class).list();

        System.out.println("\nMI Batsman");

        for (Player p : teamAndCategory) {
            System.out.println(p);
        }



        tx.commit();

        session.close();

        factory.close();
    }
}