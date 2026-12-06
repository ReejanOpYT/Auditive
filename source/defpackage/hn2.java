package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.auditive.app.playback.resolve.StreamCache;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hn2 extends in2 {
    public static final Object c = new Object();
    public static final hn2 d = new hn2();

    public static AlertDialog d(Activity activity, int i, d28 d28Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(r18.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(com.auditive.app.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(com.auditive.app.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.auditive.app.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, d28Var);
        }
        String strA = r18.a(activity, i);
        if (strA != null) {
            builder.setTitle(strA);
        }
        Log.w("GoogleApiAvailability", gn4.l(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void g(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof rq2) {
                pd2 pd2Var = ((cd2) ((rq2) activity).F.m).v;
                ux6 ux6Var = new ux6();
                fd1.p(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                ux6Var.r0 = alertDialog;
                if (onCancelListener != null) {
                    ux6Var.s0 = onCancelListener;
                }
                ux6Var.o0 = false;
                ux6Var.p0 = true;
                l10 l10Var = new l10(pd2Var);
                l10Var.o = true;
                l10Var.e(0, ux6Var, str);
                l10Var.d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        wv1 wv1Var = new wv1();
        fd1.p(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        wv1Var.i = alertDialog;
        if (onCancelListener != null) {
            wv1Var.m = onCancelListener;
        }
        wv1Var.show(fragmentManager, str);
    }

    @Override // defpackage.in2
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogD = d(googleApiActivity, i, new x18(super.a(i, googleApiActivity, "d"), googleApiActivity), googleApiActivity2);
        if (alertDialogD == null) {
            return;
        }
        g(googleApiActivity, alertDialogD, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void e(Activity activity, wm3 wm3Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i, new a28(super.a(i, activity, "d"), wm3Var), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        g(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void f(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", gn4.m(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new z18(this, context).sendEmptyMessageDelayed(1, StreamCache.EXPIRY_MARGIN_MS);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i == 6 ? r18.e(context, "common_google_play_services_resolution_required_title") : r18.a(context, i);
        if (strE == null) {
            strE = context.getResources().getString(com.auditive.app.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i == 6 || i == 19) ? r18.d(context, "common_google_play_services_resolution_required_text", r18.c(context)) : r18.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        fd1.o(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        ku4 ku4Var = new ku4(context, null);
        ku4Var.o = true;
        ku4Var.d(16, true);
        ku4Var.e = ku4.c(strE);
        ju4 ju4Var = new ju4();
        ju4Var.m = ku4.c(strD);
        ku4Var.e(ju4Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = zc1.a;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            zc1.a = boolValueOf;
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            ku4Var.t.icon = i3;
            ku4Var.i = (byte) 2;
            if (zc1.J(context)) {
                ku4Var.a(com.auditive.app.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(com.auditive.app.R.string.common_open_on_phone));
            } else {
                ku4Var.g = pendingIntent;
            }
        } else {
            ku4Var.t.icon = R.drawable.stat_sys_warning;
            ku4Var.t.tickerText = ku4.c(resources.getString(com.auditive.app.R.string.common_google_play_services_notification_ticker));
            ku4Var.t.when = System.currentTimeMillis();
            ku4Var.g = pendingIntent;
            ku4Var.f = ku4.c(strD);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.auditive.app.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        ku4Var.r = "com.google.android.gms.availability";
        Notification notificationB = ku4Var.b();
        if (i == 1 || i == 2 || i == 3) {
            mn2.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationB);
    }
}
