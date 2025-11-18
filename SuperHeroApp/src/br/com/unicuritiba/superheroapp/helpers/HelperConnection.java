package br.com.unicuritiba.superheroapp.helpers;

import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

import org.apache.commons.io.IOUtils;

public class HelperConnection {
	
	public static String createGETConnection(String url)
			throws Exception{
		
		URL urlConnection = new URL(url);
		HttpURLConnection connection = (HttpURLConnection)
				urlConnection.openConnection();
		connection.setRequestMethod("GET");
		connection.connect();
		
		return IOUtils.toString(connection.getInputStream(), Charset.defaultCharset());
		
	}

}
