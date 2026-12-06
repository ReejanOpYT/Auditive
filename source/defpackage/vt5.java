package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vt5 extends m23 {
    public final transient Object[] n;
    public final transient boolean o;
    public final transient int p;

    /* JADX WARN: Multi-variable type inference failed */
    public vt5(Object[] objArr, int i, int i2) {
        this.n = objArr;
        this.o = i;
        this.p = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pd1.r(i, this.p);
        Object obj = this.n[(i * 2) + (this.o ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.g23
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }
}
