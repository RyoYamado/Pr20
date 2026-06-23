package com.example.pr20;

import android.app.Application;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

public class App extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        FirebaseOptions options = new FirebaseOptions.Builder()
                .setApplicationId("1:629274419285:android:426ed67e4a69dfbf96b4dc")
                .setApiKey("AIzaSyBrLS-vYHPnyTTOLv5Tsreucm5RhSKNW9E")
                .setProjectId("tooga-9dd45")
                .setDatabaseUrl("https://tooga-9dd45-default-rtdb.firebaseio.com")
                .build();
        FirebaseApp.initializeApp(this, options);
    }
}
