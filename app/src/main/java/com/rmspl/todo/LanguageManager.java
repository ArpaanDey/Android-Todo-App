package com.rmspl.todo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class LanguageManager {

    private final Context context;
    private final SharedPreferences sharedPreferences;

    public LanguageManager(Context context) {
        this.context = context;
        this.sharedPreferences = context.getSharedPreferences("LANG_PREF", Context.MODE_PRIVATE);
    }

    public void showLanguageDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View view = LayoutInflater.from(context).inflate(R.layout.language_dialog, null);
        builder.setView(view);

        RadioGroup langGroup = view.findViewById(R.id.langGroup);
        RadioButton rbEnglish = view.findViewById(R.id.rbEnglish);
        RadioButton rbHindi = view.findViewById(R.id.rbHindi);
        Button btnOk = view.findViewById(R.id.btnOk);
        Button btnCancel = view.findViewById(R.id.btnCancel);
        ProgressBar progressBar = view.findViewById(R.id.progressBar);
        LinearLayout contentLayout = view.findViewById(R.id.contentLayout);

        String currentLang = getLang();
        if (currentLang.equals("hi")) {
            rbHindi.setChecked(true);
        } else {
            rbEnglish.setChecked(true);
        }

        AlertDialog dialog = builder.create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        btnOk.setOnClickListener(v -> {
            int selectedId = langGroup.getCheckedRadioButtonId();
            String lang = (selectedId == R.id.rbHindi) ? "hi" : "en";

            // Show loading
            if (contentLayout != null) contentLayout.setVisibility(View.GONE);
            if (progressBar != null) progressBar.setVisibility(View.VISIBLE);
            dialog.setCancelable(false);

            // Delay to show loading animation
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                setLang(lang);
                updateResource(lang);
                dialog.dismiss();
            }, 1500); // 1.5 seconds loading
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    public void setLang(String lang) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("Selected_Language", lang);
        editor.apply();
    }

    public String getLang() {
        return sharedPreferences.getString("Selected_Language", "en");
    }

    public void updateResource(String code) {
        LocaleListCompat appLocales = LocaleListCompat.forLanguageTags(code);
        AppCompatDelegate.setApplicationLocales(appLocales);
    }
}
