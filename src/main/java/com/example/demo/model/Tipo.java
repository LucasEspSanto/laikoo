package com.example.demo.model;

public enum Tipo {
    SOLO("Solo"),
    BANDA("Banda");


    private String TipoArtista;

    Tipo(String TipoArtista){

        this.TipoArtista = TipoArtista;
    }

    public static Tipo fromString(String text) {
        for (Tipo tipos : Tipo.values()) {
            if (tipos.TipoArtista.equalsIgnoreCase(text)) {
                return tipos;
            }
        }
        throw new IllegalArgumentException("Nenhum tipo encontrado para a string fornecida: " + text);
    }

}
