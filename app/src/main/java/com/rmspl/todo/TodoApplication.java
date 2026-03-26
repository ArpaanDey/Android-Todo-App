package com.rmspl.todo;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class TodoApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        LanguageManager languageManager = new LanguageManager(this);
        String lang = languageManager.getLang();
        LocaleListCompat appLocales = LocaleListCompat.forLanguageTags(lang);
        AppCompatDelegate.setApplicationLocales(appLocales);
    }
}
