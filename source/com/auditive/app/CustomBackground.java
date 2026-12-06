package com.auditive.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.Window;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class CustomBackground {
    public static void apply(Activity activity) {
        Window window;
        InputStream inputStreamOpenInputStream;
        if (activity != null) {
            try {
                String string = activity.getSharedPreferences("auditive_custom_bg", 0).getString("uri", null);
                if (string == null || (window = activity.getWindow()) == null || (inputStreamOpenInputStream = activity.getContentResolver().openInputStream(Uri.parse(string))) == null) {
                    return;
                }
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                inputStreamOpenInputStream.close();
                if (bitmapDecodeStream != null) {
                    window.setBackgroundDrawable(new BitmapDrawable(activity.getResources(), bitmapDecodeStream));
                    window.getDecorView().setBackgroundColor(0);
                }
            } catch (Throwable th) {
            }
        }
    }
}
