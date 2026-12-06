package com.auditive.app;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class CompatTime {
    public static String fmt(long j, String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date(j));
    }

    public static String fmtz(long j, String str, boolean z) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
        if (z) {
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }
        return simpleDateFormat.format(new Date(j));
    }

    public static int hour() {
        return Calendar.getInstance().get(11);
    }

    public static int nano() {
        return (int) ((System.currentTimeMillis() % 1000) * 1000000);
    }

    public static long sec() {
        return System.currentTimeMillis() / 1000;
    }

    public static String today(String str) {
        return fmt(System.currentTimeMillis(), str);
    }
}
