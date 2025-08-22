package projeto.dio.gof.facade;

import projeto.dio.gof.subsistema1.crm.CrmService;
import projeto.dio.gof.subsistema2.cep.CepApi;

public class Facade {

    public void migrarCliente(String nome, String cep) {
        String cidade = CepApi.getInstancia().recuperarCidade(cep);
        String estado = CepApi.getInstancia().recuperarEstado(cep);

        CrmService.gravarClinte(nome, cep, cidade, estado);
    }

}
