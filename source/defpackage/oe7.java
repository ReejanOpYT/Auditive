package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oe7 implements n90 {
    public static final oe7 m;
    public final m23 i;

    static {
        j23 j23Var = m23.m;
        m = new oe7(rt5.p);
        int i = nl7.a;
        Integer.toString(0, 36);
    }

    public oe7(m23 m23Var) {
        this.i = m23.k(m23Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            m23 m23Var = this.i;
            if (i2 >= m23Var.size()) {
                return false;
            }
            ne7 ne7Var = (ne7) m23Var.get(i2);
            for (boolean z : ne7Var.p) {
                if (z) {
                    if (ne7Var.m.n != i) {
                        break;
                    }
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oe7.class != obj.getClass()) {
            return false;
        }
        return this.i.equals(((oe7) obj).i);
    }

    public final int hashCode() {
        return this.i.hashCode();
    }
}
