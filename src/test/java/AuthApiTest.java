import static io.restassured.RestAssured.given;

import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthApiTest {

  @Test
  public void shouldGetAccessToken_clientCredentials() {
    Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
    String domain =
        dotenv.get(
            "AUTH0_DOMAIN", System.getenv("AUTH0_DOMAIN")); // dev-gv401wn1gosbl6z1.us.auth0.com
    String clientId = dotenv.get("AUTH0_CLIENT_ID", System.getenv("AUTH0_CLIENT_ID"));
    String clientSecret = dotenv.get("AUTH0_CLIENT_SECRET", System.getenv("AUTH0_CLIENT_SECRET"));
    String audience =
        dotenv.get("AUTH0_AUDIENCE", System.getenv("AUTH0_AUDIENCE")); // https://test.api

    Assert.assertNotNull(domain, "AUTH0_DOMAIN is missing");
    Assert.assertNotNull(clientId, "AUTH0_CLIENT_ID is missing");
    Assert.assertNotNull(clientSecret, "AUTH0_CLIENT_SECRET is missing");
    Assert.assertNotNull(audience, "AUTH0_AUDIENCE is missing");

    RestAssured.baseURI = "https://" + domain;

    var response =
        given()
            .contentType(ContentType.JSON)
            .body(
                Map.of(
                    "client_id", clientId,
                    "client_secret", clientSecret,
                    "audience", audience,
                    "grant_type", "client_credentials"))
            .when()
            .post("/oauth/token")
            .then()
            .log()
            .ifValidationFails()
            .statusCode(200)
            .extract()
            .response();

    String token = response.jsonPath().getString("access_token");
    Assert.assertNotNull(token, "access_token was null");
    System.out.println("access_token = " + token.substring(0, 20) + "...");
  }
}
