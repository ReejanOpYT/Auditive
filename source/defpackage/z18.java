package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z18 extends lt5 {
    public final Context a;
    public final /* synthetic */ hn2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z18(hn2 hn2Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = hn2Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = in2.a;
        hn2 hn2Var = this.b;
        Context context = this.a;
        int iB = hn2Var.b(context, i2);
        int i3 = mn2.c;
        if (iB == 1 || iB == 2 || iB == 3 || iB == 9) {
            Intent intentA = hn2Var.a(iB, context, "n");
            hn2Var.f(context, iB, intentA == null ? null : PendingIntent.getActivity(context, 0, intentA, 201326592));
        }
    }
}
