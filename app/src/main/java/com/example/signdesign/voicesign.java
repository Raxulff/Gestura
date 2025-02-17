package com.example.signdesign;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;
import androidx.core.content.FileProvider;

import android.graphics.Canvas;
import android.provider.MediaStore;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class voicesign extends AppCompatActivity
{
    ImageView image;
    Button b14;
    BitmapDrawable drawable;
    Bitmap bitmap;
    private static final String IMAGE_NAME = "mic";
    Map<String, Integer> map = new HashMap<>();
    @RequiresApi(api = Build.VERSION_CODES.P)
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voicesign);

        image = findViewById(R.id.imageView3);
        b14 = findViewById(R.id.button14);




        getSupportActionBar().hide();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);


        map.put("afternoon",R.drawable.afternoon);map.put("all",R.drawable.all);map.put("april",R.drawable.april);
        map.put("both",R.drawable.both);map.put("bowling",R.drawable.bowling);map.put("brisk",R.drawable.brisk);
        map.put("clear skies",R.drawable.clear_skies);map.put("cloudy",R.drawable.cloudy);map.put("cold",R.drawable.cold);
        map.put("cool",R.drawable.cool);
        map.put("dance",R.drawable.dance);map.put("december",R.drawable.december);map.put("degrees",R.drawable.degrees);
        map.put("each",R.drawable.each);map.put("early",R.drawable.early);map.put("enjoy",R.drawable.enjoy);
        map.put("evening",R.drawable.evening);map.put("everyday",R.drawable.everyday);map.put("everyone",R.drawable.everyone);
        map.put("father",R.drawable.father);map.put("february",R.drawable.february);map.put("few",R.drawable.few);
        map.put("fine",R.drawable.fine);map.put("friday",R.drawable.friday);
        map.put("game",R.drawable.game);map.put("ghost",R.drawable.ghost);map.put("goodbye",R.drawable.goodbye);
        map.put("grow up",R.drawable.grow_up);
        map.put("he",R.drawable.he);map.put("hello",R.drawable.hello);map.put("help",R.drawable.help);
        map.put("her",R.drawable.her);map.put("hi",R.drawable.hi);map.put("him",R.drawable.him);
        map.put("hot",R.drawable.hot);map.put("hour",R.drawable.hour);map.put("how",R.drawable.how);map.put("humid",R.drawable.humid);
        map.put("love you",R.drawable.i_love_you);map.put("ice",R.drawable.ice);map.put("isolated",R.drawable.isolated);
        map.put("it",R.drawable.it);map.put("july",R.drawable.july);map.put("kids",R.drawable.kids);
        map.put("late",R.drawable.late);map.put("love",R.drawable.love);map.put("many",R.drawable.many);map.put("march",R.drawable.march);
        map.put("marry",R.drawable.marry);map.put("me",R.drawable.me);map.put("midnight",R.drawable.midnight);
        map.put("monday",R.drawable.monday);map.put("monthly",R.drawable.monthly);map.put("morning",R.drawable.morning);
        map.put("my",R.drawable.my);map.put("next week",R.drawable.next_week);map.put("night",R.drawable.night);
        map.put("none",R.drawable.none);map.put("noon",R.drawable.noon);map.put("nothing",R.drawable.nothing);
        map.put("november",R.drawable.november);map.put("our",R.drawable.our);map.put("rain",R.drawable.rain);
        map.put("rainbow",R.drawable.rainbow);map.put("saturday",R.drawable.saturday);map.put("second",R.drawable.second);
        map.put("siblings",R.drawable.siblings);map.put("slippery",R.drawable.slippery);map.put("smog",R.drawable.smog);
        map.put("some",R.drawable.some);map.put("something",R.drawable.something);map.put("soon",R.drawable.soon);
        map.put("sorry",R.drawable.sorry);map.put("spring",R.drawable.spring);map.put("summer",R.drawable.summer);
        map.put("sun",R.drawable.sun);map.put("sunday",R.drawable.sunday);map.put("sunrise",R.drawable.sunrise);
        map.put("sunset",R.drawable.sunset);map.put("temperature",R.drawable.temperature);map.put("thank you",R.drawable.thank_you);
        map.put("their",R.drawable.their);map.put("them",R.drawable.them);map.put("thunder",R.drawable.thunder);
        map.put("thursday",R.drawable.thursday);map.put("tiger",R.drawable.tiger);map.put("time",R.drawable.time);
        map.put("today",R.drawable.today);map.put("tuesday",R.drawable.tuesday);map.put("we",R.drawable.we);
        map.put("weather",R.drawable.weather);map.put("wednesday",R.drawable.wednesday);map.put("weekend",R.drawable.weekend);
        map.put("what",R.drawable.what);map.put("which",R.drawable.which);map.put("who",R.drawable.who);
        map.put("winter",R.drawable.winter);map.put("yourself",R.drawable.yourself);map.put("young",R.drawable.young);
        map.put("what",R.drawable.what);map.put("which",R.drawable.which);map.put("who",R.drawable.who);



        ImageView im = findViewById(R.id.imageView3);
        EditText e1 = findViewById(R.id.editTextTextPersonName8);
        Intent intent = getIntent();
        String s1 = intent.getStringExtra("img");
        e1.setText(s1);
        System.out.println(s1);
        if(!map.containsKey(s1))
            im.setImageResource(R.drawable.workin);
        else
            loadGif(im,s1);
        b14.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Resources resources = getResources();
                int resourceId = resources.getIdentifier(s1, "drawable", getPackageName());
                shareImage(resourceId);
            }
        });
    }

    //image to next page
    @RequiresApi(api = Build.VERSION_CODES.P)
    private void loadGif(ImageView iv,String img)
    {

        try {
            ImageDecoder.Source source =
                    ImageDecoder.createSource(getResources(), map.get(img));

            Drawable drawable = ImageDecoder.decodeDrawable(source);
            iv.setImageDrawable(drawable);

            if (drawable instanceof AnimatedImageDrawable) {
                ((AnimatedImageDrawable) drawable).start();
                Toast.makeText(getApplicationContext(),
                        "Animation started",
                        Toast.LENGTH_LONG).show();
            }

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(),
                    "IOException: \n" + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }

    }

//share...

    private void shareImage(int resourceId) {
        Drawable drawable = getResources().getDrawable(resourceId);

        // Convert the drawable image to a JPEG file
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            Canvas canvas = new Canvas(bitmap);
            drawable.draw(canvas);
        }

        File outputFile = new File(getCacheDir(), "image.jpg");
        try (FileOutputStream outStream = new FileOutputStream(outputFile)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outStream);
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), "Failed to share image", Toast.LENGTH_SHORT).show();
            return;
        }

        // Share the JPEG image with external apps
        Uri imageUri = FileProvider.getUriForFile(this, "com.example.signdesign.fileprovider", outputFile);
        Intent shareIntent = ShareCompat.IntentBuilder.from(this)
                .setType("image/jpeg")
                .setStream(imageUri)
                .setChooserTitle("Share Image")
                .createChooserIntent()
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        startActivity(shareIntent);
    }





}