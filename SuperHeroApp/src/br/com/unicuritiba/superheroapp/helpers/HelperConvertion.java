package br.com.unicuritiba.superheroapp.helpers;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import br.com.unicuritiba.superheroapp.models.Superhero;

public class HelperConvertion {
	
	public static ArrayList<Superhero>
		convertResponseToSuperHeroArray(String message) throws Exception{
		
		JSONArray array = new JSONArray(message);
		
		ArrayList<Superhero> superHeros = new ArrayList<Superhero>();
		
		for(int index = 0; index < array.length(); index ++) {
			JSONObject object = array.getJSONObject(index);
			
			superHeros.add(convertJSONObjectToSuperHero(object));
		}
		
		return superHeros;
	}

	private static Superhero convertJSONObjectToSuperHero(JSONObject object) {
		
		String name = object.getString("name");
		String fullName = object.getJSONObject("biography").getString("fullName");
		String image = object.getJSONObject("images").getString("lg");
		
		return new Superhero(name, fullName, image);
	}

}
