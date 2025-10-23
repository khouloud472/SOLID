package com.directi.training.dip.exercise;

import java.util.Base64;

public class EncodingModule
{
    public void encode(DataSource source, DataDestination destination) throws Exception
    {
        String input = source.read();
        String encoded = Base64.getEncoder().encodeToString(input.getBytes());
        destination.write(encoded);
    }
}

