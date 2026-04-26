/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anothergame;

/**
 *
 * @author USER
 */
public class Main {
    public static void main(String[] args) {

        // Object dari constructor tanpa parameter
        MahasiswaGame mhs1 = new MahasiswaGame();
        mhs1.tampilkanData();
        System.out.println("Level setelah naik: " + mhs1.naikLevel());

        System.out.println("====================");

        // Object dari constructor dengan parameter
        MahasiswaGame mhs2 = new MahasiswaGame("Zaki", "Reverse:1999", 80);
        mhs2.tampilkanData();
        System.out.println("Level setelah naik: " + mhs2.naikLevel());
    }
}