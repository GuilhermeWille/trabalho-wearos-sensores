package com.example.listadetarefas;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
@SuppressLint("WearRecents")
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        android.media.AudioManager am = (android.media.AudioManager) getSystemService(Context.AUDIO_SERVICE);
        am.registerAudioDeviceCallback(new android.media.AudioDeviceCallback(){
            @Override
            public void onAudioDevicesAdded(android.media.AudioDeviceInfo[] addedDevices){
                if(audioOutputAvailable(AudioDeviceInfo.TYPE_BLUETOOTH_A2DP)){
                    android.util.Log.d("TRABALHO_DOMA", "Fone Bluetooth Detectado!");
                }else {
                    android.util.Log.d("TRABALHO_DOMA", "Status: Nenhum alto-falante interno encontrado.");
                }
            }
        }, null);

        android.widget.Button btnConfig = findViewById(R.id.btnAudio);
        btnConfig.setOnClickListener(new android.view.View.OnClickListener() {

            @Override
            public void onClick(android.view.View v) {
                android.content.Intent intent = new android.content.Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS);
                intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK | android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK);
                intent.putExtra("EXTRA_CONNECTION_ONLY", true);
                intent.putExtra("EXTRA_CLOSE_ON_CONNECT", true);
                startActivity(intent);
            }
        });

    }

    private boolean audioOutputAvailable(int type){
        if(!getPackageManager().hasSystemFeature(PackageManager.FEATURE_AUDIO_OUTPUT))
            return false;

        android.media.AudioManager audioManager = (android.media.AudioManager) getSystemService(Context.AUDIO_SERVICE);
        android.media.AudioDeviceInfo[] devices = audioManager.getDevices(AudioManager.GET_DEVICES_OUTPUTS);

        for (android.media.AudioDeviceInfo device : devices){
            if(device.getType() == type) return true;
        }

        return false;
    }

    private void verificarDispositivo(){
        boolean temAutoFalante = audioOutputAvailable(android.media.AudioDeviceInfo.TYPE_BUILTIN_SPEAKER);
        boolean temBluetooth = audioOutputAvailable(android.media.AudioDeviceInfo.TYPE_BLUETOOTH_A2DP);

        android.util.Log.d("TRABALHO", "Auto-falante: " + temAutoFalante);
    }
}