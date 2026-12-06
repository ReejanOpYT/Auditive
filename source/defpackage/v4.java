package defpackage;

import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import android.view.View;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v4 implements Runnable {
    public final /* synthetic */ byte i;
    public Object m;
    public final Object n;

    public /* synthetic */ v4(Object obj, Object obj2, byte b) {
        this.i = b;
        this.n = obj;
        this.m = obj2;
    }

    private final void a() {
        h88 h88Var = (h88) this.n;
        synchronized (h88Var.c) {
            ((ox4) h88Var.d).a(((sc0) this.m).h());
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        r94 r94Var;
        int i;
        int i2;
        d03 d03Var;
        d03 tb8Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        int i3 = 0;
        switch (this.i) {
            case 0:
                t4 t4Var = (t4) this.m;
                x4 x4Var = (x4) this.n;
                t94 t94Var = x4Var.n;
                if (t94Var != null && (r94Var = t94Var.e) != null) {
                    r94Var.A(t94Var);
                }
                View view = (View) x4Var.s;
                if (view != null && view.getWindowToken() != null) {
                    if (t4Var.b()) {
                        x4Var.D = t4Var;
                    } else if (t4Var.e != null) {
                        t4Var.d(0, 0, false, false);
                        x4Var.D = t4Var;
                    }
                }
                x4Var.F = null;
                return;
            case 1:
                dx6 dx6Var = (dx6) this.m;
                Typeface typeface = (Typeface) this.n;
                xo xoVar = (xo) dx6Var.m;
                if (xoVar != null) {
                    xoVar.n(typeface);
                    return;
                }
                return;
            case 2:
                for (yv0 yv0Var : (ArrayList) this.m) {
                    Object obj = ((bw0) this.n).e;
                    yv0Var.b = obj;
                    yv0Var.d(yv0Var.d, obj);
                }
                return;
            case 3:
                synchronized (((ConstraintTrackingWorker) this.n).r) {
                    boolean z6 = ((ConstraintTrackingWorker) this.n).s;
                    kc6 kc6Var = ((ConstraintTrackingWorker) this.n).t;
                    if (z6) {
                        kc6Var.i(new bq3());
                    } else {
                        kc6Var.k((zp3) this.m);
                    }
                    break;
                }
                return;
            case 4:
                pt3 pt3VarE = pt3.e();
                String str = lb1.d;
                WorkSpec workSpec = (WorkSpec) this.m;
                pt3VarE.b(str, gn4.p("Scheduling work ", workSpec.id), new Throwable[0]);
                ((lb1) this.n).a.a(workSpec);
                return;
            case 5:
                zc1.I((cg3) this.m).resumeWith(mt.B((Throwable) this.n));
                return;
            case 6:
                break;
            case 7:
                s24 s24Var = (s24) this.n;
                MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.m;
                ArrayList arrayList = (ArrayList) s24Var.a;
                if (!arrayList.isEmpty()) {
                    n03 n03VarA = mediaSessionCompat$Token.a();
                    if (n03VarA != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((Bundle) it.next()).putBinder("extra_session_binder", n03VarA.asBinder());
                        }
                    }
                    arrayList.clear();
                }
                ((u24) s24Var.b).setSessionToken((MediaSession.Token) mediaSessionCompat$Token.m);
                return;
            case 8:
                s24 s24Var2 = (s24) this.n;
                sq2 sq2Var = (sq2) s24Var2.d;
                sq2 sq2Var2 = (sq2) s24Var2.d;
                Iterator it2 = ((kr) sq2Var.o.keySet()).iterator();
                while (true) {
                    jr jrVar = (jr) it2;
                    if (!jrVar.hasNext()) {
                        return;
                    }
                    r24 r24Var = (r24) sq2Var2.o.get((IBinder) jrVar.next());
                    String str2 = (String) this.m;
                    List<m25> list = (List) r24Var.e.get(str2);
                    if (list != null) {
                        for (m25 m25Var : list) {
                            Bundle bundle = (Bundle) m25Var.b;
                            int i4 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE", -1);
                            int i5 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                            if (i4 == -1 || i5 == -1) {
                                i = 0;
                                i2 = Integer.MAX_VALUE;
                            } else {
                                i = i4 * i5;
                                i2 = (i5 + i) - 1;
                            }
                            if (Integer.MAX_VALUE >= i && i2 >= 0) {
                                sq2Var2.g(str2, r24Var, (Bundle) m25Var.b);
                            }
                        }
                    }
                }
                break;
            case 9:
                ((kb2) this.m).accept(this.n);
                return;
            case 10:
                ((me0) this.n).C((dx1) this.m);
                return;
            case 11:
                pa6 pa6Var = (pa6) this.m;
                try {
                    ((Runnable) this.n).run();
                    return;
                } finally {
                    pa6Var.a();
                }
            case 12:
                dv0 dv0Var = (dv0) this.m;
                v15 v15Var = (v15) this.n;
                ln2 ln2Var = (ln2) v15Var.q;
                en2 en2Var = (en2) v15Var.m;
                l18 l18Var = (l18) ln2Var.u.get((rm) v15Var.n);
                if (l18Var == null) {
                    return;
                }
                if (dv0Var.m != 0) {
                    l18Var.o(dv0Var, null);
                    return;
                }
                v15Var.i = true;
                if (en2Var.q()) {
                    if (!v15Var.i || (d03Var = (d03) v15Var.o) == null) {
                        return;
                    }
                    en2Var.h(d03Var, (Set) v15Var.p);
                    return;
                }
                try {
                    en2Var.h(null, en2Var.q() ? en2Var.z : Collections.EMPTY_SET);
                    return;
                } catch (SecurityException e) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                    en2Var.c("Failed to get service from broker.");
                    l18Var.o(new dv0(10, null, null), null);
                    return;
                }
            case 13:
                w18 w18Var = (w18) this.n;
                h28 h28Var = (h28) this.m;
                dv0 dv0Var2 = h28Var.m;
                if (dv0Var2.m == 0) {
                    m28 m28Var = h28Var.n;
                    fd1.o(m28Var);
                    dv0 dv0Var3 = m28Var.n;
                    if (dv0Var3.m != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(dv0Var3)), new Exception());
                        w18Var.k.c(dv0Var3);
                        w18Var.j.b();
                        return;
                    }
                    v15 v15Var2 = w18Var.k;
                    IBinder iBinder = m28Var.m;
                    if (iBinder == null) {
                        tb8Var = null;
                    } else {
                        int i6 = h4.e;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        tb8Var = iInterfaceQueryLocalInterface instanceof d03 ? (d03) iInterfaceQueryLocalInterface : new tb8(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 2);
                    }
                    Set set = w18Var.h;
                    v15Var2.getClass();
                    if (tb8Var == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        v15Var2.c(new dv0(4, null, null));
                    } else {
                        v15Var2.o = tb8Var;
                        v15Var2.p = set;
                        if (v15Var2.i) {
                            ((en2) v15Var2.m).h(tb8Var, set);
                        }
                    }
                } else {
                    w18Var.k.c(dv0Var2);
                }
                w18Var.j.b();
                return;
            case 14:
                r58 r58Var = ((p58) this.m).f;
                j38 j38Var = (j38) this.n;
                kd8 kd8Var = r58Var.D;
                sq sqVar = j38Var.o;
                h48 h48Var = j38Var.q;
                if (!zg0.c(sqVar, r58Var.t)) {
                    r58Var.t = sqVar;
                    kd8Var.c();
                }
                double d = j38Var.i;
                if (Double.isNaN(d) || Math.abs(d - r58Var.v) <= 1.0E-7d) {
                    z = false;
                } else {
                    r58Var.v = d;
                    z = true;
                }
                boolean z7 = j38Var.m;
                if (z7 != r58Var.w) {
                    r58Var.w = z7;
                    z = true;
                }
                rt3 rt3Var = r58.G;
                rt3Var.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(r58Var.m));
                if (kd8Var != null && (z || r58Var.m)) {
                    kd8Var.f();
                }
                Double.isNaN(j38Var.r);
                int i7 = j38Var.n;
                if (i7 != r58Var.x) {
                    r58Var.x = i7;
                    z2 = true;
                } else {
                    z2 = false;
                }
                rt3Var.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(r58Var.m));
                if (kd8Var != null && (z2 || r58Var.m)) {
                    kd8Var.a();
                }
                int i8 = j38Var.p;
                if (i8 != r58Var.y) {
                    r58Var.y = i8;
                } else {
                    z5 = false;
                }
                rt3Var.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(r58Var.m));
                if (kd8Var != null && (z5 || r58Var.m)) {
                    kd8Var.e();
                }
                if (!zg0.c(r58Var.z, h48Var)) {
                    r58Var.z = h48Var;
                }
                r58Var.m = false;
                return;
            case 15:
                r58 r58Var2 = ((p58) this.m).f;
                o28 o28Var = (o28) this.n;
                r58Var2.getClass();
                String str3 = o28Var.i;
                if (zg0.c(str3, r58Var2.u)) {
                    z5 = false;
                } else {
                    r58Var2.u = str3;
                }
                r58.G.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(r58Var2.n));
                kd8 kd8Var2 = r58Var2.D;
                if (kd8Var2 != null && (z5 || r58Var2.n)) {
                    kd8Var2.d();
                }
                r58Var2.n = false;
                return;
            case 16:
                ((x58) this.m).n((w74) this.n);
                return;
            case 17:
                h88 h88Var = (h88) this.n;
                synchronized (h88Var.c) {
                    ((fx4) h88Var.d).d((sc0) this.m);
                    break;
                }
                return;
            case 18:
                h88 h88Var2 = (h88) this.n;
                synchronized (h88Var2.c) {
                    hx4 hx4Var = (hx4) h88Var2.d;
                    Exception excG = ((sc0) this.m).g();
                    fd1.o(excG);
                    hx4Var.z(excG);
                    break;
                }
                return;
            case 19:
                a();
                return;
            case 20:
                de8 de8Var = (de8) this.m;
                j38 j38Var2 = (j38) this.n;
                kd8 kd8Var3 = de8Var.C;
                sq sqVar2 = j38Var2.o;
                h48 h48Var2 = j38Var2.q;
                if (!zg0.c(sqVar2, de8Var.A)) {
                    de8Var.A = sqVar2;
                    kd8Var3.c();
                }
                double d2 = j38Var2.i;
                if (Double.isNaN(d2) || Math.abs(d2 - de8Var.K) <= 1.0E-7d) {
                    z3 = false;
                } else {
                    de8Var.K = d2;
                    z3 = true;
                }
                boolean z8 = j38Var2.m;
                if (z8 != de8Var.H) {
                    de8Var.H = z8;
                    z3 = true;
                }
                Double.isNaN(j38Var2.r);
                rt3 rt3Var2 = de8.S;
                rt3Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(de8Var.J));
                if (kd8Var3 != null && (z3 || de8Var.J)) {
                    kd8Var3.f();
                }
                int i9 = j38Var2.n;
                if (i9 != de8Var.M) {
                    de8Var.M = i9;
                    z4 = true;
                } else {
                    z4 = false;
                }
                rt3Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(de8Var.J));
                if (kd8Var3 != null && (z4 || de8Var.J)) {
                    kd8Var3.a();
                }
                int i10 = j38Var2.p;
                if (i10 != de8Var.N) {
                    de8Var.N = i10;
                } else {
                    z5 = false;
                }
                rt3Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(de8Var.J));
                if (kd8Var3 != null && (z5 || de8Var.J)) {
                    kd8Var3.e();
                }
                if (!zg0.c(de8Var.L, h48Var2)) {
                    de8Var.L = h48Var2;
                }
                de8Var.J = false;
                return;
            default:
                de8 de8Var2 = (de8) this.m;
                String str4 = ((o28) this.n).i;
                if (zg0.c(str4, de8Var2.G)) {
                    z5 = false;
                } else {
                    de8Var2.G = str4;
                }
                de8.S.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(de8Var2.I));
                kd8 kd8Var4 = de8Var2.C;
                if (kd8Var4 != null && (z5 || de8Var2.I)) {
                    kd8Var4.d();
                }
                de8Var2.I = false;
                return;
        }
        while (true) {
            try {
                ((Runnable) this.m).run();
            } catch (Throwable th) {
                e58.s(mt1.i, th);
            }
            try {
                Runnable runnableI0 = ((rn3) this.n).i0();
                if (runnableI0 == null) {
                    return;
                }
                this.m = runnableI0;
                i3++;
                if (i3 >= 16) {
                    rn3 rn3Var = (rn3) this.n;
                    if (b70.v(rn3Var.o, rn3Var)) {
                        rn3 rn3Var2 = (rn3) this.n;
                        b70.u(rn3Var2.o, rn3Var2, this);
                        return;
                    }
                }
            } catch (Throwable th2) {
                rn3 rn3Var3 = (rn3) this.n;
                synchronized (rn3Var3.r) {
                    rn3.s.decrementAndGet(rn3Var3);
                    throw th2;
                }
            }
        }
    }

    public /* synthetic */ v4(Object obj, Object obj2, boolean z, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
    }

    public /* synthetic */ v4(jd8 jd8Var, de8 de8Var, r2 r2Var, byte b) {
        this.i = b;
        this.m = de8Var;
        this.n = r2Var;
    }
}
