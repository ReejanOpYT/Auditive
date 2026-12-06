package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class q06 implements Iterable {
    public n06 i;
    public n06 m;
    public final WeakHashMap n = new WeakHashMap();
    public int o = 0;

    public n06 a(Object obj) {
        n06 n06Var = this.i;
        while (n06Var != null && !n06Var.i.equals(obj)) {
            n06Var = n06Var.n;
        }
        return n06Var;
    }

    public Object b(Object obj) {
        n06 n06VarA = a(obj);
        if (n06VarA == null) {
            return null;
        }
        this.o--;
        WeakHashMap weakHashMap = this.n;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((p06) it.next()).a(n06VarA);
            }
        }
        n06 n06Var = n06VarA.o;
        n06 n06Var2 = n06VarA.n;
        if (n06Var != null) {
            n06Var.n = n06Var2;
        } else {
            this.i = n06Var2;
        }
        n06 n06Var3 = n06VarA.n;
        if (n06Var3 != null) {
            n06Var3.o = n06Var;
        } else {
            this.m = n06Var;
        }
        n06VarA.n = null;
        n06VarA.o = null;
        return n06VarA.m;
    }

    public final boolean equals(Object obj) {
        m06 m06Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q06)) {
            return false;
        }
        q06 q06Var = (q06) obj;
        if (this.o != q06Var.o) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = q06Var.iterator();
        while (true) {
            m06Var = (m06) it;
            if (!m06Var.hasNext()) {
                break;
            }
            m06 m06Var2 = (m06) it2;
            if (!m06Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) m06Var.next();
            Object next = m06Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (m06Var.hasNext() || ((m06) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            m06 m06Var = (m06) it;
            if (!m06Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) m06Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        m06 m06Var = new m06(this.i, this.m, (byte) 0);
        this.n.put(m06Var, Boolean.FALSE);
        return m06Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            m06 m06Var = (m06) it;
            if (!m06Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) m06Var.next()).toString());
            if (m06Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
