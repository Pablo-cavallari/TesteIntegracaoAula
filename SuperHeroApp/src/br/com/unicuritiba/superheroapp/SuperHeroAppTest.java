package br.com.unicuritiba.superheroapp;

import static org.junit.jupiter.api.Assertions.*;

import org.json.JSONArray;
import org.junit.jupiter.api.Test;

import br.com.unicuritiba.superheroapp.helpers.HelperConnection;

class SuperHeroAppTest {

	@Test
	void testIntegrationHelperConnectionError1() {
		
		
		try {
			
			String url = "";
			String message = HelperConnection.createGETConnection(url);
			fail(message);			
			
		} catch (Exception e) {
			assertNotEquals(e.getMessage(), null);
		}		
	}
	
	@Test
	void testIntegrationHelperConnectionError2() {
		
		try {
			
			String url = "https://cdn.com";
			String message = HelperConnection.createGETConnection(url);
			fail(message);	
			
		} catch (Exception e) {
			assertNotEquals(e.getMessage(), null);
		}
			
	}
	
	@Test
	void testIntegrationHelperConnectionError3() {
		
		try {
			
			String url = null;
			String message = HelperConnection.createGETConnection(url);
			fail(message);			
			
		} catch (Exception e) {
			assertNotEquals(e.getMessage(), null);
		}		
	}
	
	@Test
	void testIntegrationHelperConnection() {
		
		try {
			
			String url = "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/all.json";
			String message = HelperConnection.createGETConnection(url);
			assertNotEquals(message, null);	
			
			JSONArray array = new JSONArray(message);
			assertNotEquals(array, null);
			
		} catch (Exception e) {
			fail(e.getLocalizedMessage());
		}
			
	}
}
