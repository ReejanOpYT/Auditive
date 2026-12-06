package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dh4 {
    public final jm4 a;

    public /* synthetic */ dh4(jm4 jm4Var) {
        this.a = jm4Var;
    }

    public static final Object a(jm4 jm4Var) {
        Object objG = jm4Var.g(null);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof bm4)) {
            jm4Var.k(null);
            return objG;
        }
        bm4 bm4Var = (bm4) objG;
        if (bm4Var.h()) {
            hs6.h("List is empty.");
            return null;
        }
        int i = bm4Var.b - 1;
        Object objF = bm4Var.f(i);
        bm4Var.k(i);
        objF.getClass();
        if (bm4Var.h()) {
            jm4Var.k(null);
        }
        if (bm4Var.b == 1) {
            jm4Var.m(null, bm4Var.e());
        }
        return objF;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    public static final bm4 b(jm4 jm4Var) {
        if (jm4Var.i()) {
            bm4 bm4Var = cv4.b;
            bm4Var.getClass();
            return bm4Var;
        }
        bm4 bm4Var2 = new bm4();
        Object[] objArr = jm4Var.c;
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
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof bm4) {
                                bm4Var2.b((bm4) obj);
                            } else {
                                obj.getClass();
                                bm4Var2.a(obj);
                            }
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
        return bm4Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dh4) {
            return this.a.equals(((dh4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + ")";
    }
}
