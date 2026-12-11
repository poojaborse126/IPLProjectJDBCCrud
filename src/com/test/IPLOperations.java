package com.test;


import java.sql.*;
import java.util.Scanner;

public class IPLOperations {

    static Scanner sc = new Scanner(System.in);

    static Connection con = DBConnection.getConnection();

    // Common Display Method
    public static void display(ResultSet rs) throws Exception {

        boolean found = false;

        while(rs.next()) {

            found = true;

            System.out.println("--------------------");
            System.out.println("Player ID: " + rs.getInt("pid"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Team: " + rs.getString("team_name"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Score: " + rs.getInt("score"));
            System.out.println("Catches: " + rs.getInt("catches"));
            System.out.println("Wickets: " + rs.getInt("wickets"));
        }

        if(!found) {
            System.out.println("Record Not Found!");
        }
    }

    // 1. Display All Players
    public static void displayAll() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player");

        display(rs);
    }

    // 2. Display Batsman
    public static void displayBatsman() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player WHERE category='Batsman'");

        display(rs);
    }

    // 3. Display Bowler
    public static void displayBowler() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player WHERE category='Bowler'");

        display(rs);
    }

    // 4. Search Player By ID
    public static void searchById() throws Exception {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM Player WHERE pid=?");

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        display(rs);
    }

    // 5. Search Players By Team
    public static void searchByTeam() throws Exception {

        System.out.print("Enter Team Name: ");
        String team = sc.next();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM Player WHERE team_name=?");

        ps.setString(1, team);

        ResultSet rs = ps.executeQuery();

        display(rs);
    }

    // 6. Highest Score
    public static void highestScore() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player WHERE score=(SELECT MAX(score) FROM Player)");

        display(rs);
    }

    // 7. Maximum Wickets
    public static void maximumWickets() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player WHERE wickets=(SELECT MAX(wickets) FROM Player)");

        display(rs);
    }

    // 8. Top 5 Players
    public static void topFive() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player ORDER BY score DESC LIMIT 5");

        display(rs);
    }

    // 9. Update Score
    public static void updateScore() throws Exception {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Score: ");
        int score = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE Player SET score=? WHERE pid=?");

        ps.setInt(1, score);
        ps.setInt(2, id);

        int i = ps.executeUpdate();

        System.out.println(i + " Record Updated");
    }

    // 10. Update Complete Player Details
    public static void updatePlayer() throws Exception {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Team: ");
        String team = sc.next();

        System.out.print("Enter Category: ");
        String category = sc.next();

        System.out.print("Enter Score: ");
        int score = sc.nextInt();

        System.out.print("Enter Catches: ");
        int catches = sc.nextInt();

        System.out.print("Enter Wickets: ");
        int wickets = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE Player SET name=?,team_name=?,category=?,score=?,catches=?,wickets=? WHERE pid=?");

        ps.setString(1, name);
        ps.setString(2, team);
        ps.setString(3, category);
        ps.setInt(4, score);
        ps.setInt(5, catches);
        ps.setInt(6, wickets);
        ps.setInt(7, id);

        int i = ps.executeUpdate();

        System.out.println(i + " Record Updated");
    }

    // 11. Delete Player
    public static void deletePlayer() throws Exception {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM Player WHERE pid=?");

        ps.setInt(1, id);

        int i = ps.executeUpdate();

        System.out.println(i + " Record Deleted");
    }

    // 12. Insert New Player
    public static void insertPlayer() throws Exception {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Team: ");
        String team = sc.next();

        System.out.print("Enter Category: ");
        String category = sc.next();

        System.out.print("Enter Score: ");
        int score = sc.nextInt();

        System.out.print("Enter Catches: ");
        int catches = sc.nextInt();

        System.out.print("Enter Wickets: ");
        int wickets = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO Player VALUES(?,?,?,?,?,?,?)");

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, team);
        ps.setString(4, category);
        ps.setInt(5, score);
        ps.setInt(6, catches);
        ps.setInt(7, wickets);

        int i = ps.executeUpdate();

        System.out.println(i + " Record Inserted");
    }

    // 13. Sort By Name
    public static void sortByName() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player ORDER BY name ASC");

        display(rs);
    }

    // 14. Sort By Score
    public static void sortByScore() throws Exception {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM Player ORDER BY score DESC");

        display(rs);
    }

    // 15. Search By Team And Category
    public static void searchTeamCategory() throws Exception {

        System.out.print("Enter Team Name: ");
        String team = sc.next();

        System.out.print("Enter Category: ");
        String category = sc.next();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM Player WHERE team_name=? AND category=?");

        ps.setString(1, team);
        ps.setString(2, category);

        ResultSet rs = ps.executeQuery();

        display(rs);
    }
}
