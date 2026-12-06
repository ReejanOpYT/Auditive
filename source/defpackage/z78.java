package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z78 extends r78 {
    public final transient Object[] p;
    public final transient boolean q;
    public final transient int r;

    /* JADX WARN: Multi-variable type inference failed */
    public z78(Object[] objArr, int i, int i2) {
        super((byte) 1);
        this.p = objArr;
        this.q = i;
        this.r = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mj6.s(i, this.r);
        Object obj = this.p[i + i + (this.q ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r;
    }
}
