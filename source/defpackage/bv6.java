package defpackage;

import android.util.Log;
import com.auditive.app.playback.resolve.StreamCache;
import com.auditive.app.playback.resolve.TrackIdentity;
import com.auditive.app.playback.resolve.a;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bv6 {
    private static final zu6 Companion = new zu6();
    public final a a;
    public final pi4 b;
    public final jc0 c;
    public final ConcurrentHashMap d;
    public final Object e;

    public bv6(uz0 uz0Var, a aVar, pi4 pi4Var) {
        uz0Var.getClass();
        this.a = aVar;
        this.b = pi4Var;
        px6 px6VarI = tl6.i();
        n91 n91Var = wg1.a;
        lz0 lz0VarG = kh7.G(px6VarI, e81.n);
        gt5 gt5Var = yv5.a;
        this.c = oe.b(lz0VarG.R(new io5("AuditiveResolver")));
        fc3 fc3Var = (fc3) uz0Var.getCoroutineContext().T(yr1.v);
        if (fc3Var != null) {
            fc3Var.W(new ch5(this, (byte) 26));
        }
        this.d = new ConcurrentHashMap();
        this.e = new Object();
    }

    public final Object a(String str, cy0 cy0Var) {
        cb1 cb1VarN;
        synchronized (this.e) {
            try {
                cb1VarN = (cb1) this.d.get(str);
                if (cb1VarN == null || !cb1VarN.c()) {
                    cb1VarN = ua3.n(this.c, null, new tt4(this, str, null, (byte) 26), 3);
                    this.d.put(str, cb1VarN);
                    cb1VarN.W(new i95((Object) this, (Object) str, (Object) cb1VarN, (byte) 8));
                } else {
                    Log.i("AuditiveResolver", "[EXTRACT_JOIN] youtubeVideoId=" + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cb1VarN.S(cy0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, dy0 dy0Var) {
        av6 av6Var;
        String str2;
        long j;
        if (dy0Var instanceof av6) {
            av6Var = (av6) dy0Var;
            int i = av6Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                av6Var.p = i - Integer.MIN_VALUE;
            } else {
                av6Var = new av6(this, dy0Var);
            }
        } else {
            av6Var = new av6(this, dy0Var);
        }
        Object objInvoke = av6Var.n;
        int i2 = av6Var.p;
        a aVar = this.a;
        boolean z = true;
        if (i2 == 0) {
            mt.R(objInvoke);
            long jNanoTime = System.nanoTime();
            Log.i("AuditiveResolver", "[EXTRACT_START] youtubeVideoId=" + str);
            try {
                StreamCache streamCacheA = aVar.a(new TrackIdentity(str, str));
                if (streamCacheA != null) {
                    Log.i("AuditiveResolver", "[EXTRACT_END] youtubeVideoId=" + str + " elapsedMs=" + pd1.E(jNanoTime) + " cached=true");
                    return ic6.z(streamCacheA);
                }
                pi4 pi4Var = this.b;
                av6Var.i = str;
                av6Var.m = jNanoTime;
                av6Var.p = 1;
                objInvoke = pi4Var.invoke(str, av6Var);
                vz0 vz0Var = vz0.i;
                if (objInvoke == vz0Var) {
                    return vz0Var;
                }
                str2 = str;
                j = jNanoTime;
            } catch (Throwable th) {
                th = th;
                str2 = str;
                j = jNanoTime;
                long jE = pd1.E(j);
                String simpleName = th.getClass().getSimpleName();
                StringBuilder sbT = g21.t("[EXTRACT_END] youtubeVideoId=", str2, " elapsedMs=", jE);
                sbT.append(" cached=false error=");
                sbT.append(simpleName);
                Log.i("AuditiveResolver", sbT.toString());
                throw th;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = av6Var.m;
            str2 = av6Var.i;
            try {
                mt.R(objInvoke);
            } catch (Throwable th2) {
                th = th2;
                long jE2 = pd1.E(j);
                String simpleName2 = th.getClass().getSimpleName();
                StringBuilder sbT2 = g21.t("[EXTRACT_END] youtubeVideoId=", str2, " elapsedMs=", jE2);
                sbT2.append(" cached=false error=");
                sbT2.append(simpleName2);
                Log.i("AuditiveResolver", sbT2.toString());
                throw th;
            }
        }
        uv7 uv7Var = (uv7) objInvoke;
        String str3 = uv7Var.a;
        String str4 = uv7Var.b;
        if (ua3.m(str3, str2) && !wv6.f0(str4)) {
            aVar.e(ic6.y(uv7Var, new TrackIdentity(str2, str2)), false, "prefetch");
        }
        long jE3 = pd1.E(j);
        if (!ua3.m(uv7Var.a, str2) || wv6.f0(str4)) {
            z = false;
        }
        Log.i("AuditiveResolver", "[EXTRACT_END] youtubeVideoId=" + str2 + " elapsedMs=" + jE3 + " cached=" + z);
        return uv7Var;
    }
}
