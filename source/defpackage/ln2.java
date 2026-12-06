package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ln2 implements Handler.Callback {
    public static ln2 C;
    public long i;
    public boolean m;
    public e37 n;
    public j28 o;
    public final Context p;
    public final hn2 q;
    public final dx6 r;
    public final AtomicInteger s;
    public final AtomicInteger t;
    public final ConcurrentHashMap u;
    public final pr v;
    public final pr w;
    public final lt5 x;
    public volatile boolean y;
    public static final Status z = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status A = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object B = new Object();

    public ln2(Context context, Looper looper) {
        hn2 hn2Var = hn2.d;
        this.i = 10000L;
        this.m = false;
        this.s = new AtomicInteger(1);
        this.t = new AtomicInteger(0);
        this.u = new ConcurrentHashMap(5, 0.75f, 1);
        this.v = new pr(0);
        this.w = new pr(0);
        this.y = true;
        this.p = context;
        lt5 lt5Var = new lt5(looper, this);
        Looper.getMainLooper();
        this.x = lt5Var;
        this.q = hn2Var;
        this.r = new dx6((byte) 25);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = zc1.d;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            zc1.d = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.y = false;
        }
        lt5Var.sendMessage(lt5Var.obtainMessage(6));
    }

    public static Status c(rm rmVar, dv0 dv0Var) {
        String str = (String) rmVar.b.n;
        String strValueOf = String.valueOf(dv0Var);
        return new Status(17, g21.q(new StringBuilder(str.length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), dv0Var.n, dv0Var);
    }

    public static ln2 d(Context context) {
        ln2 ln2Var;
        HandlerThread handlerThread;
        synchronized (B) {
            ln2Var = C;
            if (ln2Var == null) {
                synchronized (p98.g) {
                    try {
                        handlerThread = p98.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            p98.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = p98.i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = hn2.c;
                ln2 ln2Var2 = new ln2(applicationContext, looper);
                C = ln2Var2;
                ln2Var = ln2Var2;
            }
        }
        return ln2Var;
    }

    public final l18 a(gn2 gn2Var) {
        rm rmVar = gn2Var.f;
        ConcurrentHashMap concurrentHashMap = this.u;
        l18 l18Var = (l18) concurrentHashMap.get(rmVar);
        if (l18Var == null) {
            l18Var = new l18(this, gn2Var);
            concurrentHashMap.put(rmVar, l18Var);
        }
        if (l18Var.e.q()) {
            this.w.add(rmVar);
        }
        l18Var.r();
        return l18Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public final void b(n27 n27Var, int i, gn2 gn2Var) {
        p18 p18Var;
        ln2 ln2Var;
        if (i != 0) {
            rm rmVar = gn2Var.f;
            if (e()) {
                bz5 bz5Var = (bz5) az5.J().i;
                boolean z2 = true;
                if (bz5Var != null) {
                    if (bz5Var.m) {
                        boolean z3 = bz5Var.n;
                        l18 l18Var = (l18) this.u.get(rmVar);
                        if (l18Var != null) {
                            en2 en2Var = l18Var.e;
                            if (en2Var instanceof v20) {
                                en2 en2Var2 = en2Var;
                                if (en2Var2.w == null || en2Var2.n()) {
                                    z2 = z3;
                                } else {
                                    iv0 iv0VarA = p18.a(l18Var, en2Var2, i);
                                    if (iv0VarA != null) {
                                        l18Var.o++;
                                        z2 = iv0VarA.n;
                                    }
                                }
                            }
                        } else {
                            z2 = z3;
                        }
                    }
                    p18Var = null;
                    ln2Var = this;
                }
                ln2Var = this;
                p18Var = new p18(ln2Var, i, rmVar, z2 ? System.currentTimeMillis() : 0L, z2 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                p18Var = null;
                ln2Var = this;
            }
            if (p18Var != null) {
                sc0 sc0Var = n27Var.a;
                lt5 lt5Var = ln2Var.x;
                Objects.requireNonNull(lt5Var);
                ((vw) sc0Var.n).g(new h88(new jg(lt5Var, (byte) 2), p18Var));
                sc0Var.w();
            }
        }
    }

    public final boolean e() {
        int i;
        if (this.m) {
            return false;
        }
        bz5 bz5Var = (bz5) az5.J().i;
        if (bz5Var != null && !bz5Var.m) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.r.m;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(203400000, -1);
        }
        return i == -1 || i == 0;
    }

    public final boolean f(dv0 dv0Var, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        hn2 hn2Var = this.q;
        Context context = this.p;
        hn2Var.getClass();
        synchronized (l5.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = l5.b;
            if (context2 == null || (bool = l5.c) == null || context2 != applicationContext) {
                l5.c = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                l5.c = Boolean.valueOf(zIsInstantApp);
                l5.b = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i2 = dv0Var.m;
            if (i2 == 0 || (activity = dv0Var.n) == null) {
                Intent intentA = hn2Var.a(i2, context, null);
                activity = intentA != null ? PendingIntent.getActivity(context, 0, intentA, 201326592) : null;
            }
            if (activity != null) {
                int i3 = dv0Var.m;
                int i4 = GoogleApiActivity.m;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                hn2Var.f(context, i3, PendingIntent.getActivity(context, 0, intent, i28.a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final void g(dv0 dv0Var, int i) {
        if (f(dv0Var, i)) {
            return;
        }
        lt5 lt5Var = this.x;
        lt5Var.sendMessage(lt5Var.obtainMessage(5, i, 0, dv0Var));
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:183:0x03f0  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 l18, still in use, count: 2, list:
          (r2v10 l18) from 0x03a6: IGET (r2v10 l18) A[WRAPPED] (LINE:935) l18.j int
          (r2v10 l18) from 0x03ac: PHI (r2 I:??) = (r2v7 l18), (r2v10 l18) binds: [B:175:0x03ab, B:233:0x03ac] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r15) {
        /*
            Method dump skipped, instruction units count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln2.handleMessage(android.os.Message):boolean");
    }
}
