package controller;

import model.Funcionario;
import repository.FuncionarioRepository;
import util.SessaoUsuario;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioController {

    private FuncionarioRepository repository;

    public FuncionarioController() {
        this.repository = new FuncionarioRepository();
    }

    /**
     * retorna apenas os funcionários do usuário logado.
     */
    public List<Funcionario> listarFuncionarios() {
        List<Funcionario> todos = repository.carregarFuncionarios();
        List<Funcionario> filtrados = new ArrayList<>();
        
        String loginAtual = SessaoUsuario.getUsuarioLogado().getLogin();
        
        for (Funcionario f : todos) {
            if (f.getLoginResponsavel() != null && f.getLoginResponsavel().equals(loginAtual)) {
                filtrados.add(f);
            }
        }
        
        return filtrados;
    }

    /**
     * Salva a lista. 
     */
    public void salvarListaCompleta(List<Funcionario> listaMeusFuncionarios) {
        List<Funcionario> todosNoArquivo = repository.carregarFuncionarios();
        String loginAtual = SessaoUsuario.getUsuarioLogado().getLogin();
        
        todosNoArquivo.removeIf(f -> f.getLoginResponsavel() != null && f.getLoginResponsavel().equals(loginAtual));
        
        todosNoArquivo.addAll(listaMeusFuncionarios);
        
        repository.salvarFuncionarios(todosNoArquivo);
    }
    
    public String[] gerarDadosRelatorio() {
        List<Funcionario> meusFuncionarios = listarFuncionarios();
        
        if (meusFuncionarios.isEmpty()) {
            return null;
        }

        int total = meusFuncionarios.size();
        double soma = 0;
        for (Funcionario f : meusFuncionarios) {
            soma += f.getSalario();
        }
        double media = soma / total;
        
        return new String[] {
            String.valueOf(total),
            String.format("%.2f", soma),
            String.format("%.2f", media)
        };
    }

    public String cadastrarFuncionario(String matricula, String nome, String cargo, String salarioStr, String data) {
        if (matricula.isEmpty() || nome.isEmpty() || cargo.isEmpty() || salarioStr.isEmpty() || data.isEmpty()) {
            return "Erro: Todos os campos são obrigatórios!";
        }

        double salario;
        try {
            salario = Double.parseDouble(salarioStr.replace(",", "."));
            if (salario <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            return "Erro: O salário deve ser um número positivo.";
        }

        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            return "Erro: Data inválida.";
        }
        
        // validação de matricula (verifica se o login atual ja cadastrou a matricula)
        List<Funcionario> meusFuncionarios = listarFuncionarios();
        for (Funcionario f : meusFuncionarios) {
            if (f.getMatricula().equals(matricula)) {
                 return "Erro: Você já cadastrou a matrícula '" + matricula + "'.";
            }
        }

        String loginAtual = SessaoUsuario.getUsuarioLogado().getLogin();

        Funcionario novo = new Funcionario(matricula, nome, cargo, salario, data, loginAtual);
        
        meusFuncionarios.add(novo);
        salvarListaCompleta(meusFuncionarios);

        return "SUCESSO";
    }
    
    public String atualizarFuncionario(Funcionario funcParaEditar, String nome, String cargo, String salarioStr, String data) {
        if (nome.isEmpty() || cargo.isEmpty() || salarioStr.isEmpty() || data.isEmpty()) return "Campos vazios.";
        double salario;
        try { salario = Double.parseDouble(salarioStr.replace(",", ".")); } catch (Exception e) { return "Salário inválido."; }

        funcParaEditar.setNome(nome);
        funcParaEditar.setCargo(cargo);
        funcParaEditar.setSalario(salario);
        funcParaEditar.setDataAdmissao(data);
        
        return "SUCESSO";
    }
}