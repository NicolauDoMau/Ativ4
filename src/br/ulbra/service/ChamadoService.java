package br.ulbra.service;

import br.ulbra.dao.ChamadoDAO;
import br.ulbra.model.Chamado;

import java.util.List;

public class ChamadoService {

    private ChamadoDAO dao;

    public ChamadoService(ChamadoDAO dao) {
        this.dao = dao;
    }


    public void cadastrar(Chamado chamado) {

        if (chamado.getSolicitante() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("Solicitante obrigatório");
        }

        if (chamado.getSala() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("Sala inválida");
        }

        if (chamado.getEquipamentoTag() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("tag inválida");
        }

        if (chamado.getProblemaRelatado() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("Problema inválido");
        }

        if (chamado.getDiagnosticoTecnico() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("Diagnostico inválido");
        }

        if (chamado.getPrioridade() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("prioridade inválida");
        }
        
        if (chamado.getStatus() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("Status inválido");
        }

        if (chamado.getDataAbertura() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("Data de abertura inválida");
        }
        
        dao.salvar(chamado);
    }

    public List<Chamado> listar() {
        return dao.listar();
    }

    public void atualizar(Chamado chamado) {
        dao.atualizar(chamado);
    }

    public void deletar(Long id) {
        dao.deletar(id);
    }

    public Chamado buscar(Long id) {
        return dao.buscarPorId(id);
    }
    
}
