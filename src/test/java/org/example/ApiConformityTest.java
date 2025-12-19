package org.example;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// Importação estática deixa o código mais limpo (não precisa digitar RestAssured.given toda hora)
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiConformityTest {

    // Define a URL base para não repetir código.
    // Na Raidiam, isso viria de um arquivo de configuração.
    final String BASE_URI = "https://jsonplaceholder.typicode.com";

    @Test
    @DisplayName("Teste 1: Validar se consigo consultar um usuário específico")
    public void validarBuscaDeUsuario() {
        given()
                .baseUri(BASE_URI)
                .log().method() // Loga o método para debug
                .log().uri()    // Loga a URI para debug
                .when()
                .get("/users/1") // Ação: Buscar usuário ID 1
                .then()
                .statusCode(200) // Validação 1: O servidor aceitou?
                .body("name", is("Leanne Graham")) // Validação 2: O nome está correto?
                .body("company.name", notNullValue()); // Validação 3: Tem empresa associada?
    }

    @Test
    @DisplayName("Teste 2: Validar formato da lista de usuários")
    public void validarListaDeUsuarios() {
        given()
                .baseUri(BASE_URI)
                .when()
                .get("/users") // Busca TODOS os usuários
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0)) // Verifica se a lista não está vazia
                .body("[0].email", containsString("@")); // Verifica se o primeiro item tem um email válido
    }

    @Test
    @DisplayName("Teste 3: Validar criação de recurso (POST)")
    public void validarCriacaoDeUsuario() {
        // Criamos um JSON simples (String) para enviar
        String novoUsuarioJson = "{\n" +
                "  \"name\": \"Sgt Castelani\",\n" +
                "  \"job\": \"Engenheiro de Software\",\n" +
                "  \"email\": \"otavio@raidiam.test\"\n" +
                "}";

        given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON) // AVISO IMPORTANTE: Digo ao servidor que estou mandando JSON
                .body(novoUsuarioJson) // Coloco o JSON no envelope
                .when()
                .post("/users") // Ação: Criar (POST)
                .then()
                .statusCode(201) // Status 201 significa "Created" (Criado com sucesso)
                .body("id", notNullValue()) // O servidor deve gerar um ID
                .body("name", is("Sgt Castelani")); // O servidor deve devolver o nome que mandei
    }
}