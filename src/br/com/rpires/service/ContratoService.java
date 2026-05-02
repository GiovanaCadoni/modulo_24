package br.com.rpires.service;
import contract.Contrato;

import br.com.rpires.dao.IContratoDao;

public class ContratoService implements IContratoService {

    private IContratoDao dao;

    public ContratoService(IContratoDao dao) {
        this.dao = dao;
    }

    @Override
    public String salvar() {
        dao.salvar();
        return "Sucesso";
    }
}