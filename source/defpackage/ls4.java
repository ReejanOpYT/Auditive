package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ls4 implements ox4 {
    public static ls4 q;
    public final /* synthetic */ byte i;
    public int m;
    public final Object n;
    public Serializable o;
    public Object p;

    public ls4(Context context) {
        this.i = (byte) 0;
        this.n = new Handler(Looper.getMainLooper());
        this.o = new CopyOnWriteArrayList();
        this.p = new Object();
        this.m = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new pn(this, (byte) 5), intentFilter);
    }

    public static synchronized ls4 b(Context context) {
        ls4 ls4Var;
        ls4Var = q;
        if (ls4Var == null) {
            ls4Var = new ls4(context);
            q = ls4Var;
        }
        return ls4Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0043  */
    @Override // defpackage.ox4
    public void a(Object obj) {
        xn0 xn0Var;
        g88 g88Var = (g88) this.n;
        String str = (String) this.o;
        int i = this.m;
        SharedPreferences sharedPreferences = (SharedPreferences) this.p;
        Bundle bundle = (Bundle) obj;
        ab6 ab6Var = g88Var.a;
        fd1.o(ab6Var);
        e68 e68Var = g88Var.b;
        if (i == 3) {
            t48 t48Var = g88Var.c;
            xn0Var = new xn0();
            xn0Var.m = g88Var;
            xn0Var.n = t48Var;
            xn0Var.i = str;
            xn0Var.p = new vc8(xn0Var);
            ab6Var.a(new vc8(xn0Var));
            if (e68Var != null) {
                q88 q88Var = new q88(xn0Var, (byte) 1);
                e68.g.b("register callback = %s", q88Var);
                fd1.l();
                e68Var.b.add(q88Var);
            }
        } else if (i == 2) {
            i = 2;
            t48 t48Var2 = g88Var.c;
            xn0Var = new xn0();
            xn0Var.m = g88Var;
            xn0Var.n = t48Var2;
            xn0Var.i = str;
            xn0Var.p = new vc8(xn0Var);
            ab6Var.a(new vc8(xn0Var));
            if (e68Var != null) {
                q88 q88Var2 = new q88(xn0Var, (byte) 1);
                e68.g.b("register callback = %s", q88Var2);
                fd1.l();
                e68Var.b.add(q88Var2);
            }
        }
        if (i == 1 || i == 2) {
            w88 w88Var = new w88(sharedPreferences, g88Var, g88Var.c, bundle, str);
            ab6Var.a(new w58(w88Var, (byte) 4));
            if (e68Var != null) {
                q88 q88Var3 = new q88(w88Var, (byte) 0);
                e68.g.b("register callback = %s", q88Var3);
                fd1.l();
                e68Var.b.add(q88Var3);
            }
        }
    }

    public int c() {
        int i;
        synchronized (this.p) {
            i = this.m;
        }
        return i;
    }

    public String d() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.m + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.o)[i2];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                boolean zM = ua3.m(serialDescriptor.e(), gw6.f);
                int[] iArr = (int[]) this.p;
                if (!zM) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.p)[i2]);
                    sb.append("]");
                }
            } else if (obj == nn2.y) {
                sb.append("[<debug info disabled>]");
            } else if (obj != qy2.J) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Serializable, java.lang.Object[]] */
    public void e() {
        int i = this.m * 2;
        this.o = Arrays.copyOf((Object[]) this.o, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        qr.O(0, 0, 14, (int[]) this.p, iArr);
        this.p = iArr;
    }

    public void f(int i) {
        synchronized (this.p) {
            try {
                if (this.m == i) {
                    return;
                }
                this.m = i;
                for (WeakReference weakReference : (CopyOnWriteArrayList) this.o) {
                    m61 m61Var = (m61) weakReference.get();
                    if (m61Var != null) {
                        m61Var.a(i);
                    } else {
                        ((CopyOnWriteArrayList) this.o).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.i) {
            case 1:
                return d();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, java.lang.Object[]] */
    public ls4(cd3 cd3Var) {
        this.i = (byte) 1;
        this.n = cd3Var;
        this.o = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.p = iArr;
        this.m = -1;
    }

    public /* synthetic */ ls4(g88 g88Var, String str, int i, SharedPreferences sharedPreferences) {
        this.i = (byte) 3;
        this.n = g88Var;
        this.o = str;
        this.m = i;
        this.p = sharedPreferences;
    }

    public ls4(int i, v80 v80Var, lz0 lz0Var, r72 r72Var) {
        this.i = (byte) 2;
        this.n = r72Var;
        this.m = i;
        this.o = v80Var;
        this.p = lz0Var;
    }
}
