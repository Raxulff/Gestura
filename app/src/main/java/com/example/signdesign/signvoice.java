package com.example.signdesign;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class signvoice extends AppCompatActivity {

    private static final String AUTHORITY = "com.example.signdesign.fileprovider";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signvoice);
        EditText message_key = findViewById(R.id.editTextTextPersonName7);
        Button b9 = findViewById(R.id.button12);
        getSupportActionBar().hide();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        Intent intent = getIntent();
        // receive the value by getStringExtra() method and
        // key must be the same which is sent by the first activity
        String str = intent.getStringExtra("message_key");
        // display the string into textView
        message_key.setText(str);
        b9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareAudioFile(str);
            }
        });
        // Share audio file
    }

    private void shareAudioFile(String resourceName) {
        // Copy the audio file to external cache directory
        Resources resources = getResources();
        int resourceId = resources.getIdentifier(resourceName, "raw", getPackageName());

        if (resourceId == 0) {
            Toast.makeText(this, "Invalid resource name", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            InputStream inputStream = getResources().openRawResource(resourceId);
            File audioFile = copyAudioToExternalStorage(inputStream, "audio.mp3");

            if (audioFile != null) {
                // Generate a content:// URI for the file using FileProvider
                Uri contentUri = FileProvider.getUriForFile(this, AUTHORITY, audioFile);

                // Create an intent to share the audio file
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("audio/mp3");
                shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
                shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                // Start the activity to share the audio file
                startActivity(Intent.createChooser(shareIntent, "Share Audio"));
            } else {
                Toast.makeText(this, "Failed to copy audio file", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to share audio file", Toast.LENGTH_SHORT).show();
        }
    }

    private File copyAudioToExternalStorage(InputStream inputStream, String fileName) throws IOException {
        File storageDir = getExternalCacheDir();
        File audioFile = new File(storageDir, fileName);

        OutputStream outputStream = new FileOutputStream(audioFile);

        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, bytesRead);
        }

        outputStream.close();
        inputStream.close();

        return audioFile;
    }
}
