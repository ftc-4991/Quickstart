package org.firstinspires.ftc.util.logging;

import com.google.gson.Gson;
import com.qualcomm.robotcore.hardware.HardwareMap;

import Ori.Coval.Logging.AutoLogManager;
import Ori.Coval.Logging.Logger.KoalaLog;

public class Logger {
    private static final Gson gson = new Gson();
    public static <T> void log(String name, T object, boolean post){
        String json = gson.toJson(object);
        KoalaLog.log(name, json, post);
    }

    public static <T> void log(String name, T object){
        String json = gson.toJson(object);
        KoalaLog.log(name, json, true);
    }

    public static void init(HardwareMap hardwareMap) {
        KoalaLog.setup(hardwareMap);
    }

    public static void periodic(){
        AutoLogManager.periodic();
    }
}
