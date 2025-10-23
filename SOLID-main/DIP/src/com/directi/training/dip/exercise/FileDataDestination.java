package com.directi.training.dip.exercise;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileDataDestination implements DataDestination
{
    private final String filename;

    public FileDataDestination(String filename) { this.filename = filename; }

    @Override
    public void write(String data) throws IOException
    {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        writer.write(data);
        writer.close();
    }
}