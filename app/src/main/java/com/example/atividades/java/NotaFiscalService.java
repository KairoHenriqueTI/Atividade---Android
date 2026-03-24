package com.example.atividades.java;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class NotaFiscalService {

    public String formatarIds(List<NotaFiscal> notas) {
        if (notas == null || notas.isEmpty()) {
            return "";
        }
        if (notas.size() == 1) {
            return notas.get(0).getId().toString();
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < notas.size(); i++) {
            sb.append(notas.get(i).getId());
            if (i < notas.size() - 2) {
                sb.append(", ");
            } else if (i == notas.size() - 2) {
                sb.append(" e ");
            }
        }
        return sb.toString();
    }

    public List<NotaFiscal> filtrarPorValorMinimo(List<NotaFiscal> notas, double valorMinimo) {
        List<NotaFiscal> filtradas = new ArrayList<>();
        for (NotaFiscal nota : notas) {
            if (nota.getValor() >= valorMinimo) {
                filtradas.add(nota);
            }
        }
        return filtradas;
    }

    public String formatarNomeValor(List<NotaFiscal> notas) {
        if (notas == null || notas.isEmpty()) {
            return "";
        }
        
        List<String> formatados = new ArrayList<>();
        for (NotaFiscal nota : notas) {
            formatados.add(String.format("%s - R$ %.2f", nota.getCliente(), nota.getValor()));
        }

        if (formatados.size() == 1) {
            return formatados.get(0);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < formatados.size(); i++) {
            sb.append(formatados.get(i));
            if (i < formatados.size() - 2) {
                sb.append(", ");
            } else if (i == formatados.size() - 2) {
                sb.append(" e ");
            }
        }
        return sb.toString();
    }
}
