import model.Chamado;
import service.ChamadoService;

public class Main {
    public static void main(String[] args) {
        ChamadoService service = new ChamadoService();

        System.out.println("--- CASO DE USO 1: Abrindo Solicitação ---");
        Chamado chamados1 = service.abrirSolicitacao("Formatação de PC e Instalação de SSD");
        System.out.println("Chamado Criado! ID: " + chamados1.getId() + " | Status: " + chamados1.getStatus());

        System.out.println("\n--- CASO DE USO 2: Alocando Técnico ---");
        service.alocarTecnico(chamados1.getId(), 404L);
        System.out.println("Novo Status: " + service.getRepository().buscarPorId(chamados1.getId()).get().getStatus());

        System.out.println("\n--- CASO DE USO 3: Finalizando Serviço (Transacional) ---");
        service.finalizarServiçoTransacional(chamados1.getId(), 3);

        Chamado finalizado = service.getRepository().buscarPorId(chamados1.getId()).get();
        System.out.println("Resultado Final -> Status: " + finalizado.getStatus() + " | Valor Pago: R$" + finalizado.getValorTotal());

        System.out.println("\n--- TESTANDO SE O ROLLBACK TRANSACIONAL FUNCIONA ---");
        try {
            service.finalizarServiçoTransacional(chamados1.getId(), -5);
        } catch (Exception e) {
            System.out.println("Verificando se o objeto continuou seguro: " + finalizado.getStatus());
        }
    }
}