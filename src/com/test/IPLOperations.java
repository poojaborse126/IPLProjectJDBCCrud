
package com.test;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class IPLOperations {

    static Scanner sc;

    // Common Display Method
    public static void displayPlayer(Player p) {

        System.out.println("--------------------");
        System.out.println("Player ID: " + p.getPid());
        System.out.println("Name: " + p.getName());
        System.out.println("Team: " + p.getTeam_name());
        System.out.println("Category: " + p.getCategory());
        System.out.println("Score: " + p.getScore());
        System.out.println("Catches: " + p.getCatches());
        System.out.println("Wickets: " + p.getWickets());
    }

    // Common List Display Method
    public static void displayPlayers(List<Player> players) {

        if (players.isEmpty()) {
            System.out.println("Record Not Found!");
            return;
        }

        for (Player p : players) {
            displayPlayer(p);
        }
    }

    // 1. Display All Players
    public static void displayAll() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player", Player.class).list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 2. Display Batsman
    public static void displayBatsman() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player where category = :category",
                    Player.class)
                    .setParameter("category", "Batsman")
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 3. Display Bowler
    public static void displayBowler() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player where category = :category",
                    Player.class)
                    .setParameter("category", "Bowler")
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 4. Search Player By ID
    public static void searchById() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            System.out.print("Enter Player ID: ");
            int id = sc.nextInt();

            Player p = session.get(Player.class, id);

            if (p == null) {
                System.out.println("Record Not Found!");
            } else {
                displayPlayer(p);
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 5. Search Players By Team
    public static void searchByTeam() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            System.out.print("Enter Team Name: ");
            String team = sc.next();

            List<Player> players = session.createQuery(
                    "from Player where team_name = :team",
                    Player.class)
                    .setParameter("team", team)
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 6. Highest Score
    public static void highestScore() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player where score = "
                    + "(select max(score) from Player)",
                    Player.class)
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 7. Maximum Wickets
    public static void maximumWickets() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player where wickets = "
                    + "(select max(wickets) from Player)",
                    Player.class)
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 8. Top 5 Players
    public static void topFive() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player order by score DESC",
                    Player.class)
                    .setMaxResults(5)
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 9. Update Score
    public static void updateScore() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            System.out.print("Enter Player ID: ");
            int id = sc.nextInt();

            Player p = session.get(Player.class, id);

            if (p == null) {
                System.out.println("Record Not Found!");
                return;
            }

            transaction = session.beginTransaction();

            System.out.print("Enter New Score: ");
            int score = sc.nextInt();

            p.setScore(score);

            transaction.commit();

            System.out.println("Record Updated Successfully!");

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 10. Update Complete Player Details
    public static void updatePlayer() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            System.out.print("Enter Player ID: ");
            int id = sc.nextInt();

            Player p = session.get(Player.class, id);

            if (p == null) {
                System.out.println("Record Not Found!");
                return;
            }

            transaction = session.beginTransaction();

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Team: ");
            String team = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Score: ");
            int score = sc.nextInt();

            System.out.print("Enter Catches: ");
            int catches = sc.nextInt();

            System.out.print("Enter Wickets: ");
            int wickets = sc.nextInt();

            p.setName(name);
            p.setTeam_name(team);
            p.setCategory(category);
            p.setScore(score);
            p.setCatches(catches);
            p.setWickets(wickets);

            transaction.commit();

            System.out.println("Player Details Updated Successfully!");

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 11. Delete Player
    public static void deletePlayer() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            System.out.print("Enter Player ID: ");
            int id = sc.nextInt();

            Player p = session.get(Player.class, id);

            if (p == null) {
                System.out.println("Record Not Found!");
                return;
            }

            transaction = session.beginTransaction();

            session.delete(p);

            transaction.commit();

            System.out.println("Player Deleted Successfully!");

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 12. Insert New Player
    public static void insertPlayer() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            sc.nextLine(); 
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Team: ");
            String team = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Score: ");
            int score = sc.nextInt();

            System.out.print("Enter Catches: ");
            int catches = sc.nextInt();

            System.out.print("Enter Wickets: ");
            int wickets = sc.nextInt();

            Player p = new Player(
                    name, team, category,
                    score, catches, wickets);

            session.save(p);

            transaction.commit();

            System.out.println("Player Inserted Successfully!");
            System.out.println("Generated Player ID: " + p.getPid());

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 13. Sort By Name
    public static void sortByName() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player order by name ASC",
                    Player.class)
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 14. Sort By Score
    public static void sortByScore() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            List<Player> players = session.createQuery(
                    "from Player order by score DESC",
                    Player.class)
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }

    // 15. Search By Team And Category
    public static void searchTeamCategory() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            System.out.print("Enter Team Name: ");
            String team = sc.next();

            System.out.print("Enter Category: ");
            String category = sc.next();

            List<Player> players = session.createQuery(
                    "from Player where team_name = :team "
                    + "and category = :category",
                    Player.class)
                    .setParameter("team", team)
                    .setParameter("category", category)
                    .list();

            displayPlayers(players);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            session.close();
        }
    }
}
