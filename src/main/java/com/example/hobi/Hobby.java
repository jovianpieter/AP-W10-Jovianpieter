package com.example.hobi;

public class Hobby{
    private String nama_hobi;

    public Hobby(String nama_hobi){
        this.nama_hobi = nama_hobi;
    }

    public String getNama_hobi() {
        return nama_hobi;
    }

    public void setNama_hobi(String nama_hobi){
        this.nama_hobi = nama_hobi;
    }

    public String tampilkan(){
        return "Hobi saya adalah " + nama_hobi;
    }
}