package com.example.atividades

import com.example.atividades.java.NotaFiscal as NotaFiscalJava
import com.example.atividades.java.NotaFiscalService as NotaFiscalServiceJava
import com.example.atividades.kotlin.NotaFiscal as NotaFiscalKotlin
import com.example.atividades.kotlin.NotaFiscalService as NotaFiscalServiceKotlin
import org.junit.Assert.*
import org.junit.Test

class NotaFiscalServiceTest {

    private val javaService = NotaFiscalServiceJava()
    private val kotlinService = NotaFiscalServiceKotlin()

    @Test
    fun `formatarIds retorna vazio quando lista nula ou vazia`() {
        assertEquals("", javaService.formatarIds(emptyList()))
        assertEquals("", kotlinService.formatarIds(emptyList()))
    }

    @Test
    fun `formatarIds com uma nota retorna apenas id`() {
        val notaJava = NotaFiscalJava(1L, "João", 100.0)
        val notaKotlin = NotaFiscalKotlin(1L, "João", 100.0)

        assertEquals("1", javaService.formatarIds(listOf(notaJava)))
        assertEquals("1", kotlinService.formatarIds(listOf(notaKotlin)))
    }

    @Test
    fun `formatarIds com duas notas usa e entre ids`() {
        val notasJava = listOf(NotaFiscalJava(1L, "João", 100.0), NotaFiscalJava(2L, "Maria", 200.0))
        val notasKotlin = listOf(NotaFiscalKotlin(1L, "João", 100.0), NotaFiscalKotlin(2L, "Maria", 200.0))

        assertEquals("1 e 2", javaService.formatarIds(notasJava))
        assertEquals("1 e 2", kotlinService.formatarIds(notasKotlin))
    }

    @Test
    fun `formatarIds com tres ou mais notas usa virgula e e antes do ultimo`() {
        val notasJava = listOf(
            NotaFiscalJava(1L, "João", 100.0),
            NotaFiscalJava(2L, "Maria", 200.0),
            NotaFiscalJava(3L, "Pedro", 300.0)
        )
        val notasKotlin = listOf(
            NotaFiscalKotlin(1L, "João", 100.0),
            NotaFiscalKotlin(2L, "Maria", 200.0),
            NotaFiscalKotlin(3L, "Pedro", 300.0)
        )

        assertEquals("1, 2 e 3", javaService.formatarIds(notasJava))
        assertEquals("1, 2 e 3", kotlinService.formatarIds(notasKotlin))
    }

    @Test
    fun `filtrarPorValorMinimo inclui apenas valores maiores ou iguais`() {
        val notasJava = listOf(
            NotaFiscalJava(1L, "João", 100.0),
            NotaFiscalJava(2L, "Maria", 200.0),
            NotaFiscalJava(3L, "Pedro", 50.0)
        )
        val notasKotlin = listOf(
            NotaFiscalKotlin(1L, "João", 100.0),
            NotaFiscalKotlin(2L, "Maria", 200.0),
            NotaFiscalKotlin(3L, "Pedro", 50.0)
        )

        assertEquals(2, javaService.filtrarPorValorMinimo(notasJava, 100.0).size)
        assertEquals(2, kotlinService.filtrarPorValorMinimo(notasKotlin, 100.0).size)
        assertTrue(javaService.filtrarPorValorMinimo(notasJava, 100.0).all { it.valor >= 100.0 })
        assertTrue(kotlinService.filtrarPorValorMinimo(notasKotlin, 100.0).all { it.valor >= 100.0 })
    }

    @Test
    fun `formatarNomeValor formata corretamente com separados`() {
        val notasJava = listOf(
            NotaFiscalJava(1L, "João Silva", 100.0),
            NotaFiscalJava(2L, "Maria Santos", 200.0)
        )
        val notasKotlin = listOf(
            NotaFiscalKotlin(1L, "João Silva", 100.0),
            NotaFiscalKotlin(2L, "Maria Santos", 200.0)
        )

        val esperado = "João Silva - R$ 100.00 e Maria Santos - R$ 200.00"
        assertEquals(esperado, javaService.formatarNomeValor(notasJava))
        assertEquals(esperado, kotlinService.formatarNomeValor(notasKotlin))
    }

    @Test
    fun `formatarNomeValor com tres ou mais notas usa virgula e e antes do ultimo`() {
        val notasJava = listOf(
            NotaFiscalJava(1L, "A", 100.0),
            NotaFiscalJava(2L, "B", 200.0),
            NotaFiscalJava(3L, "C", 300.0)
        )
        val notasKotlin = listOf(
            NotaFiscalKotlin(1L, "A", 100.0),
            NotaFiscalKotlin(2L, "B", 200.0),
            NotaFiscalKotlin(3L, "C", 300.0)
        )

        val esperado = "A - R$ 100.00, B - R$ 200.00 e C - R$ 300.00"
        assertEquals(esperado, javaService.formatarNomeValor(notasJava))
        assertEquals(esperado, kotlinService.formatarNomeValor(notasKotlin))
    }

    @Test
    fun `benchmark rapido comparativo Java Kotlin`() {
        val quantidade = 20_000
        val notasJava = (1..quantidade).map { NotaFiscalJava(it.toLong(), "C$it", it.toDouble()) }
        val notasKotlin = (1..quantidade).map { NotaFiscalKotlin(it.toLong(), "C$it", it.toDouble()) }

        val inicioJava = System.nanoTime()
        javaService.formatarIds(notasJava)
        javaService.formatarNomeValor(notasJava)
        val tempoJava = System.nanoTime() - inicioJava

        val inicioKotlin = System.nanoTime()
        kotlinService.formatarIds(notasKotlin)
        kotlinService.formatarNomeValor(notasKotlin)
        val tempoKotlin = System.nanoTime() - inicioKotlin

        assertTrue(tempoJava > 0)
        assertTrue(tempoKotlin > 0)

        println("Tempo Java (ns): $tempoJava | Tempo Kotlin (ns): $tempoKotlin")
    }
}
