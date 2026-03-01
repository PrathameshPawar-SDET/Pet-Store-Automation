package com.petstore.tests;

import com.petstore.base.BaseTest;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import static org.hamcrest.Matchers.*;


import static io.restassured.RestAssured.given;

public class PetCrudOperation extends BaseTest {
    static long petId;


    // CREATE PET

    @Test(priority = 1)
    public void createPet() {

        petId = new Random().nextInt(1000000);

        Map<String, Object> category = new HashMap<>();
        category.put("id", 1);
        category.put("name", "Dogs");

        Map<String, Object> tag = new HashMap<>();
        tag.put("id", 1);
        tag.put("name", "friendly");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", petId);
        requestBody.put("category", category);
        requestBody.put("name", "doggie");
        requestBody.put("photoUrls", new String[]{"https://example.com/photo.jpg"});
        requestBody.put("tags", new Map[]{tag});
        requestBody.put("status", "available");

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("id", equalTo((int) petId))
                .body("name", equalTo("doggie"))
                .body("status", equalTo("available"));

        System.out.println("Created Pet ID: " + petId);
    }


    // GET PET BY ID

    @Test(priority = 2)
    public void getPetById() {

        given()
                .when()
                .get("/pet/" + petId)
                .then()
                .statusCode(200)
                .body("id", equalTo((int) petId))
                .body("name", equalTo("doggie"))
                .body("status", equalTo("available"));
    }

    //  UPDATE PET

    @Test(priority = 3)
    public void updatePet() {

        Map<String, Object> updatedBody = new HashMap<>();
        updatedBody.put("id", petId);
        updatedBody.put("name", "doggieUpdated");
        updatedBody.put("photoUrls", new String[]{"https://example.com/updated.jpg"});
        updatedBody.put("status", "sold");

        given()
                .header("Content-Type", "application/json")
                .body(updatedBody)
                .when()
                .put("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("doggieUpdated"))
                .body("status", equalTo("sold"));
    }


    // VALIDATE UPDATE
    @Test(priority = 4)
    public void validateUpdatedPet() {

        given()
                .when()
                .get("/pet/" + petId)
                .then()
                .statusCode(200)
                .body("name", equalTo("doggieUpdated"))
                .body("status", equalTo("sold"));
    }

    // DELETE PET
    @Test(priority = 5)
    public void deletePet() {

        given()
                .when()
                .delete("/pet/" + petId)
                .then()
                .statusCode(200)
                .body("message", equalTo(String.valueOf(petId)));
    }


    // VALIDATE DELETION

    @Test(priority = 6)
    public void validateDeletion() {

        given()
                .when()
                .get("/pet/" + petId)
                .then()
                .statusCode(404);
    }
}
