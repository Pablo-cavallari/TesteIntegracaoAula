package br.com.unicuritiba.superheroapp;

import java.util.ArrayList;

import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

import br.com.unicuritiba.superheroapp.helpers.HelperConnection;
import br.com.unicuritiba.superheroapp.helpers.HelperConvertion;
import br.com.unicuritiba.superheroapp.models.Superhero;


public class Main {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		String url = "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/all.json";
		String message = HelperConnection.createGETConnection(url);
		
		ArrayList<Superhero> superHeros = HelperConvertion.convertResponseToSuperHeroArray(message);
		
		for(Superhero superHero: superHeros) {
			System.out.println(superHero.toString());
		}

	}

}
