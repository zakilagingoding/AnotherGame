/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anothergame;

/**
 *
 * @author USER
 */
public class MahasiswaGame {
    String nama;
    String gameFavorit;
    int level;

    // Constructor 1 (tanpa parameter)
    public MahasiswaGame() {
        nama = "Unknown";
        gameFavorit = "Minecraft";
        level = 1;
    }

    // Constructor 2 (dengan parameter)
    public MahasiswaGame(String nama, String gameFavorit, int level) {
        this.nama = nama;
        this.gameFavorit = gameFavorit;
        this.level = level;
    }

    // Method tanpa nilai balik (void)
    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Game Favorit: " + gameFavorit);
        System.out.println("Level: " + level);
    }

    // Method dengan nilai balik
    public int naikLevel() {
        level += 1;
        return level;
    }
}