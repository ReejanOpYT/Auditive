package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class f1 implements Iterator, se3 {
    public final /* synthetic */ byte i;
    public int m;
    public final Object n;

    public f1(iv1 iv1Var) {
        this.i = (byte) 2;
        this.n = iv1Var;
        this.m = iv1Var.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.i;
        Object obj = this.n;
        switch (b) {
            case 0:
                return this.m < ((i1) obj).a();
            case 1:
                return this.m < ((Object[]) obj).length;
            case 2:
                return this.m > 0;
            case 3:
                return this.m < ((es6) obj).d();
            case 4:
                return this.m < ((byte[]) obj).length;
            case 5:
                return this.m < ((int[]) obj).length;
            case 6:
                return this.m < ((long[]) obj).length;
            default:
                return this.m < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.i;
        Object obj = this.n;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    hs6.l();
                    return null;
                }
                int i = this.m;
                this.m = i + 1;
                return ((i1) obj).get(i);
            case 1:
                try {
                    int i2 = this.m;
                    this.m = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.m--;
                    hs6.h(e.getMessage());
                    return null;
                }
            case 2:
                iv1 iv1Var = (iv1) obj;
                int i3 = iv1Var.c;
                int i4 = this.m;
                this.m = i4 - 1;
                return iv1Var.e[i3 - i4];
            case 3:
                int i5 = this.m;
                this.m = i5 + 1;
                return ((es6) obj).e(i5);
            case 4:
                int i6 = this.m;
                byte[] bArr = (byte[]) obj;
                if (i6 < bArr.length) {
                    this.m = i6 + 1;
                    return new ei7(bArr[i6]);
                }
                hs6.h(String.valueOf(i6));
                return null;
            case 5:
                int i7 = this.m;
                int[] iArr = (int[]) obj;
                if (i7 < iArr.length) {
                    this.m = i7 + 1;
                    return new fi7(iArr[i7]);
                }
                hs6.h(String.valueOf(i7));
                return null;
            case 6:
                int i8 = this.m;
                long[] jArr = (long[]) obj;
                if (i8 < jArr.length) {
                    this.m = i8 + 1;
                    return new hi7(jArr[i8]);
                }
                hs6.h(String.valueOf(i8));
                return null;
            default:
                int i9 = this.m;
                short[] sArr = (short[]) obj;
                if (i9 < sArr.length) {
                    this.m = i9 + 1;
                    return new li7(sArr[i9]);
                }
                hs6.h(String.valueOf(i9));
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f1(Object[] objArr) {
        this.i = (byte) 1;
        objArr.getClass();
        this.n = objArr;
    }

    public f1(byte[] bArr) {
        this.i = (byte) 4;
        bArr.getClass();
        this.n = bArr;
    }

    public f1(int[] iArr) {
        this.i = (byte) 5;
        iArr.getClass();
        this.n = iArr;
    }

    public f1(long[] jArr) {
        this.i = (byte) 6;
        jArr.getClass();
        this.n = jArr;
    }

    public f1(short[] sArr) {
        this.i = (byte) 7;
        sArr.getClass();
        this.n = sArr;
    }

    public /* synthetic */ f1(Object obj, byte b) {
        this.i = b;
        this.n = obj;
    }
}
