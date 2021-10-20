package com.discord.arcbot.utils;

import com.discord.arcbot.Main;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.commons.math3.util.Precision;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

public class Functions {

    public static double round(double value, int places) {
		if (places < 0) throw new IllegalArgumentException();
		return Precision.round(value, places);
	}

	public static InputStream getImageFromUrl(URL url) throws MalformedURLException, IOException {
		return getImageFromUrl(url.toString());
	}
	public static InputStream getImageFromUrl(String url) throws MalformedURLException, IOException{
		HttpURLConnection con = null;
	
			con = (HttpURLConnection) new URL(url).openConnection();
			con.addRequestProperty("User-Agent", Main.getConfig().getValue("requests_useragent"));
			if(con.getResponseCode() == 200)
			return con.getInputStream();
			else
			return null;
		
	}

	public static JsonObject getJsonFromUrl(String url){
		HttpURLConnection con = null;
		try {
			con = (HttpURLConnection) new URL(url).openConnection();
			con.addRequestProperty("User-Agent", Main.getConfig().getValue("requests_useragent"));
			Scanner scanner = new Scanner(con.getInputStream(), "UTF-8");
			scanner.useDelimiter("\\Z");
			JsonObject jsonObject = new Gson().fromJson(scanner.next(), JsonObject.class);
				scanner.close();
			return jsonObject;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			if (con != null)
				con.disconnect();
		}
	}


}
