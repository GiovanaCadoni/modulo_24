package br.com.rpires.dao;
import contract.Contrato;

public interface IContratoDao {
    void salvar();
    void buscar();
    void atualizar();
    void excluir();
}