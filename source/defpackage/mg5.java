package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mg5 extends u97 {
    public static final /* synthetic */ int v = 0;
    public final int m;
    public final kl6 n;
    public final int o;
    public final int p;
    public final int[] q;
    public final int[] r;
    public final u97[] s;
    public final Object[] t;
    public final HashMap u;

    public mg5(u97[] u97VarArr, Object[] objArr, kl6 kl6Var) {
        this.n = kl6Var;
        this.m = kl6Var.b.length;
        int length = u97VarArr.length;
        this.s = u97VarArr;
        this.q = new int[length];
        this.r = new int[length];
        this.t = objArr;
        this.u = new HashMap();
        int length2 = u97VarArr.length;
        int i = 0;
        int iO = 0;
        int iH = 0;
        int i2 = 0;
        while (i < length2) {
            u97 u97Var = u97VarArr[i];
            this.s[i2] = u97Var;
            this.r[i2] = iO;
            this.q[i2] = iH;
            iO += u97Var.o();
            iH += this.s[i2].h();
            this.u.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.o = iO;
        this.p = iH;
    }

    @Override // defpackage.u97
    public final int a(boolean z) {
        if (this.m != 0) {
            int iQ = 0;
            if (z) {
                int[] iArr = this.n.b;
                iQ = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                u97[] u97VarArr = this.s;
                if (!u97VarArr[iQ].p()) {
                    return u97VarArr[iQ].a(z) + this.r[iQ];
                }
                iQ = q(iQ, z);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // defpackage.u97
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.u.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.s[iIntValue].b(obj3)) != -1) {
                return this.q[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // defpackage.u97
    public final int c(boolean z) {
        int iR;
        int i = this.m;
        if (i != 0) {
            if (z) {
                int[] iArr = this.n.b;
                iR = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iR = i - 1;
            }
            do {
                u97[] u97VarArr = this.s;
                if (!u97VarArr[iR].p()) {
                    return u97VarArr[iR].c(z) + this.r[iR];
                }
                iR = r(iR, z);
            } while (iR != -1);
        }
        return -1;
    }

    @Override // defpackage.u97
    public final int e(int i, int i2, boolean z) {
        int[] iArr = this.r;
        int iE = nl7.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        u97[] u97VarArr = this.s;
        int iE2 = u97VarArr[iE].e(i - i3, i2 != 2 ? i2 : 0, z);
        if (iE2 != -1) {
            return i3 + iE2;
        }
        int iQ = q(iE, z);
        while (iQ != -1 && u97VarArr[iQ].p()) {
            iQ = q(iQ, z);
        }
        if (iQ != -1) {
            return u97VarArr[iQ].a(z) + iArr[iQ];
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.u97
    public final s97 f(int i, s97 s97Var, boolean z) {
        int[] iArr = this.q;
        int iE = nl7.e(iArr, i + 1, false, false);
        int i2 = this.r[iE];
        this.s[iE].f(i - iArr[iE], s97Var, z);
        s97Var.n += i2;
        if (z) {
            Object obj = this.t[iE];
            Object obj2 = s97Var.m;
            obj2.getClass();
            s97Var.m = Pair.create(obj, obj2);
        }
        return s97Var;
    }

    @Override // defpackage.u97
    public final s97 g(Object obj, s97 s97Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.u.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.r[iIntValue];
        this.s[iIntValue].g(obj3, s97Var);
        s97Var.n += i;
        s97Var.m = obj;
        return s97Var;
    }

    @Override // defpackage.u97
    public final int h() {
        return this.p;
    }

    @Override // defpackage.u97
    public final int k(int i, int i2, boolean z) {
        int[] iArr = this.r;
        int iE = nl7.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        u97[] u97VarArr = this.s;
        int iK = u97VarArr[iE].k(i - i3, i2 != 2 ? i2 : 0, z);
        if (iK != -1) {
            return i3 + iK;
        }
        int iR = r(iE, z);
        while (iR != -1 && u97VarArr[iR].p()) {
            iR = r(iR, z);
        }
        if (iR != -1) {
            return u97VarArr[iR].c(z) + iArr[iR];
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.u97
    public final Object l(int i) {
        int[] iArr = this.q;
        int iE = nl7.e(iArr, i + 1, false, false);
        return Pair.create(this.t[iE], this.s[iE].l(i - iArr[iE]));
    }

    @Override // defpackage.u97
    public final t97 m(int i, t97 t97Var, long j) {
        int[] iArr = this.r;
        int iE = nl7.e(iArr, i + 1, false, false);
        int i2 = iArr[iE];
        int i3 = this.q[iE];
        this.s[iE].m(i - i2, t97Var, j);
        Object objCreate = this.t[iE];
        Object obj = t97.C;
        Object obj2 = t97Var.i;
        if (obj != obj2) {
            objCreate = Pair.create(objCreate, obj2);
        }
        t97Var.i = objCreate;
        t97Var.z += i3;
        t97Var.A += i3;
        return t97Var;
    }

    @Override // defpackage.u97
    public final int o() {
        return this.o;
    }

    public final int q(int i, boolean z) {
        if (!z) {
            if (i < this.m - 1) {
                return i + 1;
            }
            return -1;
        }
        kl6 kl6Var = this.n;
        int i2 = kl6Var.c[i] + 1;
        int[] iArr = kl6Var.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final int r(int i, boolean z) {
        if (!z) {
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }
        kl6 kl6Var = this.n;
        int i2 = kl6Var.c[i] - 1;
        if (i2 >= 0) {
            return kl6Var.b[i2];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mg5(ArrayList arrayList, kl6 kl6Var) {
        u97[] u97VarArr = new u97[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            u97VarArr[i2] = ((z84) it.next()).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((z84) it2.next()).a();
            i++;
        }
        this(u97VarArr, objArr, kl6Var);
    }
}
