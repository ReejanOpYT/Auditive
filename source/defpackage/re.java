package defpackage;

import android.app.job.JobParameters;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.util.LongSparseArray;
import com.decent.usbaudio.UsbAudioStream;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ re(Object obj, Object obj2, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        yw1 yw1Var;
        long j;
        boolean z;
        long j2 = -9223372036854775807L;
        int i = 1;
        boolean z2 = false;
        switch (this.i) {
            case 0:
                se.k((ue) this.m, (LongSparseArray) this.n);
                return;
            case 1:
                v63 v63Var = (v63) this.m;
                synchronized (((n51) this.n)) {
                }
                sx sxVar = (sx) v63Var.n;
                int i2 = nl7.a;
                oy1 oy1Var = ((ly1) sxVar).a;
                a61 a61Var = oy1Var.r;
                a61Var.S(a61Var.O((u84) a61Var.o.f), 1013, new lo0((byte) 10));
                oy1Var.M = null;
                return;
            case 2:
                rq2 rq2Var = (rq2) this.m;
                dx4 dx4Var = (dx4) this.n;
                int i3 = sq0.E;
                rq2Var.i.a(new kq0(dx4Var, rq2Var));
                return;
            case 3:
                ((vx) this.m).i((j98) this.n);
                return;
            case 4:
                f71 f71Var = (f71) this.m;
                pc2 pc2Var = (pc2) this.n;
                g71 g71Var = f71Var.o;
                if (g71Var.p == 0 || f71Var.n) {
                    return;
                }
                Looper looper = g71Var.t;
                looper.getClass();
                f71Var.m = g71Var.g(looper, f71Var.i, pc2Var, false);
                g71Var.n.add(f71Var);
                return;
            case 5:
                t71 t71Var = (t71) this.m;
                Uri uri = (Uri) this.n;
                t71Var.t = false;
                t71Var.b(uri);
                return;
            case 6:
                zw1 zw1Var = (zw1) this.m;
                UsbAudioStream usbAudioStream = (UsbAudioStream) this.n;
                while (!zw1Var.q) {
                    synchronized (zw1Var.m) {
                        try {
                            if (!zw1Var.q && !zw1Var.p && (zw1Var.A || zw1Var.n.isEmpty())) {
                                zw1Var.m.wait(20L);
                            }
                            if (zw1Var.q) {
                                yw1Var = null;
                            } else if (zw1Var.p) {
                                zw1Var.p = false;
                                yw1Var = zw1.R;
                            } else if (zw1Var.A || zw1Var.n.isEmpty()) {
                                yw1Var = zw1.S;
                            } else {
                                yw1Var = (yw1) zw1Var.n.removeFirst();
                                int i4 = zw1Var.o - yw1Var.d;
                                if (i4 < 0) {
                                    i4 = 0;
                                }
                                zw1Var.o = i4;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (yw1Var == null) {
                        return;
                    }
                    if (yw1Var == zw1.R) {
                        try {
                            usbAudioStream.b();
                            break;
                        } catch (Throwable unused) {
                        }
                        zw1Var.x = usbAudioStream.c();
                    } else if (yw1Var == zw1.S) {
                        usbAudioStream.e();
                    } else {
                        if (!usbAudioStream.d()) {
                            return;
                        }
                        zw1Var.z = true;
                        zw1Var.y = SystemClock.elapsedRealtime();
                        try {
                            float[] fArr = yw1Var.a;
                            if (fArr != null) {
                                usbAudioStream.i(fArr);
                            } else {
                                byte[] bArr = yw1Var.b;
                                if (bArr != null) {
                                    usbAudioStream.j(yw1Var.c, bArr);
                                }
                            }
                            zw1Var.z = false;
                            zw1Var.y = SystemClock.elapsedRealtime();
                        } catch (Throwable th2) {
                            zw1Var.z = false;
                            zw1Var.y = SystemClock.elapsedRealtime();
                            throw th2;
                        }
                    }
                }
                return;
            case 7:
                oy1 oy1Var2 = (oy1) this.m;
                sy1 sy1Var = (sy1) this.n;
                int i5 = oy1Var2.E - sy1Var.c;
                oy1Var2.E = i5;
                if (sy1Var.d) {
                    oy1Var2.F = sy1Var.e;
                    oy1Var2.G = true;
                }
                if (sy1Var.f) {
                    oy1Var2.H = sy1Var.g;
                }
                if (i5 == 0) {
                    u97 u97Var = sy1Var.b.a;
                    if (!oy1Var2.a0.a.p() && u97Var.p()) {
                        oy1Var2.b0 = -1;
                        oy1Var2.c0 = 0L;
                    }
                    if (!u97Var.p()) {
                        List listAsList = Arrays.asList(((mg5) u97Var).s);
                        l5.j(listAsList.size() == oy1Var2.o.size());
                        for (int i6 = 0; i6 < listAsList.size(); i6++) {
                            ((ny1) oy1Var2.o.get(i6)).c = (u97) listAsList.get(i6);
                        }
                    }
                    if (oy1Var2.G) {
                        if (sy1Var.b.b.equals(oy1Var2.a0.b) && sy1Var.b.d == oy1Var2.a0.r) {
                            i = 0;
                        }
                        if (i != 0) {
                            if (u97Var.p() || sy1Var.b.b.b()) {
                                j2 = sy1Var.b.d;
                            } else {
                                o85 o85Var = sy1Var.b;
                                u84 u84Var = o85Var.b;
                                long j3 = o85Var.d;
                                Object obj = u84Var.a;
                                s97 s97Var = oy1Var2.n;
                                u97Var.g(obj, s97Var);
                                j2 = j3 + s97Var.p;
                            }
                        }
                        j = j2;
                        z = i;
                    } else {
                        j = -9223372036854775807L;
                        z = 0;
                    }
                    oy1Var2.G = false;
                    oy1Var2.e0(sy1Var.b, 1, oy1Var2.H, z, oy1Var2.F, j, -1);
                    return;
                }
                return;
            case 8:
                ((me0) this.m).C((yo2) this.n);
                return;
            case 9:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.m;
                JobParameters jobParameters = (JobParameters) this.n;
                int i7 = JobInfoSchedulerService.i;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 10:
                ((m61) this.n).a(((ls4) this.m).c());
                return;
            case 11:
                ov4 ov4Var = (ov4) this.m;
                jc6 jc6Var = (jc6) this.n;
                try {
                    ov4Var.b.a();
                    jc6Var.j(null);
                    return;
                } catch (Throwable th3) {
                    jc6Var.k(th3);
                    return;
                }
            case 12:
                ((a86) this.m).i((qx4) this.n, Unit.a);
                return;
            case 13:
                xl5 xl5Var = (xl5) this.m;
                b76 b76Var = (b76) this.n;
                xl5Var.K = xl5Var.D == null ? b76Var : new v00(-9223372036854775807L);
                if (b76Var.i() == -9223372036854775807L && xl5Var.L != -9223372036854775807L) {
                    xl5Var.K = new tl5(xl5Var, xl5Var.K);
                }
                xl5Var.L = xl5Var.K.i();
                if (!xl5Var.R && b76Var.i() == -9223372036854775807L) {
                    z2 = true;
                }
                xl5Var.M = z2;
                xl5Var.N = z2 ? 7 : 1;
                xl5Var.r.v(xl5Var.L, b76Var.e(), xl5Var.M);
                if (xl5Var.H) {
                    return;
                }
                xl5Var.m();
                return;
            case 14:
                ((xo) this.m).n((Typeface) this.n);
                return;
            case 15:
                p44 p44Var = (p44) this.m;
                s5 s5Var = (s5) this.n;
                s5Var.getClass();
                ((pb4) p44Var.m).E().bringToFront();
                s5Var.g(p44Var);
                return;
            case 16:
                Runnable runnable = (Runnable) this.m;
                qe7 qe7Var = (qe7) this.n;
                try {
                    runnable.run();
                    return;
                } finally {
                    qe7Var.a();
                }
            case 17:
                pb4 pb4Var = (pb4) this.m;
                io7 io7Var = (io7) this.n;
                ly1 ly1Var = (ly1) pb4Var.n;
                int i8 = nl7.a;
                ly1Var.a.l.f(25, new w51(io7Var));
                return;
            case 18:
                pb4 pb4Var2 = (pb4) this.m;
                n51 n51Var = (n51) this.n;
                synchronized (n51Var) {
                }
                ly1 ly1Var2 = (ly1) pb4Var2.n;
                int i9 = nl7.a;
                a61 a61Var2 = ly1Var2.a.r;
                qa qaVarO = a61Var2.O((u84) a61Var2.o.f);
                a61Var2.S(qaVarO, 1020, new s5(qaVarO, (Object) n51Var, (byte) 4));
                return;
            default:
                gv7 gv7Var = (gv7) this.m;
                ts0 ts0Var = (ts0) this.n;
                if (gv7Var.n) {
                    return;
                }
                gv7Var.o = ts0Var;
                ts0Var.a(gv7Var);
                return;
        }
    }
}
