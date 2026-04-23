/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.controller;

import java.util.List;
import br.ulbra.dao.ChamadoDAOImpl;
import br.ulbra.model.Chamado;
import br.ulbra.service.ChamadoService;
import java.util.Date;
public class ChamadoController {
    

    private ChamadoService service;

    public ChamadoController() {
        this.service = new ChamadoService(new ChamadoDAOImpl());
    }

    public String cadastrar(String solicitante, String sala, String equipamentoTag, String problemaRelatado, String diagnosticoTecnico, String prioridade, String status, Date dataAbertura) {
        try {
            Chamado chamado = new Chamado();
            chamado.setSolicitante(solicitante);
            chamado.setSala(sala);
            chamado.setEquipamentoTag(equipamentoTag);
            chamado.setProblemaRelatado(problemaRelatado);
            chamado.setDiagnosticoTecnico(diagnosticoTecnico);
            chamado.setPrioridade(prioridade);
            chamado.setStatus(status);
            chamado.setDataAbertura(dataAbertura);
 
            service.cadastrar(chamado);
            return "Chamado cadastrado com sucesso";

        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }

    public List<Chamado> listar() {
        return service.listar();
    }

    public String atualizar(Long id, String solicitante, String sala, String equipamentoTag, String problemaRelatado, String diagnosticoTecnico, String prioridade, String status, Date dataAbertura) {
        try {
            Chamado chamado = new Chamado(id, solicitante, sala, equipamentoTag, problemaRelatado, diagnosticoTecnico, prioridade,  status, dataAbertura);
            service.atualizar(chamado);
            return "Atualizado com sucesso";
        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }

    public String deletar(Long id) {
        try {
            service.deletar(id);
            return "Deletado com sucesso";
        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }
}


