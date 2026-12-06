package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sp0 {
    public static final qp0 a = new qp0();
    public static final rp0 b = new rp0(-1);
    public static final rp0 c = new rp0(1);

    public sp0 a(int i, int i2) {
        int i3;
        if (i < i2) {
            i3 = -1;
        } else {
            i3 = i > i2 ? 1 : 0;
        }
        return qp0.f(i3);
    }

    public sp0 b(Object obj, Object obj2, Comparator comparator) {
        return qp0.f(comparator.compare(obj, obj2));
    }

    public sp0 c(boolean z, boolean z2) {
        int i;
        if (z == z2) {
            i = 0;
        } else {
            i = z ? 1 : -1;
        }
        return qp0.f(i);
    }

    public sp0 d(boolean z, boolean z2) {
        int i;
        if (z2 == z) {
            i = 0;
        } else {
            i = z2 ? 1 : -1;
        }
        return qp0.f(i);
    }

    public int e() {
        return 0;
    }
}
