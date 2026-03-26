package br.com.minhaempresa.tickets.domain;

public enum Prioridade {
    
    BAIXA(72),
    MEDIA(48),
    ALTA(24),
    CRITICA(8);

    private final int horasPrazo;

    Prioridade(int horasPrazo) {
        this.horasPrazo = horasPrazo;
    }

    public int getHorasPrazo() {
        return horasPrazo;
    }
}