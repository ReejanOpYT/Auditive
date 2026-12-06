package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c30 implements xy1 {
    public final pd7 a;
    public final int b;
    public final int[] c;
    public final pc2[] d;
    public final long[] e;
    public int f;

    public c30(pd7 pd7Var, int[] iArr) {
        pc2[] pc2VarArr;
        int i = 0;
        byte b = 1;
        l5.j(iArr.length > 0);
        pd7Var.getClass();
        this.a = pd7Var;
        int length = iArr.length;
        this.b = length;
        this.d = new pc2[length];
        int i2 = 0;
        while (true) {
            int length2 = iArr.length;
            pc2VarArr = this.d;
            if (i2 >= length2) {
                break;
            }
            pc2VarArr[i2] = pd7Var.o[iArr[i2]];
            i2++;
        }
        Arrays.sort(pc2VarArr, new ph(b));
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                this.e = new long[i3];
                return;
            } else {
                this.c[i] = pd7Var.a(this.d[i]);
                i++;
            }
        }
    }

    @Override // defpackage.xy1
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // defpackage.xy1
    public final pd7 c() {
        return this.a;
    }

    @Override // defpackage.xy1
    public final int e(pc2 pc2Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == pc2Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c30 c30Var = (c30) obj;
            if (this.a.equals(c30Var.a) && Arrays.equals(this.c, c30Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xy1
    public final pc2 h(int i) {
        return this.d[i];
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.f = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.xy1
    public void i() {
    }

    @Override // defpackage.xy1
    public final int j(int i) {
        return this.c[i];
    }

    @Override // defpackage.xy1
    public int k(long j, List list) {
        return list.size();
    }

    @Override // defpackage.xy1
    public void l() {
    }

    @Override // defpackage.xy1
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.xy1
    public final int m() {
        return this.c[d()];
    }

    @Override // defpackage.xy1
    public final pc2 n() {
        return this.d[d()];
    }

    @Override // defpackage.xy1
    public final boolean p(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zA) {
            zA = (i2 == i || a(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.e;
        long j2 = jArr[i];
        int i3 = nl7.a;
        long j3 = jElapsedRealtime + j;
        if (((j ^ j3) & (jElapsedRealtime ^ j3)) < 0) {
            j3 = Long.MAX_VALUE;
        }
        jArr[i] = Math.max(j2, j3);
        return true;
    }

    @Override // defpackage.xy1
    public void q(float f) {
    }

    @Override // defpackage.xy1
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }
}
