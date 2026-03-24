package com.example.atividades.kotlin

class NotaFiscalService {

    fun formatarIds(notas: List<NotaFiscal>?): String {
        if (notas.isNullOrEmpty()) return ""
        if (notas.size == 1) return notas[0].id.toString()

        val ids = notas.map { it.id.toString() }
        return when (ids.size) {
            2 -> "${ids[0]} e ${ids[1]}"
            else -> ids.dropLast(1).joinToString(", ") + " e " + ids.last()
        }
    }

    fun filtrarPorValorMinimo(notas: List<NotaFiscal>?, valorMinimo: Double): List<NotaFiscal> {
        if (notas.isNullOrEmpty()) return emptyList()
        return notas.filter { it.valor >= valorMinimo }
    }

    fun formatarNomeValor(notas: List<NotaFiscal>?): String {
        if (notas.isNullOrEmpty()) return ""

        val itens = notas.map { String.format("%s - R$ %.2f", it.cliente, it.valor) }
        return when (itens.size) {
            1 -> itens[0]
            2 -> "${itens[0]} e ${itens[1]}"
            else -> itens.dropLast(1).joinToString(", ") + " e " + itens.last()
        }
    }
}
