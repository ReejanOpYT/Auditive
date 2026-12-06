package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(cj0.a);
        bytes.getClass();
        a = bytes;
    }

    public static final String a(t80 t80Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (t80Var.n(j2) == 13) {
                String strF = t80Var.F(j2, cj0.a);
                t80Var.skip(2L);
                return strF;
            }
        }
        String strF2 = t80Var.F(j, cj0.a);
        t80Var.skip(1L);
        return strF2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009e A[LOOP:0: B:8:0x0019->B:49:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x009d A[SYNTHETIC] */
    public static final int b(t80 t80Var, jz4 jz4Var, boolean z) {
        int i;
        int i2;
        int i3;
        j76 j76Var;
        int i4;
        j76 j76Var2 = t80Var.i;
        if (j76Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = j76Var2.a;
        int i5 = j76Var2.b;
        int i6 = j76Var2.c;
        int[] iArr = jz4Var.m;
        j76 j76Var3 = j76Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (j76Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            j76Var3 = j76Var3.f;
                            j76Var3.getClass();
                            int i16 = j76Var3.b;
                            byte[] bArr2 = j76Var3.a;
                            i2 = j76Var3.c;
                            if (j76Var3 == j76Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                j76Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        j76Var3.getClass();
                        j76 j76Var4 = j76Var3.f;
                        j76Var4.getClass();
                        i3 = j76Var4.b;
                        byte[] bArr3 = j76Var4.a;
                        i4 = j76Var4.c;
                        if (j76Var4 != j76Var2) {
                            j76Var = j76Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            j76Var = null;
                        }
                    } else {
                        j76Var = j76Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        j76Var3 = j76Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    j76Var3 = j76Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
