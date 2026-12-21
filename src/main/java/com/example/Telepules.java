/*
 * File: Telepules.java
 * Author: Márton Róbert Hetény
 * Copyright: 2026, Márton Róbert Hetény
 * Group: II-E
 * Date: 2026-12-21
 * Github: https://github.com/MRHETENY/latogatni
 * Licenc: MIT
 */

package com.example;

public class Telepules {
    private String nev;
    private String megye;
    private double terulet;
    private int nepesseg;

    public Telepules(String nev, String megye, double terulet, int nepesseg) {
        this.nev = nev;
        this.megye = megye;
        this.terulet = terulet;
        this.nepesseg = nepesseg;
    }

    public String getNev() {
        return nev;
    }

    public String getMegye() {
        return megye;
    }

    public double getTerulet() {
        return terulet;
    }

    public int getNepesseg() {
        return nepesseg;
    }
}