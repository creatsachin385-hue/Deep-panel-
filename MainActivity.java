package com.rtzene.app;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    private SharedPreferences prefs;
    private TextView tabAim, tabVisual, tabBrutal;
    private LinearLayout contentAim, contentVisual, contentBrutal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("rt_zene_prefs", MODE_PRIVATE);

        tabAim = findViewById(R.id.tab_aim);
        tabVisual = findViewById(R.id.tab_visual);
        tabBrutal = findViewById(R.id.tab_brutal);

        contentAim = findViewById(R.id.content_aim);
        contentVisual = findViewById(R.id.content_visual);
        contentBrutal = findViewById(R.id.content_brutal);

        setupTabs();
        setupSliders();
        setupToggles();
    }

    private void setupTabs() {
        View.OnClickListener listener = v -> {
            // Reset all tabs
            contentAim.setVisibility(View.GONE);
            contentVisual.setVisibility(View.GONE);
            contentBrutal.setVisibility(View.GONE);

            tabAim.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabAim.setTextColor(Color.parseColor("#888888"));
            tabVisual.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabVisual.setTextColor(Color.parseColor("#888888"));
            tabBrutal.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabBrutal.setTextColor(Color.parseColor("#888888"));

            // Activate selected tab
            if (v.getId() == R.id.tab_aim) {
                contentAim.setVisibility(View.VISIBLE);
                tabAim.setBackgroundResource(R.drawable.bg_tab_active);
                tabAim.setTextColor(Color.WHITE);
            } else if (v.getId() == R.id.tab_visual) {
                contentVisual.setVisibility(View.VISIBLE);
                tabVisual.setBackgroundResource(R.drawable.bg_tab_active);
                tabVisual.setTextColor(Color.WHITE);
            } else if (v.getId() == R.id.tab_brutal) {
                contentBrutal.setVisibility(View.VISIBLE);
                tabBrutal.setBackgroundResource(R.drawable.bg_tab_active);
                tabBrutal.setTextColor(Color.WHITE);
            }
        };

        tabAim.setOnClickListener(listener);
        tabVisual.setOnClickListener(listener);
        tabBrutal.setOnClickListener(listener);
    }

    private void setupSliders() {
        setupSlider(R.id.seek_aimfov, R.id.txt_aimfov_val, "aimfov", 120);
        setupSlider(R.id.seek_spinbot, R.id.txt_spinbot_val, "spinbot", 360);
        setupSlider(R.id.seek_fastfire, R.id.txt_fastfire_val, "fastfire", 290);
    }

    private void setupSlider(int seekId, int textId, String prefKey, int defaultVal) {
        SeekBar seekBar = findViewById(seekId);
        TextView textView = findViewById(textId);

        int savedVal = prefs.getInt(prefKey, defaultVal);
        seekBar.setProgress(savedVal);
        textView.setText(String.valueOf(savedVal));

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                textView.setText(String.valueOf(progress));
                prefs.edit().putInt(prefKey, progress).apply();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void setupToggles() {
        bindToggle(R.id.sw_hook_adb, "hook_adb");
        bindToggle(R.id.sw_no_recoil, "no_recoil");
        bindToggle(R.id.sw_no_reload, "no_reload");
        bindToggle(R.id.sw_ignore_knock, "ignore_knock");

        bindToggle(R.id.sw_esp_line, "esp_line");
        bindToggle(R.id.sw_esp_box, "esp_box");
        bindToggle(R.id.sw_esp_fill, "esp_fill");
        bindToggle(R.id.sw_esp_name, "esp_name");
        bindToggle(R.id.sw_esp_health, "esp_health");
        bindToggle(R.id.sw_esp_skel, "esp_skel");
        bindToggle(R.id.sw_esp_mini, "esp_mini");
        bindToggle(R.id.sw_streamer, "streamer");

        bindToggle(R.id.sw_fly_hack, "fly_hack");
        bindToggle(R.id.sw_enemypull, "enemypull");
    }

    private void bindToggle(int viewId, String prefKey) {
        SwitchCompat sw = findViewById(viewId);
        sw.setChecked(prefs.getBoolean(prefKey, false));
        sw.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean(prefKey, isChecked).apply();
        });
    }
    }
