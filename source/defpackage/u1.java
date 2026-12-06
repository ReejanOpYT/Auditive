package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends m1 implements ListIterator {
    public final /* synthetic */ v1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var, int i) {
        super(v1Var, ((List) v1Var.m).listIterator(i));
        this.p = v1Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        v1 v1Var = this.p;
        boolean zIsEmpty = v1Var.isEmpty();
        b().add(obj);
        v1Var.q.p++;
        if (zIsEmpty) {
            v1Var.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.m;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var) {
        super(v1Var);
        this.p = v1Var;
    }
}
