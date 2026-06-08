package br.com.camarafria.command;

/**
 * Interface Command (GoF) — contrato único para todos os atuadores.
 *
 * <p>Garante baixo acoplamento: o {@link FilaControlePainel} (Invoker)
 * nunca conhece o hardware real, apenas esta abstração.</p>
 */
public interface ComandoAtuador {

    /** Executa a ação do atuador. */
    void executar();

    /** Desfaz a ação previamente executada (Undo). */
    void desfazer();
}
