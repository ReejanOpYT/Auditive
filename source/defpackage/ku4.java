package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ku4 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public byte i;
    public ts0 k;
    public byte l;
    public int m;
    public boolean n;
    public Bundle p;
    public String r;
    public final boolean s;
    public final Notification t;
    public final ArrayList u;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean j = true;
    public boolean o = false;
    public boolean q = false;

    public ku4(Context context, String str) {
        Notification notification = new Notification();
        this.t = notification;
        this.a = context;
        this.r = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.i = (byte) 0;
        this.u = new ArrayList();
        this.s = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, PendingIntent pendingIntent, String str) {
        this.b.add(new gu4(i == 0 ? null : IconCompat.a(i), str, pendingIntent, new Bundle(), null, true, true));
    }

    public final Notification b() {
        Bundle bundle;
        String strO;
        dm0 dm0Var = new dm0(this);
        ku4 ku4Var = (ku4) dm0Var.n;
        ts0 ts0Var = ku4Var.k;
        if (ts0Var != null) {
            ts0Var.g(dm0Var);
        }
        Notification notificationBuild = ((Notification.Builder) dm0Var.m).build();
        if (ts0Var != null) {
            ku4Var.k.getClass();
        }
        if (ts0Var != null && (bundle = notificationBuild.extras) != null && (strO = ts0Var.o()) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strO);
        }
        return notificationBuild;
    }

    public final void d(int i, boolean z) {
        Notification notification = this.t;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public final void e(ts0 ts0Var) {
        if (this.k != ts0Var) {
            this.k = ts0Var;
            if (((ku4) ts0Var.i) != this) {
                ts0Var.i = this;
                e(ts0Var);
            }
        }
    }
}
