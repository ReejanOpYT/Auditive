package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wy5 implements gy6, fy6 {
    public static final TreeMap t = new TreeMap();
    public final int i;
    public volatile String m;
    public final long[] n;
    public final double[] o;
    public final String[] p;
    public final byte[][] q;
    public final int[] r;
    public int s;

    public wy5(int i) {
        this.i = i;
        int i2 = i + 1;
        this.r = new int[i2];
        this.n = new long[i2];
        this.o = new double[i2];
        this.p = new String[i2];
        this.q = new byte[i2][];
    }

    public static final wy5 c(int i, String str) {
        TreeMap treeMap = t;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                wy5 wy5Var = new wy5(i);
                wy5Var.m = str;
                wy5Var.s = i;
                return wy5Var;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            wy5 wy5Var2 = (wy5) entryCeilingEntry.getValue();
            wy5Var2.getClass();
            wy5Var2.m = str;
            wy5Var2.s = i;
            return wy5Var2;
        }
    }

    @Override // defpackage.fy6
    public final void G(int i, byte[] bArr) {
        this.r[i] = 5;
        this.q[i] = bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.fy6
    public final void d(int i, long j) {
        this.r[i] = 2;
        this.n[i] = j;
    }

    public final void e() {
        TreeMap treeMap = t;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.i), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.fy6
    public final void f(int i) {
        this.r[i] = 1;
    }

    @Override // defpackage.gy6
    public final String h() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        ed0.l("Required value was null.");
        return null;
    }

    @Override // defpackage.fy6
    public final void m(int i, String str) {
        str.getClass();
        this.r[i] = 4;
        this.p[i] = str;
    }

    @Override // defpackage.gy6
    public final void n(fy6 fy6Var) {
        int i = this.s;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.r[i2];
            if (i3 == 1) {
                fy6Var.f(i2);
            } else if (i3 == 2) {
                fy6Var.d(i2, this.n[i2]);
            } else if (i3 == 3) {
                fy6Var.p(i2, this.o[i2]);
            } else if (i3 == 4) {
                String str = this.p[i2];
                if (str == null) {
                    ed0.j("Required value was null.");
                    return;
                }
                fy6Var.m(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.q[i2];
                if (bArr == null) {
                    ed0.j("Required value was null.");
                    return;
                }
                fy6Var.G(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.fy6
    public final void p(int i, double d) {
        this.r[i] = 3;
        this.o[i] = d;
    }
}
