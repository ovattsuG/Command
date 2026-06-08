package br.com.camarafria.command;

import java.util.Stack;

/**
 * Invoker — fila de controle do painel da Câmara Fria.
 *
 * <p>Mantém um histórico LIFO ({@link Stack}) de comandos executados
 * para possibilitar a operação de Undo. Não possui nenhum conhecimento
 * sobre compressores, sensores ou qualquer hardware concreto —
 * trabalha exclusivamente com a interface {@link ComandoAtuador}.</p>
 */
public class FilaControlePainel {

    private final Stack<ComandoAtuador> historico = new Stack<>();

    /**
     * Adiciona o comando à fila, executa-o imediatamente
     * e registra no histórico para possível reversão.
     *
     * @param comando o comando a ser executado
     */
    public void adicionarEExecutar(ComandoAtuador comando) {
        comando.executar();
        historico.push(comando);
    }

    /**
     * Desfaz o último comando executado (LIFO).
     *
     * <p>Se o histórico estiver vazio, a chamada é ignorada
     * de forma segura — nenhuma exceção é lançada.</p>
     */
    public void desfazerUltimo() {
        if (!historico.isEmpty()) {
            ComandoAtuador ultimo = historico.pop();
            ultimo.desfazer();
        }
    }
}
