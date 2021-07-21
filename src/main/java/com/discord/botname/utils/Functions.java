package com.discord.botname.utils;

import com.discord.botname.Main;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.commons.math3.util.Precision;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class Functions {

    public static double round(double value, int places) {
		if (places < 0) throw new IllegalArgumentException();
		return Precision.round(value, places);
	}

    public static InputStream getImageFromUrl(URL url) {
		return getImageFromUrl(url.toString());
	}

	public static InputStream getImageFromUrl(String url){
		HttpURLConnection con = null;
		try {
			con = (HttpURLConnection) new URL(url).openConnection();
			con.addRequestProperty("User-Agent", Main.getConfig().getValue("requests_useragent"));
			return con.getInputStream();
		} catch (Exception e){
			return null;
		} finally {
			if (con != null)
				con.disconnect();
		}
	}

	public static JsonObject getJsonFromUrl(String url){
		HttpURLConnection con = null;
		try {
			con = (HttpURLConnection) new URL(url).openConnection();
			con.addRequestProperty("User-Agent", Main.getConfig().getValue("requests_useragent"));
			JsonObject jsonObject = new Gson().fromJson(new Scanner(con.getInputStream(), "UTF-8").useDelimiter("\\Z").next(), JsonObject.class);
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
