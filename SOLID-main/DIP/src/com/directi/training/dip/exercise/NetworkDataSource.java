package com.directi.training.dip.exercise;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

public class NetworkDataSource implements DataSource
{
    private final String urlStr;

    public NetworkDataSource(String urlStr) { this.urlStr = urlStr; }

    public String read() throws Exception
    {
        URL url = new URL(urlStr);
        InputStream in = url.openStream();
        InputStreamReader reader = new InputStreamReader(in);
        StringBuilder sb = new StringBuilder();
        int c;
        while ((c = reader.read()) != -1) sb.append((char) c);
        reader.close();
        return sb.toString();
    }
}