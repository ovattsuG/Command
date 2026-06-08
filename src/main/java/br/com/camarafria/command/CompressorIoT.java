package br.com.camarafria.command;

/**
 * Receiver — representa o compressor físico de uma Câmara Fria IoT.
 *
 * <p>Encapsula o "trabalho sujo" de ligar/desligar o hardware.
 * Os {@link ComandoAtuador} concretos delegam para cá.</p>
 */
public class CompressorIoT {

    private boolean ligado;

    /** Liga o compressor. */
    public void ligar() {
        this.ligado = true;
    }

    /** Desliga o compressor. */
    public void desligar() {
        this.ligado = false;
    }

    /**
     * Retorna o estado atual do compressor.
     *
     * @return {@code true} se ligado, {@code false} se desligado
     */
    public boolean getStatus() {
        return this.ligado;
    }
}
