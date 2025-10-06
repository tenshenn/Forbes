package com.example.forbes.model;

public class Billionaire {
    private String name;
    private String wealth;
    private int flagResId;
    private String bioUrl; // ссылка на биографию

    public Billionaire(String name, String wealth, int flagResId, String bioUrl) {
        this.name = name;
        this.wealth = wealth;
        this.flagResId = flagResId;
        this.bioUrl = bioUrl;
    }

    public String getName() { return name; }
    public String getWealth() { return wealth; }
    public int getFlagResId() { return flagResId; }
    public String getBioUrl() { return bioUrl; }
}

