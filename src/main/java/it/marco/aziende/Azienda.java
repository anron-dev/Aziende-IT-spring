package it.marco.aziende;

import java.util.List;

public record Azienda(String nome, String citta, List<String> tecnologie, String linkCarriere) {}
