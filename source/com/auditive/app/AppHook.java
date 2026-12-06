package com.auditive.app;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class AppHook {
    public static volatile Context ctx;

    private AppHook() {
    }

    public static void init(Context context) {
        if (context != null) {
            try {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                ctx = context;
            } catch (Throwable th) {
            }
        }
    }

    public static Object open() {
        try {
            Context context = ctx;
            if (context != null) {
                Intent intent = new Intent();
                intent.setClassName(context.getPackageName(), "com.auditive.app.RecentlyPlayedActivity");
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
        } catch (Throwable th) {
        }
        try {
            return Class.forName("kotlin.Unit").getField("a").get(null);
        } catch (Throwable th2) {
            return null;
        }
    }
}
