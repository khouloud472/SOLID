package com.directi.training.dip.exercise;

public class DatabaseDestination implements DataDestination
{
    private final MyDatabase database;

    public DatabaseDestination(MyDatabase database) { this.database = database; }

    @Override
    public void write(String data)
    {
        database.write(data);
    }
}
