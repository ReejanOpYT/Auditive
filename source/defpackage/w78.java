package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w78 extends r78 {
    public final /* synthetic */ x78 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w78(x78 x78Var) {
        super((byte) 1);
        this.p = x78Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        x78 x78Var = this.p;
        mj6.s(i, x78Var.s);
        Object[] objArr = x78Var.r;
        int i2 = i + i;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p.s;
    }
}
