package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e83 extends x73 {
    public final int i;
    public final int m;
    public boolean n;
    public int o;

    public e83(int i, int i2, int i3) {
        this.i = i3;
        this.m = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.n = z;
        this.o = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.n;
    }

    @Override // defpackage.x73
    public final int nextInt() {
        int i = this.o;
        if (i != this.m) {
            this.o = this.i + i;
            return i;
        }
        if (this.n) {
            this.n = false;
            return i;
        }
        hs6.l();
        return 0;
    }
}
