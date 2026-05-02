package br.com.rpires.dao;
import contract.Contrato;

import java.util.ArrayList;
import java.util.List;

public class ContratoDao implements IContratoDao {

    private List<Contrato> lista = new ArrayList<>();

    @Override
    public void salvar(Contrato contrato) {
        lista.add(contrato);
    }

    @Override
    public Contrato buscar(Long id) {
        return lista.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void atualizar(Contrato contrato) {
        excluir(contrato.getId());
        salvar(contrato);
    }

    @Override
    public void excluir(Long id) {
        lista.removeIf(c -> c.getId().equals(id));
    }
}