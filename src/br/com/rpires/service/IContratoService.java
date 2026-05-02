package br.com.rpires.service;
import contract.Contrato;

public interface IContratoService {
    String salvar();
    String buscar();
    String atualizar();
    String excluir();
}