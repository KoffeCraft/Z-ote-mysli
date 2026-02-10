package com.lusia.zlotemysli;

public class Mysli {

    private  String mysl;
    private int obrazek;

    public String getMysl() {
        return mysl;
    }

    public void setMysl(String mysl) {
        this.mysl = mysl;
    }

    public int getObrazek() {
        return obrazek;
    }

    public void setObrazek(int obrazek) {
        this.obrazek = obrazek;
    }

    public Mysli(String mysl, int obrazek) {
        this.mysl = mysl;
        this.obrazek = obrazek;
    }
}
