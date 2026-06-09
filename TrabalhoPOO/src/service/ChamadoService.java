package service;

import model.Chamado;
import repository.ChamadoRepository;

public class ChamadoService {
    private ChamadoRepository repository = new ChamadoRepository();
    private final double VALOR_HORA_TECNICO = 80.00; // Regra de negócio

    public Chamado abrirSolicitacao(String descricao) {
        if (descricao == null || descricao.isEmpty()) {
            throw new IllegalArgumentException("A descrição do serviço não pode ser vazia.");
        }
        Chamado novoChamado = new Chamado(null, descricao, "PENDENTE");
        return repository.salvar(novoChamado);
    }

    public void alocarTecnico(Long chamadoId, Long tecnicoId) {
        Chamado chamado = repository.buscarPorId(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."));

        if (!chamado.getStatus().equals("PENDENTE")) {
            throw new IllegalStateException("Apenas chamados PENDENTES podem receber técnicos.");
        }

        chamado.setTecnicoId(tecnicoId);
        chamado.setStatus("EM_ANDAMENTO");
        repository.atualizar(chamado);
    }

    public void finalizarServiçoTransacional(Long chamadoId, int horasTrabalhadas) {
        Chamado chamado = repository.buscarPorId(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado inválido."));

        String statusOriginal = chamado.getStatus();
        double valorOriginal = chamado.getValorTotal();

        try {

            if (!chamado.getStatus().equals("EM_ANDAMENTO")) {
                throw new IllegalStateException("O serviço não está em andamento.");
            }

            if (horasTrabalhadas <= 0) {
                throw new IllegalArgumentException("Horas trabalhadas inválidas.");
            }

            chamado.setHorasTrabalhadas(horasTrabalhadas);
            chamado.setValorTotal(horasTrabalhadas * VALOR_HORA_TECNICO);
            chamado.setStatus("CONCLUIDO");

            repository.atualizar(chamado);
            System.out.println("Transação concluída com sucesso para o Chamado ID: " + chamadoId);

        } catch (Exception e) {

            chamado.setStatus(statusOriginal);
            chamado.setValorTotal(valorOriginal);
            System.out.println("ROLLBACK EXECUTADO! Erro na transação: " + e.getMessage());
            throw e;
        }
    }

    public ChamadoRepository getRepository() { return repository; }
}