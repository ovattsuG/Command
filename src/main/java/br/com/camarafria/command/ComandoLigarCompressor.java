package br.com.camarafria.command;

/**
 * Comando concreto — liga o {@link CompressorIoT}.
 *
 * <p>Segue o princípio do menor conhecimento: conhece apenas o
 * Receiver necessário e a operação oposta para o Undo.</p>
 */
public class ComandoLigarCompressor implements ComandoAtuador {

    private final CompressorIoT compressor;

    public ComandoLigarCompressor(CompressorIoT compressor) {
        this.compressor = compressor;
    }

    @Override
    public void executar() {
        compressor.ligar();
    }

    @Override
    public void desfazer() {
        compressor.desligar();
    }
}
