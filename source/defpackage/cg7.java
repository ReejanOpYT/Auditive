package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cg7 extends bg7 {
    public final /* synthetic */ byte o;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case 0:
                int i = this.n;
                this.n = i + 2;
                Object[] objArr = this.i;
                return new d04(objArr[i], objArr[i + 1], (byte) 0);
            case 1:
                int i2 = this.n;
                this.n = i2 + 2;
                return this.i[i2];
            default:
                int i3 = this.n;
                this.n = i3 + 2;
                return this.i[i3 + 1];
        }
    }
}
