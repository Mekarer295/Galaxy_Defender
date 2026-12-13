package com.dor.galaxy_defender.model;



import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class User {
    private String email;
    private String password;
    private String userId;
    private String username;
    private int coins;
    private int highScore;
    private String equippedShipId;
    private int unlockedWorld;
    private List<String> ownedShips;
    private List<String> friendsList;
    private List<String> achievements;
    private Map<String, Integer> stageHighScores;
    private Map<String, Integer> upgrades; // לדוגמה: "weaponPower": 1, "fireRate": 1, "shield": 0

    // בנאי ריק חובה עבור Firebase
    public User() {}

    public User(String userId, String username,String password,String email) {
        this.password=password;
        this.userId = userId;
        this.username = username;
        this.coins = 500; // מטבעות התחלה
        this.highScore = 0;
        this.equippedShipId = "ship_basic";
        this.unlockedWorld = 1;

        this.ownedShips = new ArrayList<>();
        this.ownedShips.add("ship_basic");

        this.friendsList = new ArrayList<>();
        this.achievements = new ArrayList<>();
        this.stageHighScores = new HashMap<>();

        this.upgrades = new HashMap<>();
        this.upgrades.put("weaponPower", 1);
        this.upgrades.put("fireRate", 1);
        this.upgrades.put("shield", 0);
    }

    // Getters & Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public int getCoins() { return coins; }
    public void setCoins(int coins) { this.coins = coins; }

    public int getHighScore() { return highScore; }
    public void setHighScore(int highScore) { this.highScore = highScore; }

    public String getEquippedShipId() { return equippedShipId; }
    public void setEquippedShipId(String equippedShipId) { this.equippedShipId = equippedShipId; }

    public int getUnlockedWorld() { return unlockedWorld; }
    public void setUnlockedWorld(int unlockedWorld) { this.unlockedWorld = unlockedWorld; }

    public List<String> getOwnedShips() { return ownedShips; }
    public void setOwnedShips(List<String> ownedShips) { this.ownedShips = ownedShips; }

    public List<String> getFriendsList() { return friendsList; }
    public void setFriendsList(List<String> friendsList) { this.friendsList = friendsList; }

    public List<String> getAchievements() { return achievements; }
    public void setAchievements(List<String> achievements) { this.achievements = achievements; }

    public Map<String, Integer> getStageHighScores() { return stageHighScores; }
    public void setStageHighScores(Map<String, Integer> stageHighScores) { this.stageHighScores = stageHighScores; }

    public Map<String, Integer> getUpgrades() { return upgrades; }
    public void setUpgrades(Map<String, Integer> upgrades) { this.upgrades = upgrades; }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", coins=" + coins +
                ", highScore=" + highScore +
                ", equippedShipId='" + equippedShipId + '\'' +
                ", unlockedWorld=" + unlockedWorld +
                ", ownedShips=" + ownedShips +
                ", friendsList=" + friendsList +
                ", achievements=" + achievements +
                ", stageHighScores=" + stageHighScores +
                ", upgrades=" + upgrades +
                '}';
    }
}