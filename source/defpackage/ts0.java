package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ts0 implements uv6 {
    public Object i;

    public ts0(byte b) {
        switch (b) {
            case 1:
                this.i = new d6((byte) 1);
                break;
            case 2:
            default:
                this.i = new ArrayList();
                break;
            case 3:
                this.i = new Object();
                break;
            case 4:
                ig0 ig0Var = new ig0();
                ig0Var.i = ig0.t;
                ig0Var.m = ig0.u;
                ig0Var.o = ig0.v;
                this.i = ig0Var;
                break;
        }
    }

    public void a(xm3 xm3Var) {
        if (!(xm3Var instanceof p81)) {
            gc2.n(xm3Var, " must implement androidx.lifecycle.DefaultLifecycleObserver.");
            return;
        }
        p81 p81Var = (p81) xm3Var;
        mm2 mm2Var = nm2.n;
        mm2Var.getClass();
        p81Var.e(mm2Var);
        p81Var.n(mm2Var);
    }

    @Override // defpackage.uv6
    public Set b() {
        Set setEntrySet = ((Map) this.i).entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public void c(String str, String str2) {
        str.getClass();
        str2.getClass();
        w(str2);
        l(str).add(str2);
    }

    public void d(tv6 tv6Var) {
        tv6Var.getClass();
        tv6Var.d(new yg4(this, (byte) 13));
    }

    public boolean e(int i, fh2 fh2Var, Object obj) {
        ArrayList arrayList = fh2Var.a;
        if (arrayList == null) {
            f(i, fh2Var, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof yg2)) {
                if (!(obj2 instanceof fh2)) {
                    lo0.m(obj2, "Unexpected child source info ");
                    break;
                }
                if (e(i, (fh2) obj2, obj)) {
                    f(0, fh2Var, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                f(0, fh2Var, obj2);
                return true;
            }
        }
        return false;
    }

    public void f(int i, fh2 fh2Var, Object obj) {
        ((ArrayList) this.i).add(new us0(i, null, null));
    }

    public abstract void g(dm0 dm0Var);

    public abstract void h(ca6 ca6Var);

    public abstract void i();

    @Override // defpackage.uv6
    public void j(String str, Iterable iterable) {
        str.getClass();
        iterable.getClass();
        List listL = l(str);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            w((String) it.next());
        }
        tn0.W(iterable, listL);
    }

    public abstract void k();

    public List l(String str) {
        Map map = (Map) this.i;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        v(str);
        map.put(str, arrayList);
        return arrayList;
    }

    public String m(String str) {
        List listN = n(str);
        if (listN != null) {
            return (String) on0.m0(listN);
        }
        return null;
    }

    public List n(String str) {
        str.getClass();
        return (List) ((Map) this.i).get(str);
    }

    public String o() {
        return null;
    }

    public pm3 p() {
        return pm3.p;
    }

    public void q(int i, Object obj, fh2 fh2Var, Object obj2) {
        if (ua3.m(obj, bt0.a)) {
            f(i, fh2Var, null);
        }
    }

    public abstract sf2 r(ca6 ca6Var);

    public void s(xm3 xm3Var) {
    }

    public abstract void t(vh0 vh0Var);

    public void u(String str, String str2) {
        str2.getClass();
        w(str2);
        List listL = l(str);
        listL.clear();
        listL.add(str2);
    }

    public void v(String str) {
        str.getClass();
    }

    public void w(String str) {
        str.getClass();
    }

    public ts0(ae7 ae7Var) {
        this.i = ae7Var;
    }
}
