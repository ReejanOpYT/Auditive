package defpackage;

import android.content.Context;
import com.auditive.app.playback.PlayableTrack;
import com.google.android.gms.cast.MediaInfo;
import java.util.concurrent.ConcurrentHashMap;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tg0 {
    public final Context a;
    public final zk4 b;
    public final uz0 c;
    public final mg0 d;
    public ug0 e;
    public su5 f;
    public yg0 g;
    public rt6 h;
    public String i;
    public boolean j;
    public boolean k;
    public final qg0 l;
    public final pg0 m;
    public final az5 n;

    public tg0(Context context, zk4 zk4Var, uz0 uz0Var, mg0 mg0Var) {
        context.getClass();
        zk4Var.getClass();
        uz0Var.getClass();
        this.a = context;
        this.b = zk4Var;
        this.c = uz0Var;
        this.d = mg0Var;
        this.j = true;
        this.l = new qg0(this, (byte) 0);
        this.m = new pg0(this);
        this.n = new az5(this);
    }

    public final void a(ug0 ug0Var) {
        su5 su5Var = this.f;
        qg0 qg0Var = this.l;
        if (su5Var != null) {
            fd1.l();
            su5Var.h.remove(qg0Var);
        }
        su5 su5Var2 = this.f;
        pg0 pg0Var = this.m;
        if (su5Var2 != null) {
            su5Var2.r(pg0Var);
        }
        this.e = ug0Var;
        fd1.l();
        su5 su5Var3 = ug0Var.j;
        this.f = su5Var3;
        if (su5Var3 != null) {
            su5Var3.q(qg0Var);
        }
        su5 su5Var4 = this.f;
        if (su5Var4 != null) {
            fd1.l();
            ConcurrentHashMap concurrentHashMap = su5Var4.i;
            if (!concurrentHashMap.containsKey(pg0Var)) {
                ConcurrentHashMap concurrentHashMap2 = su5Var4.j;
                m58 m58Var = (m58) concurrentHashMap2.get(500L);
                if (m58Var == null) {
                    m58Var = new m58(su5Var4);
                    concurrentHashMap2.put(500L, m58Var);
                }
                m58Var.a.add(pg0Var);
                concurrentHashMap.put(pg0Var, m58Var);
                if (su5Var4.h()) {
                    su5 su5Var5 = m58Var.e;
                    lt5 lt5Var = su5Var5.b;
                    j58 j58Var = m58Var.c;
                    lt5Var.removeCallbacks(j58Var);
                    m58Var.d = true;
                    su5Var5.b.postDelayed(j58Var, m58Var.b);
                }
            }
        }
        zk4 zk4Var = this.b;
        bl4 bl4Var = (bl4) zk4Var.F0.getValue();
        zk4Var.C = null;
        zk4Var.j();
        rt6 rt6Var = zk4Var.S;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        rt6 rt6Var2 = zk4Var.U;
        if (rt6Var2 != null) {
            rt6Var2.e(null);
        }
        zk4Var.i();
        if (zk4Var.C1.isInitialized()) {
            zk4Var.N().a0();
            zk4Var.N().J(0, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
        }
        if (bl4Var.b != null) {
            zk4Var.C();
        }
        d(bl4Var, bl4Var.g);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final Object b(dy0 dy0Var) throws Exception {
        rg0 rg0Var;
        if (dy0Var instanceof rg0) {
            rg0Var = (rg0) dy0Var;
            int i = rg0Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                rg0Var.p = i - Integer.MIN_VALUE;
            } else {
                rg0Var = new rg0(this, dy0Var);
            }
        } else {
            rg0Var = new rg0(this, dy0Var);
        }
        Object objX0 = rg0Var.n;
        Object obj = rg0Var.p;
        byte b = 3;
        cy0 cy0Var = null;
        vz0 vz0Var = vz0.i;
        try {
            if (obj == 0) {
                mt.R(objX0);
                at5 at5Var = new at5();
                n91 n91Var = wg1.a;
                e81 e81Var = e81.n;
                vp vpVar = new vp(this, at5Var, cy0Var, b);
                rg0Var.i = at5Var;
                rg0Var.p = 1;
                objX0 = ua3.x0(e81Var, vpVar, rg0Var);
                obj = at5Var;
                if (objX0 == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (obj != 1) {
                    if (obj != 2) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Exception exc = rg0Var.m;
                    mt.R(objX0);
                    throw exc;
                }
                at5 at5Var2 = rg0Var.i;
                mt.R(objX0);
                obj = at5Var2;
            }
            this.g = (yg0) objX0;
            return objX0;
        } catch (Exception e) {
            qt4 qt4Var = qt4.m;
            n91 n91Var2 = wg1.a;
            e81 e81Var2 = e81.n;
            qt4Var.getClass();
            lz0 lz0VarG = kh7.G(qt4Var, e81Var2);
            z6 z6Var = new z6(obj, cy0Var, b);
            rg0Var.i = null;
            rg0Var.m = e;
            rg0Var.p = 2;
            if (ua3.x0(lz0VarG, z6Var, rg0Var) != vz0Var) {
                throw e;
            }
        }
    }

    public final void c() {
        Object value;
        rt6 rt6Var = this.h;
        cy0 cy0Var = null;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        su5 su5Var = this.f;
        if (su5Var != null) {
            fd1.l();
            su5Var.h.remove(this.l);
        }
        su5 su5Var2 = this.f;
        if (su5Var2 != null) {
            su5Var2.r(this.m);
        }
        this.f = null;
        this.e = null;
        this.i = null;
        this.k = false;
        yg0 yg0Var = this.g;
        this.g = null;
        n91 n91Var = wg1.a;
        ua3.Y(this.c, e81.n, null, new z6(yg0Var, cy0Var, (byte) 4), 2);
        zk4 zk4Var = this.b;
        iu6 iu6Var = zk4Var.F0;
        do {
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, bl4.a((bl4) value, null, null, 0, null, false, false, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 2096959)));
        zk4Var.p0();
    }

    public final void d(bl4 bl4Var, boolean z) {
        bl4Var.getClass();
        bl4 bl4Var2 = bl4Var;
        PlayableTrack playableTrack = bl4Var2.b;
        if (playableTrack == null) {
            return;
        }
        rt6 rt6Var = this.h;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        this.i = null;
        this.k = true;
        boolean z2 = z;
        this.j = z2;
        iu6 iu6Var = this.b.F0;
        while (true) {
            Object value = iu6Var.getValue();
            if (iu6Var.c(value, bl4.a((bl4) value, null, null, 0, null, false, z2, true, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 1048383))) {
                break;
            }
            bl4Var2 = bl4Var;
            z2 = z;
        }
        su5 su5Var = this.f;
        if (su5Var != null) {
            fd1.l();
            if (su5Var.z()) {
                su5.B(new m38(su5Var, (byte) 4));
            } else {
                su5.y();
            }
        }
        n91 n91Var = wg1.a;
        this.h = ua3.Y(this.c, gz3.a.q, null, new o9((Object) this, (Object) playableTrack, (Object) bl4Var2, (cy0) null, (byte) 2), 2);
    }

    public final void e() {
        String str;
        String str2;
        zk4 zk4Var;
        su5 su5Var;
        su5 su5Var2 = this.f;
        if (su5Var2 == null || (str = this.i) == null || this.k) {
            return;
        }
        MediaInfo mediaInfoD = su5Var2.d();
        if (mediaInfoD != null) {
            str2 = mediaInfoD.i;
            if (str2 == null) {
                str2 = VideoStream.RESOLUTION_UNKNOWN;
            }
        } else {
            str2 = null;
        }
        if (ua3.m(str2, str)) {
            boolean zM = su5Var2.m();
            boolean zI = su5Var2.i();
            long jA = su5Var2.a();
            long jG = su5Var2.g();
            h94 h94VarE = su5Var2.e();
            float f = h94VarE != null ? (float) h94VarE.o : 1.0f;
            zk4 zk4Var2 = this.b;
            iu6 iu6Var = zk4Var2.F0;
            while (true) {
                Object value = iu6Var.getValue();
                zk4Var = zk4Var2;
                bl4 bl4Var = (bl4) value;
                long j = jA < 0 ? 0L : jA;
                long j2 = jG < 0 ? 0L : jG;
                Float fValueOf = Float.valueOf(f);
                if (0.5f > f || f > 2.0f) {
                    fValueOf = null;
                }
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : bl4Var.n;
                iu6 iu6Var2 = iu6Var;
                su5Var = su5Var2;
                if (iu6Var2.c(value, bl4.a(bl4Var, null, null, 0, null, false, zM, zI, j, 0L, j2, false, 0, fFloatValue, null, null, false, null, null, null, null, 2087487))) {
                    break;
                }
                iu6Var = iu6Var2;
                su5Var2 = su5Var;
                zk4Var2 = zk4Var;
            }
            zk4Var.p0();
            if (su5Var.f() == 1) {
                int iB = su5Var.b();
                if (iB != 1) {
                    if (iB != 4) {
                        return;
                    }
                    this.i = null;
                    zk4Var.l("This audio could not be played on Chromecast");
                    return;
                }
                this.i = null;
                iu6 iu6Var3 = zk4Var.F0;
                if (((bl4) iu6Var3.getValue()).m != 1) {
                    zk4Var.i0();
                    return;
                }
                tg0 tg0Var = zk4Var.x;
                if (tg0Var != null) {
                    tg0Var.d(bl4.a((bl4) iu6Var3.getValue(), null, null, 0, null, false, false, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 2096895), true);
                }
            }
        }
    }
}
