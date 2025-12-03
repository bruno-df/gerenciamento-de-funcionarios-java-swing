package repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import model.Usuario;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    private static final String NOME_ARQUIVO = "usuarios.json";
    private Gson gson;

    public UsuarioRepository() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        verificarUsuarioPadrao();
    }

    private void verificarUsuarioPadrao() {
        List<Usuario> usuarios = carregarUsuarios();
        if (usuarios.isEmpty()) {
            usuarios.add(new Usuario("admin", "1234", "Administrador do Sistema", true));
            salvarUsuarios(usuarios);
            System.out.println("Usuário padrão de administrador criado. Usuario: admin; Senha: 1234");
        }
    }

    public List<Usuario> carregarUsuarios() {
        try (FileReader reader = new FileReader(NOME_ARQUIVO)) {
            Type tipoLista = new TypeToken<ArrayList<Usuario>>() {}.getType();
            List<Usuario> usuarios = gson.fromJson(reader, tipoLista);
            return usuarios != null ? usuarios : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public void salvarUsuarios(List<Usuario> usuarios) {
        try (FileWriter writer = new FileWriter(NOME_ARQUIVO)) {
            gson.toJson(usuarios, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}