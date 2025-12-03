package service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.FileInputStream;
import java.util.Properties;
import java.io.IOException;

public class GeminiService {

	private String apiKey;
	private String urlApi;

    private HttpClient client;
    private Gson gson;

    public GeminiService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
        
        carregarChaveDeArquivo();
        
        this.urlApi = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + this.apiKey;
    }

    public String enviarMensagem(String pergunta) {
        try {
            JsonObject textPart = new JsonObject();
            textPart.addProperty("text", pergunta);

            JsonArray partsArray = new JsonArray();
            partsArray.add(textPart);

            JsonObject contentObj = new JsonObject();
            contentObj.add("parts", partsArray);
            
            contentObj.addProperty("role", "user");

            JsonArray contentsArray = new JsonArray();
            contentsArray.add(contentObj);

            JsonObject corpoRequisicao = new JsonObject();
            corpoRequisicao.add("contents", contentsArray);

            JsonObject generationConfig = new JsonObject();
            generationConfig.addProperty("temperature", 0.7);
            corpoRequisicao.add("generationConfig", generationConfig);

            String jsonBody = gson.toJson(corpoRequisicao);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(this.urlApi))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {

                JsonObject jsonResposta = gson.fromJson(response.body(), JsonObject.class);

                if (jsonResposta.has("candidates") && jsonResposta.getAsJsonArray("candidates").size() > 0) {
                    JsonObject candidate = jsonResposta.getAsJsonArray("candidates").get(0).getAsJsonObject();
                    
                    if (candidate.has("content") && candidate.getAsJsonObject("content").has("parts")) {
                        String respostaTexto = candidate.getAsJsonObject("content")
                                .getAsJsonArray("parts")
                                .get(0).getAsJsonObject()
                                .get("text").getAsString();
                        return respostaTexto;
                    }
                }
                return "A IA recebeu a mensagem, mas não retornou texto (pode ser filtro de segurança).";

            } else {
                return "Erro na API (" + response.statusCode() + "): " + response.body();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "Erro técnico: " + e.getMessage();
        }
    }
    
    private void carregarChaveDeArquivo() {
    	Properties prop = new Properties();
    	try(FileInputStream input = new FileInputStream("config.properties")){
    		prop.load(input);
    		this.apiKey = prop.getProperty("gemini.key");
    	} catch (IOException ex) {
    		System.err.println("ERRO: config.properties não encontrado. A IA Não funcionará");
    		this.apiKey = "SEM CHAVE";
    	}
    }
}