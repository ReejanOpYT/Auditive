package com.auditive.app;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class CustomBackgroundActivity extends Activity {
    private static final int REQ_PICK = 9001;

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        if (i == REQ_PICK && i2 == -1 && intent != null && (data = intent.getData()) != null) {
            try {
                getContentResolver().takePersistableUriPermission(data, 1);
            } catch (Throwable th) {
            }
            SharedPreferences.Editor editorEdit = getSharedPreferences("auditive_custom_bg", 0).edit();
            editorEdit.putString("uri", data.toString());
            editorEdit.apply();
            CustomBackground.apply(this);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType("image/*");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
        intent.addFlags(65);
        try {
            startActivityForResult(intent, REQ_PICK);
        } catch (Throwable th) {
            finish();
        }
    }
}
