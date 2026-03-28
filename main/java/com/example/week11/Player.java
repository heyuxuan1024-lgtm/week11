package com.example.week11;

public class Player implements SoccerEntity {
    private String name;
    private int age;
    private String country;
    private String position;
    private String team;
    private int number;

    public Player(String name, int age, String country, String position, String team, int number) {
        this.name = name;
        this.age = age;
        this.country = country;
        this.position = position;
        this.team = team;
        this.number = number;
    }

    @Override
    public String getId() {
        return name;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }
}