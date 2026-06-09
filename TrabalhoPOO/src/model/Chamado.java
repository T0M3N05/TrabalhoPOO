package model;

public class Chamado {
    private Long id;
    private String descricao;
    private String status; // PENDENTE, APROVADO, CONCLUIDO
    private double valorTotal;
    private Integer horasTrabalhadas;
    private Long tecnicoId;

    public Chamado() {}

    public Chamado(Long id, String descricao, String status) {
        this.id = id;
        this.descricao = descricao;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public Integer getHorasTrabalhadas() { return horasTrabalhadas; }
    public void setHorasTrabalhadas(Integer horasTrabalhadas) { this.horasTrabalhadas = horasTrabalhadas; }

    public Long getTecnicoId() { return tecnicoId; }
    public void setTecnicoId(Long tecnicoId) { this.tecnicoId = tecnicoId; }
}