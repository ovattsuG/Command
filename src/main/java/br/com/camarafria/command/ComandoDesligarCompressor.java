package br.com.camarafria.command;

/**
 * Comando concreto — desliga o {@link CompressorIoT}.
 *
 * <p>Simétrico ao {@link ComandoLigarCompressor}:
 * {@code executar()} desliga, {@code desfazer()} religa.</p>
 */
public class ComandoDesligarCompressor implements ComandoAtuador {

    private final CompressorIoT compressor;

    public ComandoDesligarCompressor(CompressorIoT compressor) {
        this.compressor = compressor;
    }

    @Override
    public void executar() {
        compressor.desligar();
    }

    @Override
    public void desfazer() {
        compressor.ligar();
    }
}
