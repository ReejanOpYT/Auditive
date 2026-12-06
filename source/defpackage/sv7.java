package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sv7 extends uo5 implements Serializable {
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    @Override // defpackage.uo5
    public final int a(int i) {
        return (c() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.uo5
    public final int c() {
        int i = this.n;
        int i2 = i ^ (i >>> 2);
        this.n = this.o;
        this.o = this.p;
        this.p = this.q;
        int i3 = this.r;
        this.q = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.r = i4;
        int i5 = this.s + 362437;
        this.s = i5;
        return i4 + i5;
    }
}
