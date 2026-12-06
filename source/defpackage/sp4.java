package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class sp4 extends qp4 implements Iterable, se3 {
    public static final /* synthetic */ int x = 0;
    public final es6 t;
    public int u;
    public String v;
    public String w;

    public sp4(dq4 dq4Var) {
        super(dq4Var);
        this.t = new es6(0);
    }

    @Override // defpackage.qp4
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof sp4) || !super.equals(obj)) {
            return false;
        }
        es6 es6Var = this.t;
        int iD = es6Var.d();
        sp4 sp4Var = (sp4) obj;
        es6 es6Var2 = sp4Var.t;
        if (iD != es6Var2.d() || this.u != sp4Var.u) {
            return false;
        }
        for (qp4 qp4Var : (xv0) ka6.O(new f1(es6Var, (byte) 3))) {
            if (!qp4Var.equals(ta3.u(es6Var2, qp4Var.q))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.qp4
    public final pp4 f(dm0 dm0Var) {
        pp4 pp4VarF = super.f(dm0Var);
        ArrayList arrayList = new ArrayList();
        rp4 rp4Var = new rp4(this);
        while (rp4Var.hasNext()) {
            pp4 pp4VarF2 = ((qp4) rp4Var.next()).f(dm0Var);
            if (pp4VarF2 != null) {
                arrayList.add(pp4VarF2);
            }
        }
        return (pp4) on0.v0(qr.W(new pp4[]{pp4VarF, (pp4) on0.v0(arrayList)}));
    }

    @Override // defpackage.qp4
    public final int hashCode() {
        int iB = this.u;
        es6 es6Var = this.t;
        int iD = es6Var.d();
        for (int i = 0; i < iD; i++) {
            iB = (((iB * 31) + es6Var.b(i)) * 31) + ((qp4) es6Var.e(i)).hashCode();
        }
        return iB;
    }

    public final qp4 i(int i, boolean z) {
        sp4 sp4Var;
        qp4 qp4Var = (qp4) ta3.u(this.t, i);
        if (qp4Var != null) {
            return qp4Var;
        }
        if (!z || (sp4Var = this.m) == null) {
            return null;
        }
        return sp4Var.i(i, true);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new rp4(this);
    }

    public final qp4 j(String str, boolean z) {
        sp4 sp4Var;
        Object next;
        str.getClass();
        int iHashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        es6 es6Var = this.t;
        qp4 qp4Var = (qp4) ta3.u(es6Var, iHashCode);
        if (qp4Var == null) {
            Iterator it = ((xv0) ka6.O(new f1(es6Var, (byte) 3))).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((qp4) next).g(str) == null);
            qp4Var = (qp4) next;
        }
        if (qp4Var != null) {
            return qp4Var;
        }
        if (!z || (sp4Var = this.m) == null || wv6.f0(str)) {
            return null;
        }
        return sp4Var.j(str, true);
    }

    public final pp4 k(dm0 dm0Var) {
        return super.f(dm0Var);
    }

    @Override // defpackage.qp4
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        String str = this.w;
        qp4 qp4VarJ = (str == null || wv6.f0(str)) ? null : j(str, true);
        if (qp4VarJ == null) {
            qp4VarJ = i(this.u, true);
        }
        sb.append(" startDestination=");
        if (qp4VarJ == null) {
            String str2 = this.w;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.v;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.u));
                }
            }
        } else {
            sb.append("{");
            sb.append(qp4VarJ.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
