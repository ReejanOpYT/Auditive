package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vw {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    public vw(uz0 uz0Var, boolean z, gg2 gg2Var) {
        this.a = (byte) 4;
        this.b = z;
        this.c = vx4.I(-2, 4, v80.i);
        this.d = ua3.Y(uz0Var, null, null, new yh2((Object) gg2Var, (Object) this, (cy0) null, (byte) 20), 3);
    }

    public boolean a(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((pb4) this.d).m;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (bc1.l(((ph5) obj).a, j)) {
                break;
            }
            i++;
        }
        ph5 ph5Var = (ph5) obj;
        if (ph5Var != null) {
            return ph5Var.h;
        }
        return false;
    }

    public void b() {
        ((c90) this.c).c(new CancellationException("onBack cancelled"), true);
        ((rt6) this.d).e(null);
    }

    public n01 c() {
        zk0 zk0Var = (zk0) this.d;
        int i = zk0Var.b;
        int i2 = zk0Var.c;
        if (i < i2) {
            return n01.m;
        }
        return i > i2 ? n01.i : n01.n;
    }

    public void d() {
        if (this.b) {
            ((s57) this.d).n((b77) this.c);
        }
    }

    public void e(boolean z) {
        uw uwVar = (uw) this.d;
        Context context = (Context) this.c;
        if (z && !this.b) {
            context.registerReceiver(uwVar, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.b = true;
        } else {
            if (z || !this.b) {
                return;
            }
            context.unregisterReceiver(uwVar);
            this.b = false;
        }
    }

    public long f(b67 b67Var, long j, boolean z, cr4 cr4Var) {
        s57 s57Var = (s57) this.d;
        long jV = s57Var.v(b67Var, j, z, false, cr4Var, false, null);
        if (!b77.a(jV, (b77) this.c)) {
            this.b = false;
        }
        s57Var.r(b77.c(jV) ? wo2.n : wo2.m);
        return jV;
    }

    public void g(h88 h88Var) {
        synchronized (this.c) {
            try {
                ArrayDeque arrayDeque = (ArrayDeque) this.d;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.d = arrayDeque;
                }
                arrayDeque.add(h88Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(sc0 sc0Var) {
        h88 h88Var;
        synchronized (this.c) {
            if (((ArrayDeque) this.d) != null && !this.b) {
                this.b = true;
                while (true) {
                    synchronized (this.c) {
                        try {
                            h88Var = (h88) ((ArrayDeque) this.d).poll();
                            if (h88Var == null) {
                                this.b = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    h88Var.a(sc0Var);
                }
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 5:
                return "SingleSelectionLayout(isStartHandle=" + this.b + ", crossed=" + c() + ", info=\n\t" + ((zk0) this.d) + ")";
            default:
                return super.toString();
        }
    }

    public vw(ju3 ju3Var, pb4 pb4Var) {
        this.a = (byte) 2;
        this.c = ju3Var;
        this.d = pb4Var;
    }

    public vw(Context context, Handler handler, ly1 ly1Var) {
        this.a = (byte) 0;
        this.c = context.getApplicationContext();
        this.d = new uw(this, handler, ly1Var);
    }

    public vw() {
        this.a = (byte) 7;
        this.c = new Object();
    }

    public vw(boolean z, p86 p86Var, zk0 zk0Var) {
        this.a = (byte) 5;
        this.b = z;
        this.c = p86Var;
        this.d = zk0Var;
    }

    public vw(s57 s57Var) {
        this.a = (byte) 6;
        this.d = s57Var;
        this.b = true;
    }
}
