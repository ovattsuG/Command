package br.com.camarafria.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD — Red/Green/Refactor para o padrão Command.
 *
 * Esses testes foram escritos ANTES do código de produção.
 * Cada cenário exercita o desacoplamento entre o Invoker
 * ({@link FilaControlePainel}) e o Receiver ({@link CompressorIoT}).
 */
class FilaControlePainelTest {

    private CompressorIoT compressor;
    private FilaControlePainel fila;

    @BeforeEach
    void setUp() {
        compressor = new CompressorIoT();
        fila = new FilaControlePainel();
    }

    // ── Cenário principal pedido nos requisitos ─────────────────────────

    @Test
    @DisplayName("Deve ligar o compressor via comando e desfazer voltando ao estado desligado")
    void ligarCompressorEDesfazer() {
        // Arrange
        ComandoAtuador ligar = new ComandoLigarCompressor(compressor);

        // Act — envia o comando para a fila (o Invoker não conhece CompressorIoT)
        fila.adicionarEExecutar(ligar);

        // Assert — compressor agora está ligado
        assertTrue(compressor.getStatus(),
                "Compressor deveria estar LIGADO após executar ComandoLigarCompressor");

        // Act — desfaz a última ação
        fila.desfazerUltimo();

        // Assert — compressor voltou ao estado desligado
        assertFalse(compressor.getStatus(),
                "Compressor deveria estar DESLIGADO após desfazer o comando de ligar");
    }

    // ── Cenários complementares para robustez ──────────────────────────

    @Test
    @DisplayName("Deve desligar o compressor via comando e desfazer voltando ao estado ligado")
    void desligarCompressorEDesfazer() {
        // Arrange — compressor começa ligado
        compressor.ligar();
        ComandoAtuador desligar = new ComandoDesligarCompressor(compressor);

        // Act
        fila.adicionarEExecutar(desligar);

        // Assert
        assertFalse(compressor.getStatus(),
                "Compressor deveria estar DESLIGADO após executar ComandoDesligarCompressor");

        // Act — desfaz
        fila.desfazerUltimo();

        // Assert
        assertTrue(compressor.getStatus(),
                "Compressor deveria estar LIGADO após desfazer o comando de desligar");
    }

    @Test
    @DisplayName("Desfazer sem histórico não deve lançar exceção")
    void desfazerSemHistoricoNaoLancaExcecao() {
        assertDoesNotThrow(() -> fila.desfazerUltimo(),
                "desfazerUltimo() em fila vazia não pode estourar");
    }

    @Test
    @DisplayName("Deve desfazer múltiplos comandos na ordem inversa (LIFO)")
    void desfazerMultiplosComandosEmOrdemInversa() {
        // Arrange
        ComandoAtuador ligar    = new ComandoLigarCompressor(compressor);
        ComandoAtuador desligar = new ComandoDesligarCompressor(compressor);

        // Act — liga e depois desliga
        fila.adicionarEExecutar(ligar);     // compressor ON
        fila.adicionarEExecutar(desligar);  // compressor OFF

        // Assert — estado atual: desligado
        assertFalse(compressor.getStatus());

        // Act — desfaz o desligar → volta a ON
        fila.desfazerUltimo();
        assertTrue(compressor.getStatus(),
                "Primeiro undo deve reverter o Desligar → compressor LIGADO");

        // Act — desfaz o ligar → volta a OFF
        fila.desfazerUltimo();
        assertFalse(compressor.getStatus(),
                "Segundo undo deve reverter o Ligar → compressor DESLIGADO");
    }

    @Test
    @DisplayName("Estado inicial do compressor deve ser desligado")
    void estadoInicialCompressorDesligado() {
        assertFalse(compressor.getStatus(),
                "Um CompressorIoT recém-criado deve iniciar DESLIGADO");
    }
}
