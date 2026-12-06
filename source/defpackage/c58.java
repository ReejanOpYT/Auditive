package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c58 extends lt5 {
    public final /* synthetic */ v20 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c58(v20 v20Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = v20Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        r28 r28Var;
        v20 v20Var = this.a;
        int i = v20Var.x.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (r28Var = (r28) message.obj) != null) {
                synchronized (r28Var) {
                    r28Var.a = null;
                }
                v20 v20Var2 = r28Var.c;
                synchronized (v20Var2.l) {
                    v20Var2.l.remove(r28Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !v20Var.n()) {
            r28 r28Var2 = (r28) message.obj;
            if (r28Var2 != null) {
                synchronized (r28Var2) {
                    r28Var2.a = null;
                }
                v20 v20Var3 = r28Var2.c;
                synchronized (v20Var3.l) {
                    v20Var3.l.remove(r28Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            v20Var.u = new dv0(message.arg2, null, null);
            if (!v20Var.v && !TextUtils.isEmpty(v20Var.j()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(v20Var.j());
                    if (!v20Var.v) {
                        v20Var.t(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            dv0 dv0Var = v20Var.u;
            if (dv0Var == null) {
                dv0Var = new dv0(8, null, null);
            }
            v20Var.j.r(dv0Var);
            v20Var.o(dv0Var);
            return;
        }
        if (i4 == 5) {
            dv0 dv0Var2 = v20Var.u;
            if (dv0Var2 == null) {
                dv0Var2 = new dv0(8, null, null);
            }
            v20Var.j.r(dv0Var2);
            v20Var.o(dv0Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            dv0 dv0Var3 = new dv0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            v20Var.j.r(dv0Var3);
            v20Var.o(dv0Var3);
            return;
        }
        if (i4 == 6) {
            v20Var.t(5, null);
            dx6 dx6Var = v20Var.o;
            if (dx6Var != null) {
                ((jn2) dx6Var.m).e(message.arg2);
            }
            System.currentTimeMillis();
            v20Var.s(5, 1, null);
            return;
        }
        if (i4 == 2 && !v20Var.m()) {
            r28 r28Var3 = (r28) message.obj;
            if (r28Var3 != null) {
                synchronized (r28Var3) {
                    r28Var3.a = null;
                }
                v20 v20Var4 = r28Var3.c;
                synchronized (v20Var4.l) {
                    v20Var4.l.remove(r28Var3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", ph7.e(i5, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i5).length() + 34)), new Exception());
            return;
        }
        r28 r28Var4 = (r28) message.obj;
        synchronized (r28Var4) {
            try {
                bool = r28Var4.a;
                if (r28Var4.b) {
                    String string = r28Var4.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            v20 v20Var5 = r28Var4.f;
            int i6 = r28Var4.d;
            if (i6 != 0) {
                v20Var5.t(1, null);
                Bundle bundle = r28Var4.e;
                r28Var4.b(new dv0(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!r28Var4.a()) {
                v20Var5.t(1, null);
                r28Var4.b(new dv0(8, null, null));
            }
        }
        synchronized (r28Var4) {
            r28Var4.b = true;
        }
        synchronized (r28Var4) {
            r28Var4.a = null;
        }
        v20 v20Var6 = r28Var4.c;
        synchronized (v20Var6.l) {
            v20Var6.l.remove(r28Var4);
        }
    }
}
