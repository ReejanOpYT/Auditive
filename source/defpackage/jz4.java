package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jz4 extends i1 implements RandomAccess {
    public final zb0[] i;
    public final int[] m;

    public jz4(zb0[] zb0VarArr, int[] iArr) {
        this.i = zb0VarArr;
        this.m = iArr;
    }

    @Override // defpackage.c0
    public final int a() {
        return this.i.length;
    }

    @Override // defpackage.c0, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof zb0) {
            return super.contains((zb0) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.i[i];
    }

    @Override // defpackage.i1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof zb0) {
            return super.indexOf((zb0) obj);
        }
        return -1;
    }

    @Override // defpackage.i1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof zb0) {
            return super.lastIndexOf((zb0) obj);
        }
        return -1;
    }
}
