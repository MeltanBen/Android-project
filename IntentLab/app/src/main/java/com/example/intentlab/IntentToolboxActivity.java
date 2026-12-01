package com.example.intentlab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class IntentToolboxActivity  extends AppCompatActivity {

    private void safeStart(Intent intent){
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "未找到可以处理该操作的应用", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intent_toolbox);
        Button web = findViewById(R.id.btnWeb);
        Button dial = findViewById(R.id.btnDial);
        Button sms = findViewById(R.id.btnSms);
        Button map = findViewById(R.id.btnMap);
        Button email = findViewById(R.id.btnEmail);
        Button share = findViewById(R.id.btnShare);
        Button setting = findViewById(R.id.btnSettings);
        web.setOnClickListener(v->{
            safeStart(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.fjnu.edu.cn")));
        });
        dial.setOnClickListener(v->{
            safeStart(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:12345678910")));
        });
        sms.setOnClickListener(v->{
            Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:10086"));
            i.putExtra("sms_body", "你好");
            safeStart(i);
        });
        map.setOnClickListener(v->{
            safeStart(new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=" + Uri.encode("福建师范大学"))));
        });
        email.setOnClickListener(v->{
            Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:test@example.com"));
            i.putExtra(Intent.EXTRA_SUBJECT, "aaa");
            i.putExtra(Intent.EXTRA_TEXT, "111111");
            safeStart(i);
        });
        share.setOnClickListener(v->{
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT, "aaa");
            startActivity(Intent.createChooser(i, "分享到"));
        });
        setting.setOnClickListener(v->{
            safeStart(new Intent(Settings.ACTION_SETTINGS));
        });

    }
}
