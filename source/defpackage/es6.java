package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class es6 implements Cloneable {
    public /* synthetic */ boolean i;
    public /* synthetic */ int[] m;
    public /* synthetic */ Object[] n;
    public /* synthetic */ int o;

    public es6(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.m = new int[i5];
        this.n = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final es6 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        es6 es6Var = (es6) objClone;
        es6Var.m = (int[]) this.m.clone();
        es6Var.n = (Object[]) this.n.clone();
        return es6Var;
    }

    public final int b(int i) {
        if (this.i) {
            ta3.A(this);
        }
        return this.m[i];
    }

    public final void c(int i, Object obj) {
        int iM = fu4.M(this.m, this.o, i);
        if (iM >= 0) {
            this.n[iM] = obj;
            return;
        }
        int i2 = ~iM;
        int i3 = this.o;
        if (i2 < i3) {
            Object[] objArr = this.n;
            if (objArr[i2] == ta3.V) {
                this.m[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.i && i3 >= this.m.length) {
            ta3.A(this);
            i2 = ~fu4.M(this.m, this.o, i);
        }
        int i4 = this.o;
        if (i4 >= this.m.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.m = Arrays.copyOf(this.m, i8);
            this.n = Arrays.copyOf(this.n, i8);
        }
        int i9 = this.o;
        if (i9 - i2 != 0) {
            int[] iArr = this.m;
            int i10 = i2 + 1;
            qr.L(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.n;
            qr.M(i10, i2, this.o, objArr2, objArr2);
        }
        this.m[i2] = i;
        this.n[i2] = obj;
        this.o++;
    }

    public final int d() {
        if (this.i) {
            ta3.A(this);
        }
        return this.o;
    }

    public final Object e(int i) {
        if (this.i) {
            ta3.A(this);
        }
        Object[] objArr = this.n;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (d() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.o * 28);
        sb.append('{');
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(b(i2));
            sb.append('=');
            Object objE = e(i2);
            if (objE != this) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
