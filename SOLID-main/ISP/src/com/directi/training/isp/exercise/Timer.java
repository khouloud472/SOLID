package com.directi.training.isp.exercise;

public class Timer
{
    public void register(long timeOut, TimerListener listener)
    {
        java.util.Timer timerUtility = new java.util.Timer();
        timerUtility.schedule(new java.util.TimerTask() {
            @Override
            public void run() {
                listener.timeOutCallback();
            }
        }, timeOut);
    }
}
