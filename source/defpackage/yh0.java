package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yh0 implements vg2 {
    public final lz0 i;
    public final int m;
    public final v80 n;

    public yh0(lz0 lz0Var, int i, v80 v80Var) {
        this.i = lz0Var;
        this.m = i;
        this.n = v80Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.vg2
    public final r72 a(lz0 lz0Var, int i, v80 v80Var) {
        lz0 lz0Var2 = this.i;
        lz0 lz0VarR = lz0Var.R(lz0Var2);
        v80 v80Var2 = v80.i;
        v80 v80Var3 = this.n;
        int i2 = this.m;
        if (v80Var == v80Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
                        }
                    }
                }
            }
            v80Var = v80Var3;
        }
        return (ua3.m(lz0VarR, lz0Var2) && i == i2 && v80Var == v80Var3) ? this : g(lz0VarR, i, v80Var);
    }

    public String b() {
        return null;
    }

    @Override // defpackage.r72
    public Object collect(s72 s72Var, cy0 cy0Var) {
        Object objQ = oe.q(new u((Object) s72Var, (Object) this, (cy0) null, (byte) 15), cy0Var);
        return objQ == vz0.i ? objQ : Unit.a;
    }

    public abstract Object d(zk5 zk5Var, cy0 cy0Var);

    public abstract yh0 g(lz0 lz0Var, int i, v80 v80Var);

    public r72 i() {
        return null;
    }

    public sq5 j(uz0 uz0Var) {
        int i = this.m;
        if (i == -3) {
            i = -2;
        }
        gg2 sVar = new s(this, null, (byte) 19);
        zk5 zk5Var = new zk5(dr7.u(uz0Var, this.i), vx4.I(i, 4, this.n), true, true);
        zk5Var.t0(xz0.n, zk5Var, sVar);
        return zk5Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strB = b();
        if (strB != null) {
            arrayList.add(strB);
        }
        mt1 mt1Var = mt1.i;
        lz0 lz0Var = this.i;
        if (lz0Var != mt1Var) {
            arrayList.add("context=" + lz0Var);
        }
        int i = this.m;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        v80 v80Var = v80.i;
        v80 v80Var2 = this.n;
        if (v80Var2 != v80Var) {
            arrayList.add("onBufferOverflow=" + v80Var2);
        }
        return getClass().getSimpleName() + '[' + on0.s0(arrayList, ", ", null, null, null, 62) + ']';
    }
}
