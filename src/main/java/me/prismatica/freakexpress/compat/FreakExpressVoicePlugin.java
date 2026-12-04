package me.prismatica.freakexpress.compat;

import de.maxhenkel.voicechat.api.VoicechatApi;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import de.maxhenkel.voicechat.api.events.CreateGroupEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.JoinGroupEvent;
import de.maxhenkel.voicechat.api.events.VoicechatServerStartedEvent;

import me.prismatica.freakexpress.FreakExpress;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.UUID;


public class FreakExpressVoicePlugin implements VoicechatPlugin {


    @Override
    public String getPluginId() {
        return FreakExpress.MOD_ID;
    }

    @Override
    public void initialize(VoicechatApi api) {
        VoicechatServerApi serverApi = SERVER_API;
//        if(serverApi!=null){
//        serverApi.registerAudioListener((conncet)->{
//
//        });}
        VoicechatPlugin.super.initialize(api);


    }
    @Nullable
    public static VoicechatServerApi SERVER_API;


    public static HashMap<Integer, UUID> CHANNELLIST = new HashMap<>();
    public static HashMap<Text, UUID> NAMELIST = new HashMap<>();


    @Override
    public void registerEvents(EventRegistration registration) {
        registration.registerEvent(VoicechatServerStartedEvent.class, this::onServerStarted,100);
        registration.registerEvent(CreateGroupEvent.class,this::createGroup);
        registration.registerEvent(JoinGroupEvent.class,this::joinGroup);

    }

    private  void createGroup(CreateGroupEvent event){


    }
    private  void joinGroup(JoinGroupEvent event){


    }

    private void onServerStarted(VoicechatServerStartedEvent event) {


    }
}
