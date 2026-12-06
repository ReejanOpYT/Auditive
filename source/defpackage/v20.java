package defpackage;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v20 {
    public static final z02[] y = new z02[0];
    public volatile String a;
    public uy5 b;
    public final Context c;
    public final Looper d;
    public final p98 e;
    public final c58 f;
    public final Object g;
    public final Object h;
    public t28 i;
    public u20 j;
    public IInterface k;
    public final ArrayList l;
    public r68 m;
    public byte n;
    public final dx6 o;
    public final dx6 p;
    public final short q;
    public final String r;
    public volatile String s;
    public volatile az5 t;
    public dv0 u;
    public boolean v;
    public volatile f88 w;
    public final AtomicInteger x;

    /* JADX WARN: Multi-variable type inference failed */
    public v20(Context context, Looper looper, p98 p98Var, int i, dx6 dx6Var, dx6 dx6Var2, String str) {
        Object obj = hn2.c;
        this.a = null;
        this.g = new Object();
        this.h = new Object();
        this.l = new ArrayList();
        this.n = (byte) 1;
        this.u = null;
        this.v = false;
        this.w = null;
        this.x = new AtomicInteger(0);
        fd1.p(context, "Context must not be null");
        this.c = context;
        fd1.p(looper, "Looper must not be null");
        this.d = looper;
        this.e = p98Var;
        this.f = new c58(this, looper);
        this.q = i;
        this.o = dx6Var;
        this.p = dx6Var2;
        this.r = str;
    }

    public IInterface a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof b28 ? (b28) iInterfaceQueryLocalInterface : new b28(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 0);
    }

    public void b() {
        this.x.incrementAndGet();
        ArrayList arrayList = this.l;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    r28 r28Var = (r28) arrayList.get(i);
                    synchronized (r28Var) {
                        r28Var.a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.h) {
            this.i = null;
        }
        t(1, null);
    }

    public final void c(String str) {
        this.a = str;
        b();
    }

    public z02[] d() {
        return y;
    }

    public Bundle e() {
        return null;
    }

    public Bundle f() {
        return new Bundle();
    }

    public int g() {
        return 12451000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(d03 d03Var, Set set) {
        AttributionSource attributionSource;
        Bundle bundleF = f();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.t == null || (attributionSource = (AttributionSource) this.t.i) == null || attributionSource.getAttributionTag() == null) ? this.s : attributionSource.getAttributionTag();
        String str = attributionTag;
        short s = this.q;
        int i = in2.a;
        Scope[] scopeArr = am2.z;
        Bundle bundle = new Bundle();
        z02[] z02VarArr = am2.A;
        am2 am2Var = new am2(6, s, i, null, null, scopeArr, bundle, null, z02VarArr, z02VarArr, true, 0, false, str);
        am2Var.o = this.c.getPackageName();
        am2Var.r = bundleF;
        if (set != null) {
            am2Var.q = (Scope[]) set.toArray(new Scope[0]);
        }
        if (q()) {
            am2Var.s = new Account("<<default account>>", "com.google");
            if (d03Var != 0) {
                am2Var.p = ((h18) d03Var).e;
            }
        }
        am2Var.t = y;
        am2Var.u = d();
        if (r()) {
            am2Var.x = true;
        }
        try {
            try {
                synchronized (this.h) {
                    try {
                        t28 t28Var = this.i;
                        if (t28Var != null) {
                            t28Var.a(new n68(this, this.x.get()), am2Var);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                p(8, null, null, this.x.get());
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i2 = this.x.get();
            c58 c58Var = this.f;
            c58Var.sendMessage(c58Var.obtainMessage(6, i2, 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    public final IInterface i() {
        IInterface iInterface;
        synchronized (this.g) {
            try {
                if (this.n == 5) {
                    throw new DeadObjectException();
                }
                if (!m()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.k;
                fd1.p(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public String j() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public String k() {
        return "com.google.android.gms.signin.service.START";
    }

    public boolean l() {
        return g() >= 211700000;
    }

    public final boolean m() {
        boolean z;
        synchronized (this.g) {
            z = this.n == 4;
        }
        return z;
    }

    public final boolean n() {
        boolean z;
        synchronized (this.g) {
            byte b = this.n;
            z = true;
            if (b != 2 && b != 3) {
                z = false;
            }
        }
        return z;
    }

    public void o(dv0 dv0Var) {
        int i = dv0Var.m;
        System.currentTimeMillis();
    }

    public void p(int i, IBinder iBinder, Bundle bundle, int i2) {
        v68 v68Var = new v68(this, i, iBinder, bundle);
        c58 c58Var = this.f;
        c58Var.sendMessage(c58Var.obtainMessage(1, i2, -1, v68Var));
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return this instanceof x88;
    }

    public final /* synthetic */ boolean s(int i, int i2, IInterface iInterface) {
        synchronized (this.g) {
            try {
                if (this.n != i) {
                    return false;
                }
                t(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(int i, IInterface iInterface) {
        uy5 uy5Var;
        if ((i == 4) != (iInterface != null)) {
            cr4.m();
            return;
        }
        synchronized (this.g) {
            try {
                this.n = i;
                this.k = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    r68 r68Var = this.m;
                    if (r68Var != null) {
                        p98 p98Var = this.e;
                        String str = this.b.b;
                        fd1.o(str);
                        this.b.getClass();
                        if (this.r == null) {
                            this.c.getClass();
                        }
                        p98Var.b(str, r68Var, this.b.a);
                        this.m = null;
                    }
                } else if (i == 2 || i == 3) {
                    r68 r68Var2 = this.m;
                    if (r68Var2 != null && (uy5Var = this.b) != null) {
                        String str2 = uy5Var.b;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        p98 p98Var2 = this.e;
                        String str3 = this.b.b;
                        fd1.o(str3);
                        this.b.getClass();
                        if (this.r == null) {
                            this.c.getClass();
                        }
                        p98Var2.b(str3, r68Var2, this.b.a);
                        this.x.incrementAndGet();
                    }
                    r68 r68Var3 = new r68(this, this.x.get());
                    this.m = r68Var3;
                    String strK = k();
                    boolean zL = l();
                    this.b = new uy5(strK, zL);
                    if (zL && g() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.b)));
                    }
                    p98 p98Var3 = this.e;
                    String str4 = this.b.b;
                    fd1.o(str4);
                    this.b.getClass();
                    String name = this.r;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    dv0 dv0VarA = p98Var3.a(new u88(str4, this.b.a), r68Var3, name);
                    if (!(dv0VarA.m == 0)) {
                        String str5 = this.b.b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str5);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = dv0VarA.m;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (dv0VarA.n != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", dv0VarA.n);
                        }
                        int i3 = this.x.get();
                        f78 f78Var = new f78(this, i2, bundle);
                        c58 c58Var = this.f;
                        c58Var.sendMessage(c58Var.obtainMessage(7, i3, -1, f78Var));
                    }
                } else if (i == 4) {
                    fd1.o(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
