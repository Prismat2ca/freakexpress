package me.prismatica.freakexpress.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;

public class ModConfig {
    private static final File CONFIG_FILE = new File("config/freakexpress.json");
    private static ModConfig CLASS;


    public static ModConfig getConfig(){
        if(CLASS==null){CLASS = new ModConfig();}
        return CLASS;
    }


    //variables
    public int chatDistance = 100;

    public static void read(){
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try(FileReader reader = new FileReader(CONFIG_FILE);) {
            CLASS = gson.fromJson(reader,ModConfig.class);
        }
        catch(IOException e){
            CLASS = new ModConfig();
            ModConfig.write();
            ModConfig.read();
        }
    }

    public static void write(){

        Gson gson = new Gson();
        try(FileWriter writer = new FileWriter(CONFIG_FILE);) {
            if(CLASS==null){CLASS = new ModConfig();}
            gson.toJson(CLASS,writer);
        }
        catch(IOException e){
            CLASS = new ModConfig();
            throw new RuntimeException();
        }
    }



}
