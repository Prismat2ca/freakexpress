package me.prismatica.freakexpress.compat;

import de.maxhenkel.voicechat.api.VoicechatApi;
import de.maxhenkel.voicechat.api.VoicechatConnection;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import de.maxhenkel.voicechat.api.events.*;

import me.prismatica.freakexpress.FreakExpress;
import me.prismatica.freakexpress.effect.ModEffects;
import net.minecraft.entity.LivingEntity;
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





    @Override
    public void registerEvents(EventRegistration registration) {
        //registration.registerEvent(VoicechatServerStartedEvent.class, this::onServerStarted,100);
        registration.registerEvent(MicrophonePacketEvent.class, this::onMicPacket);

    }

    private  void createGroup(CreateGroupEvent event){


    }
    private  void joinGroup(JoinGroupEvent event){


    }

    private void onServerStarted(VoicechatServerStartedEvent event) {


    }

    private void onMicPacket(MicrophonePacketEvent event) {
        VoicechatConnection senderConnection = event.getSenderConnection();
        if (senderConnection == null) {return;}
        if(senderConnection.getPlayer() instanceof LivingEntity player){
            if(player.hasStatusEffect(ModEffects.MUTE)){
                return;
            }
        }

    }
}
