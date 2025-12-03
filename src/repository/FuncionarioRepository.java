package repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import model.Funcionario;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioRepository {

    private static final String NOME_ARQUIVO = "funcionarios.json";
    private Gson gson;

    public FuncionarioRepository() {
        // formata o JSON para ser legível
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public List<Funcionario> carregarFuncionarios() {
        List<Funcionario> funcionarios = new ArrayList<>();
        try (FileReader reader = new FileReader(NOME_ARQUIVO)) {
            Type tipoLista = new TypeToken<ArrayList<Funcionario>>() {}.getType();
            funcionarios = gson.fromJson(reader, tipoLista);
            
            if (funcionarios == null) {
                funcionarios = new ArrayList<>();
            }
        } catch (IOException e) {
            System.out.println("Arquivo " + NOME_ARQUIVO + " não encontrado. Um novo será criado ao salvar.");
        }
        return funcionarios;
    }

    public void salvarFuncionarios(List<Funcionario> funcionarios) {
        try (FileWriter writer = new FileWriter(NOME_ARQUIVO)) {
            gson.toJson(funcionarios, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}