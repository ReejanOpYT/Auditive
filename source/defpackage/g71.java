package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g71 implements bq1 {
    public final UUID b;
    public final gc2 c;
    public final m44 d;
    public final HashMap e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final v63 i;
    public final j98 j;
    public final d71 k;
    public final int l;
    public final ArrayList m;
    public final Set n;
    public final Set o;
    public int p;
    public yx1 q;
    public c71 r;
    public c71 s;
    public Looper t;
    public Handler u;
    public byte v;
    public byte[] w;
    public dc5 x;
    public volatile yv y;

    public g71(UUID uuid, m44 m44Var, HashMap map, boolean z, int[] iArr, boolean z2, j98 j98Var) {
        uuid.getClass();
        l5.e("Use C.CLEARKEY_UUID instead", !cc0.b.equals(uuid));
        this.b = uuid;
        this.c = ie2.p;
        this.d = m44Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = j98Var;
        this.i = new v63((byte) 29);
        this.k = new d71(this);
        this.v = (byte) 0;
        this.m = new ArrayList();
        this.n = Collections.newSetFromMap(new IdentityHashMap());
        this.o = Collections.newSetFromMap(new IdentityHashMap());
        this.l = 300000;
    }

    public static boolean h(c71 c71Var) {
        c71Var.r();
        if (c71Var.p != 1) {
            return false;
        }
        if (nl7.a >= 19) {
            tp1 tp1VarJ = c71Var.j();
            tp1VarJ.getClass();
            if (!(tp1VarJ.getCause() instanceof ResourceBusyException)) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList k(sp1 sp1Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(sp1Var.o);
        for (int i = 0; i < sp1Var.o; i++) {
            rp1 rp1Var = sp1Var.i[i];
            if ((rp1Var.a(uuid) || (cc0.c.equals(uuid) && rp1Var.a(cc0.b))) && (rp1Var.p != null || z)) {
                arrayList.add(rp1Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.bq1
    public final void a() {
        m(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((c71) arrayList.get(i2)).d(null);
            }
        }
        mj7 it = p23.l(this.n).iterator();
        while (it.hasNext()) {
            ((f71) it.next()).a();
        }
        l();
    }

    @Override // defpackage.bq1
    public final up1 b(xp1 xp1Var, pc2 pc2Var) {
        m(false);
        l5.j(this.p > 0);
        l5.k(this.t);
        return g(this.t, xp1Var, pc2Var, true);
    }

    @Override // defpackage.bq1
    public final aq1 c(xp1 xp1Var, pc2 pc2Var) {
        l5.j(this.p > 0);
        l5.k(this.t);
        f71 f71Var = new f71(this, xp1Var);
        Handler handler = this.u;
        handler.getClass();
        handler.post(new re(f71Var, pc2Var, (byte) 4));
        return f71Var;
    }

    @Override // defpackage.bq1
    public final void d() {
        yx1 i98Var;
        m(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            UUID uuid = this.b;
            this.c.getClass();
            try {
                try {
                    try {
                        i98Var = new ie2(uuid);
                    } catch (Exception e) {
                        throw new zj7(e);
                    }
                } catch (UnsupportedSchemeException e2) {
                    throw new zj7(e2);
                }
            } catch (zj7 unused) {
                dr7.l("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                i98Var = new i98((byte) 12);
            }
            this.q = i98Var;
            i98Var.s(new d71(this));
            return;
        }
        if (this.l == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((c71) arrayList.get(i2)).f(null);
            i2++;
        }
    }

    @Override // defpackage.bq1
    public final void e(Looper looper, dc5 dc5Var) {
        synchronized (this) {
            try {
                Looper looper2 = this.t;
                if (looper2 == null) {
                    this.t = looper;
                    this.u = new Handler(looper);
                } else {
                    l5.j(looper2 == looper);
                    this.u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.x = dc5Var;
    }

    @Override // defpackage.bq1
    public final int f(pc2 pc2Var) {
        m(false);
        yx1 yx1Var = this.q;
        yx1Var.getClass();
        int iD = yx1Var.D();
        sp1 sp1Var = pc2Var.z;
        if (sp1Var == null) {
            int iG = zb4.g(pc2Var.w);
            int i = 0;
            while (true) {
                int[] iArr = this.g;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == iG) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.w == null) {
            UUID uuid = this.b;
            if (k(sp1Var, uuid, true).isEmpty()) {
                if (sp1Var.o == 1 && sp1Var.i[0].a(cc0.b)) {
                    dr7.F("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = sp1Var.n;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : nl7.a < 25)) {
                return 1;
            }
        }
        return iD;
    }

    public final up1 g(Looper looper, xp1 xp1Var, pc2 pc2Var, boolean z) {
        ArrayList arrayListK;
        if (this.y == null) {
            this.y = new yv(this, looper, (byte) 2);
        }
        sp1 sp1Var = pc2Var.z;
        int i = 0;
        c71 c71Var = null;
        if (sp1Var == null) {
            int iG = zb4.g(pc2Var.w);
            yx1 yx1Var = this.q;
            yx1Var.getClass();
            if (yx1Var.D() != 2 || !fe2.d) {
                int[] iArr = this.g;
                while (true) {
                    if (i >= iArr.length) {
                        i = -1;
                        break;
                    }
                    if (iArr[i] == iG) {
                        break;
                    }
                    i++;
                }
                if (i != -1 && yx1Var.D() != 1) {
                    c71 c71Var2 = this.r;
                    if (c71Var2 == null) {
                        j23 j23Var = m23.m;
                        c71 c71VarJ = j(rt5.p, true, null, z);
                        this.m.add(c71VarJ);
                        this.r = c71VarJ;
                    } else {
                        c71Var2.f(null);
                    }
                    return this.r;
                }
            }
            return null;
        }
        if (this.w == null) {
            arrayListK = k(sp1Var, this.b, false);
            if (arrayListK.isEmpty()) {
                e71 e71Var = new e71("Media does not support uuid: " + this.b);
                dr7.m("DefaultDrmSessionMgr", "DRM error", e71Var);
                if (xp1Var != null) {
                    xp1Var.e(e71Var);
                }
                return new yv1(new tp1(e71Var, 6003));
            }
        } else {
            arrayListK = null;
        }
        if (this.f) {
            for (c71 c71Var3 : this.m) {
                if (nl7.a(c71Var3.a, arrayListK)) {
                    c71Var = c71Var3;
                    break;
                }
            }
        } else {
            c71Var = this.s;
        }
        if (c71Var != null) {
            c71Var.f(xp1Var);
            return c71Var;
        }
        c71 c71VarJ2 = j(arrayListK, false, xp1Var, z);
        if (!this.f) {
            this.s = c71VarJ2;
        }
        this.m.add(c71VarJ2);
        return c71VarJ2;
    }

    public final c71 i(List list, boolean z, xp1 xp1Var) {
        this.q.getClass();
        boolean z2 = this.h | z;
        yx1 yx1Var = this.q;
        byte b = this.v;
        byte[] bArr = this.w;
        Looper looper = this.t;
        looper.getClass();
        dc5 dc5Var = this.x;
        dc5Var.getClass();
        c71 c71Var = new c71(this.b, yx1Var, this.i, this.k, list, b, z2, z, bArr, this.e, this.d, looper, this.j, dc5Var);
        c71Var.f(xp1Var);
        if (this.l != -9223372036854775807L) {
            c71Var.f(null);
        }
        return c71Var;
    }

    public final c71 j(List list, boolean z, xp1 xp1Var, boolean z2) {
        c71 c71VarI = i(list, z, xp1Var);
        boolean zH = h(c71VarI);
        int i = this.l;
        Set set = this.o;
        if (zH && !set.isEmpty()) {
            mj7 it = p23.l(set).iterator();
            while (it.hasNext()) {
                ((up1) it.next()).d(null);
            }
            c71VarI.d(xp1Var);
            if (i != -9223372036854775807L) {
                c71VarI.d(null);
            }
            c71VarI = i(list, z, xp1Var);
        }
        if (h(c71VarI) && z2) {
            Set set2 = this.n;
            if (!set2.isEmpty()) {
                mj7 it2 = p23.l(set2).iterator();
                while (it2.hasNext()) {
                    ((f71) it2.next()).a();
                }
                if (!set.isEmpty()) {
                    mj7 it3 = p23.l(set).iterator();
                    while (it3.hasNext()) {
                        ((up1) it3.next()).d(null);
                    }
                }
                c71VarI.d(xp1Var);
                if (i != -9223372036854775807L) {
                    c71VarI.d(null);
                }
                return i(list, z, xp1Var);
            }
        }
        return c71VarI;
    }

    public final void l() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            yx1 yx1Var = this.q;
            yx1Var.getClass();
            yx1Var.a();
            this.q = null;
        }
    }

    public final void m(boolean z) {
        if (z && this.t == null) {
            dr7.G("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            dr7.G("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }
}
