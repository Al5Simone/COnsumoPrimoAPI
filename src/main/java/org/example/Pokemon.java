package org.example;

public record Pokemon(int id, String nome, String tipo1, String tipo2, int HP, String abilita) {

    @Override
    public String toString() {
        String tipi = (tipo2 == null || tipo2.isEmpty()) ? tipo1 : tipo1 + " / " + tipo2;
        return "#" + id + " " + nome + " - Tipo: " + tipi + ", HP: " + HP + ", abilita: " + abilita;
    }
}