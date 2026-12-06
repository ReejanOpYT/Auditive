package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class st5 extends m23 {
    public final /* synthetic */ tt5 n;

    public st5(tt5 tt5Var) {
        this.n = tt5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tt5 tt5Var = this.n;
        pd1.r(i, tt5Var.q);
        Object[] objArr = tt5Var.p;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // defpackage.g23
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n.q;
    }
}
