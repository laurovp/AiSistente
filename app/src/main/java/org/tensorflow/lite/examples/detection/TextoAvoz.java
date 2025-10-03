
package org.tensorflow.lite.examples.detection;

/**
 *    Developer: Lauro Velázquez Pantoja
 *    Email: laurovp@me.com
 *    Project Code-Name: AiSistente V 1.0
 *    Date: 2025/08/10
 *    Function: Function to convert text to speech.
 **/


import android.content.Context;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

import android.speech.tts.UtteranceProgressListener;
import android.widget.Toast;


public class TextoAvoz implements TextToSpeech.OnInitListener{
    private TextToSpeech tts;
    private Context context; // Declare a variable to store the context
    private boolean isSpeaking = false;

    // Constructor that receives the context of the activity
    public TextoAvoz(Context context) {
        this.context = context;
        // Now you can use the context to initialize TextToSpeech
        tts = new TextToSpeech(context, this);
    }

    // Method required by TextToSpeech.OnInitListener
    @Override
    public void onInit(int status) {

        if (status == TextToSpeech.SUCCESS) {
            int result = tts.setLanguage(new Locale("es", "MX"));
            //if (result == TextToSpeech.LANG_MISSING_CARD || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            if (result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Handle language error
                               //Here it said this in no context
                //Toast.makeText(context, "No se encontró el idioma español.", Toast.LENGTH_SHORT).show();

            }

            // This was done to prevent him from stopping and saying something new if he is talking.
            tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
                @Override
                public void onStart(String utteranceId) {
                    isSpeaking = true; // The voice engine has started speaking
                }
                @Override
                public void onDone(String utteranceId) {
                    isSpeaking = false; // The voice engine has finished
                }
                @Override
                public void onError(String utteranceId) {
                    isSpeaking = false; //An error has occurred, but engine is no longer speaking.
                }
            });





        } else {
            // Handle initialization error
            //Toast.makeText(context, "No se logró encontrar el text to speech.", Toast.LENGTH_SHORT).show();
        }

    }


    public void hablar(String texto) {
        if (!isSpeaking) {
            if (tts != null) {
                tts.speak(texto, TextToSpeech.QUEUE_FLUSH, null);
            }
        }
    }

    public void cerrar() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }

}
