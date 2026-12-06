package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rt5 extends m23 {
    public static final rt5 p = new rt5(new Object[0], 0);
    public final transient Object[] n;
    public final transient int o;

    public rt5(Object[] objArr, int i) {
        this.n = objArr;
        this.o = i;
    }

    @Override // defpackage.m23, defpackage.g23
    public final int b(int i, Object[] objArr) {
        Object[] objArr2 = this.n;
        int i2 = this.o;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.g23
    public final Object[] d() {
        return this.n;
    }

    @Override // defpackage.g23
    public final int f() {
        return this.o;
    }

    @Override // defpackage.g23
    public final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pd1.r(i, this.o);
        Object obj = this.n[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.g23
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }
}
