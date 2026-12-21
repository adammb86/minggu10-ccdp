package model;

public class Anggota {
    private String nama;
    private String email;
    private String telepon;
    private String chatId;

    public Anggota(String nama, String email, String telepon) {
        this.nama = nama;
        this.email = email;
        this.telepon = telepon;
        this.chatId = "@" + nama.toLowerCase();
    }

    public Anggota(String nama, String email, String telepon, String chatId) {
        this.nama = nama;
        this.email = email;
        this.telepon = telepon;
        this.chatId = chatId;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }

    public String getTelepon() {
        return telepon;
    }

    public String getChatId() {
        return chatId;
    }
}
