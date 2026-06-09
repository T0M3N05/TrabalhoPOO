package repository;

import model.Chamado;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ChamadoRepository {
    private List<Chamado> bancoDeDados = new ArrayList<>();
    private long idSequence = 1;

    public Chamado salvar(Chamado chamado) {
        if (chamado.getId() == null) {
            chamado.setId(idSequence++);
        }
        bancoDeDados.add(chamado);
        return chamado;
    }

    public Optional<Chamado> buscarPorId(Long id) {
        return bancoDeDados.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public List<Chamado> listarTodos() {
        return bancoDeDados;
    }

    public void atualizar(Chamado chamado) {
        buscarPorId(chamado.getId()).ifPresent(c -> {
            c.setDescricao(chamado.getDescricao());
            c.setStatus(chamado.getStatus());
            c.setValorTotal(chamado.getValorTotal());
            c.setHorasTrabalhadas(chamado.getHorasTrabalhadas());
            c.setTecnicoId(chamado.getTecnicoId());
        });
    }

    public void deletar(Long id) {
        bancoDeDados.removeIf(c -> c.getId().equals(id));
    }
}