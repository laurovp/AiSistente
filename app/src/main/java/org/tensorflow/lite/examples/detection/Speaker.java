

//Esta clase no se está usando, se está revisando para ver si algo ayuda a mejorar la clase TextoAvoz, sin emmbargo la otra ya funciona correctamente.


package org.tensorflow.lite.examples.detection;

/**
 *    Developer: Lauro Velázquez Pantoja
 *    Email: laurovp@me.com
 *    Project Code-Name: AiSistente V 1.0
 *    Date: 2025/08/10
 *    Function: Sample function to speak with text to speak.
 **/


import android.media.AudioManager;
import android.speech.tts.TextToSpeech;
import android.content.Context;
import java.util.Locale;
import java.util.HashMap;

public class Speaker implements TextToSpeech.OnInitListener {
    private TextToSpeech tts;
    private boolean ready = false;
    private boolean allowed = false;

    public Speaker(Context context){
        tts = new TextToSpeech(context, this);
    }

    public boolean isAllowed(){
        return allowed;
    }

    public void allow(boolean allowed){
        this.allowed = allowed;
    }

    @Override
    public void onInit(int status) {
        if(status == TextToSpeech.SUCCESS){
            // Change this to match your
            // locale
            //tts.setLanguage(Locale.US);
            tts.setLanguage(new Locale("es", "MX"));
            ready = true;
        }else{
            ready = false;
        }

    }

    public void speak(String text){
        // Speak only if the TTS is ready
        // and the user has allowed speech

        if(ready && allowed) {
            HashMap<String, String> hash = new HashMap<String,String>();
            hash.put(TextToSpeech.Engine.KEY_PARAM_STREAM,
                    String.valueOf(AudioManager.STREAM_NOTIFICATION));
            tts.speak(text, TextToSpeech.QUEUE_ADD, hash);
        }

    }

    public void pause(int duration){
        tts.playSilence(duration, TextToSpeech.QUEUE_ADD, null);
    }


// Free up resources
    public void destroy(){
        tts.shutdown();
    }

}
