package defpackage;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oj7 extends AbstractList implements wl3, RandomAccess {
    public final ul3 i;

    public oj7(ul3 ul3Var) {
        this.i = ul3Var;
    }

    @Override // defpackage.wl3
    public final Object A(int i) {
        return this.i.m.get(i);
    }

    @Override // defpackage.wl3
    public final List e() {
        return Collections.unmodifiableList(this.i.m);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.i.get(i);
    }

    @Override // defpackage.wl3
    public final void h(wb0 wb0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        q04 q04Var = new q04();
        q04Var.m = this.i.iterator();
        return q04Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        nj7 nj7Var = new nj7();
        nj7Var.i = this.i.listIterator(i);
        return nj7Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.i.size();
    }

    @Override // defpackage.wl3
    public final wl3 x() {
        return this;
    }
}
