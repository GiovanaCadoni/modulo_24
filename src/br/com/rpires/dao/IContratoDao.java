package br.com.rpires.dao;

/**
 * @author rodrigo.pires
 */
public interface IContratoDao {

    void salvar(Contrato contrato);

    Contrato buscar(Long id);

    void atualizar(Contrato contrato);

    void excluir(Long id);
}
