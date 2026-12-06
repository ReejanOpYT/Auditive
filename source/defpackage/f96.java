package defpackage;

import java.util.Iterator;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f96 implements s96, Iterable, se3 {
    public final jm4 i;
    public m04 m;
    public boolean n;
    public boolean o;

    public f96() {
        long[] jArr = p26.a;
        this.i = new jm4();
    }

    @Override // defpackage.s96
    public final void a(r96 r96Var, Object obj) {
        boolean z = obj instanceof g3;
        jm4 jm4Var = this.i;
        if (z && jm4Var.c(r96Var)) {
            Object objG = jm4Var.g(r96Var);
            objG.getClass();
            g3 g3Var = (g3) objG;
            g3 g3Var2 = (g3) obj;
            String str = g3Var2.a;
            if (str == null) {
                str = g3Var.a;
            }
            hg2 hg2Var = g3Var2.b;
            if (hg2Var == null) {
                hg2Var = g3Var.b;
            }
            jm4Var.m(r96Var, new g3(str, hg2Var));
        } else {
            jm4Var.m(r96Var, obj);
        }
        r96Var.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0055 A[LOOP:0: B:5:0x001c->B:15:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[EDGE_INSN: B:18:0x0058->B:16:0x0058 BREAK  A[LOOP:0: B:5:0x001c->B:15:0x0055], SYNTHETIC] */
    public final f96 b() {
        f96 f96Var = new f96();
        f96Var.n = this.n;
        f96Var.o = this.o;
        jm4 jm4Var = this.i;
        Object[] objArr = jm4Var.b;
        Object[] objArr2 = jm4Var.c;
        long[] jArr = jm4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            f96Var.i.m(objArr[i4], objArr2[i4]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return f96Var;
    }

    public final Object d(r96 r96Var) {
        Object objG = this.i.g(r96Var);
        if (objG != null) {
            return objG;
        }
        gc2.i(r96Var, " - consider getOrElse or getOrNull", "Key not present: ");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f96)) {
            return false;
        }
        f96 f96Var = (f96) obj;
        return this.i.equals(f96Var.i) && this.n == f96Var.n && this.o == f96Var.o;
    }

    public final void f(f96 f96Var) {
        jm4 jm4Var = f96Var.i;
        Object[] objArr = jm4Var.b;
        Object[] objArr2 = jm4Var.c;
        long[] jArr = jm4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        r96 r96Var = (r96) obj;
                        jm4 jm4Var2 = this.i;
                        Object objG = jm4Var2.g(r96Var);
                        r96Var.getClass();
                        Object objInvoke = r96Var.b.invoke(objG, obj2);
                        if (objInvoke != null) {
                            jm4Var2.m(r96Var, objInvoke);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.o) + gn4.e(this.i.hashCode() * 31, 31, this.n);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        m04 m04Var = this.m;
        if (m04Var == null) {
            m04Var = new m04(this.i);
            this.m = m04Var;
        }
        return ((gv1) m04Var.entrySet()).iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
      0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.n) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = VideoStream.RESOLUTION_UNKNOWN;
        }
        if (this.o) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        jm4 jm4Var = this.i;
        Object[] objArr = jm4Var.b;
        Object[] objArr2 = jm4Var.c;
        long[] jArr = jm4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((r96) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return jb1.M(this) + "{ " + ((Object) sb) + " }";
    }
}
