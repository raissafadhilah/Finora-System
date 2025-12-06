/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finora;

public class Main {
    public static void main(String[] args) {
        DataManager dm = new DataManager();
        Menu menu = new Menu(dm);
        menu.mainMenu();
    }
}
