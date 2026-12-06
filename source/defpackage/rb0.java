package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rb0 extends wb0 {
    public final int p;
    public final int q;

    public rb0(int i, byte[] bArr, int i2) {
        super(bArr);
        wb0.b(i, i + i2, bArr.length);
        this.p = i;
        this.q = i2;
    }

    @Override // defpackage.wb0
    public final byte a(int i) {
        int i2 = this.q;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.m[this.p + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(gn4.l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(oj5.k("Index > length: ", i, ", ", i2));
    }

    @Override // defpackage.wb0
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.m, this.p, bArr, 0, i);
    }

    @Override // defpackage.wb0
    public final int g() {
        return this.p;
    }

    @Override // defpackage.wb0
    public final byte i(int i) {
        return this.m[this.p + i];
    }

    @Override // defpackage.wb0
    public final int size() {
        return this.q;
    }
}
