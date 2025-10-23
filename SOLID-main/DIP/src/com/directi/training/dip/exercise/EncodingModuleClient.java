package com.directi.training.dip.exercise;

import java.io.IOException;

public class EncodingModuleClient
{
    public static void main(String[] args) throws Exception
    {
        EncodingModule module = new EncodingModule();

        // Encode fichier vers fichier
        DataSource fileSource = new FileDataSource("beforeEncryption.txt");
        DataDestination fileDest = new FileDataDestination("afterEncryption.txt");
        module.encode(fileSource, fileDest);

        // Encode réseau vers base de données
        DataSource networkSource = new NetworkDataSource("http://myfirstappwith.appspot.com/index.html");
        DataDestination dbDest = new DatabaseDestination(new MyDatabase());
        module.encode(networkSource, dbDest);
    }
}

