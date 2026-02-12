import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiBasicTestAuth0Test {
  // Static variable to store access token for reuse
  private static String accessToken;
  // Load variables from .env file or environment
  private static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
  private static final String clientId =
      dotenv.get("AUTH0_CLIENT_ID", System.getenv("AUTH0_CLIENT_ID"));
  private static final String clientSecret =
      dotenv.get("AUTH0_CLIENT_SECRET", System.getenv("AUTH0_CLIENT_SECRET"));
  private static final String audience =
      dotenv.get("AUTH0_AUDIENCE", System.getenv("AUTH0_AUDIENCE"));
  private static final String tokenUrl =
      dotenv.get("AUTH0_TOKEN_URL", System.getenv("AUTH0_TOKEN_URL"));

  @Test
  public void testGetAccessToken() {
    Assert.assertNotNull(clientId, "AUTH0_CLIENT_ID variable is not set");
    Assert.assertNotNull(clientSecret, "AUTH0_CLIENT_SECRET variable is not set");
    Assert.assertNotNull(audience, "AUTH0_AUDIENCE variable is not set");
    Assert.assertNotNull(tokenUrl, "AUTH0_TOKEN_URL variable is not set");

    // Prepare the payload for client credentials grant
    String payload =
        new JSONObject()
            .put("grant_type", "client_credentials")
            .put("client_id", clientId)
            .put("client_secret", clientSecret)
            .put("audience", audience)
            .toString();

    Response response =
        RestAssured.given()
            .header("Content-Type", "application/json")
            .body(payload)
            .when()
            .post(tokenUrl)
            .then()
            .extract()
            .response();

    Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP 200 OK for token request");

    accessToken = response.jsonPath().getString("access_token");
    Assert.assertNotNull(accessToken, "Access token was not returned");
    System.out.println("Access Token: " + accessToken);
  }

  // Example: Use the access token in another test
  @Test(dependsOnMethods = "testGetAccessToken")
  public void testProtectedApiCall() {
    Assert.assertNotNull(accessToken, "Access token must be obtained before calling protected API");
    String protectedApiUrl = dotenv.get("PROTECTED_API_URL", System.getenv("PROTECTED_API_URL"));
    Assert.assertNotNull(protectedApiUrl, "PROTECTED_API_URL variable is not set");

    Response response =
        RestAssured.given()
            .header("Authorization", "Bearer " + accessToken)
            .when()
            .get(protectedApiUrl)
            .then()
            .extract()
            .response();

    Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP 200 OK for protected API");
    System.out.println("Protected API response: " + response.asString());
  }
}
